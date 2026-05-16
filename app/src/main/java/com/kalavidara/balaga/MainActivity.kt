package com.kalavidara.balaga

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import com.kalavidara.balaga.data.Troupe
import com.kalavidara.balaga.ui.screens.DetailScreen
import com.kalavidara.balaga.ui.screens.HomeScreen
import com.kalavidara.balaga.ui.screens.SearchScreen
import com.kalavidara.balaga.ui.screens.SplashScreen
import com.kalavidara.balaga.ui.theme.KalaviadaraTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KalaviadaraTheme {
                KalaviadaraApp(
                    onCallTroupe = { phone ->
                        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phone"))
                        startActivity(intent)
                    }
                )
            }
        }
    }
}

// Simple in-process navigation using a sealed class
sealed class Screen {
    object Splash  : Screen()
    object Home    : Screen()
    object Search  : Screen()
    data class Detail(val troupe: Troupe) : Screen()
}

@Composable
fun KalaviadaraApp(onCallTroupe: (String) -> Unit) {
    var screen by remember { mutableStateOf<Screen>(Screen.Splash) }

    when (val s = screen) {
        is Screen.Splash -> SplashScreen(onFinished = { screen = Screen.Home })
        is Screen.Home   -> HomeScreen(
            onTroupeClick  = { screen = Screen.Detail(it) },
            onSearchClick  = { screen = Screen.Search }
        )
        is Screen.Search -> SearchScreen(
            onTroupeClick = { screen = Screen.Detail(it) },
            onBack        = { screen = Screen.Home }
        )
        is Screen.Detail -> DetailScreen(
            troupe        = s.troupe,
            onBack        = { screen = Screen.Home },
            onCallTroupe  = onCallTroupe
        )
    }
}
