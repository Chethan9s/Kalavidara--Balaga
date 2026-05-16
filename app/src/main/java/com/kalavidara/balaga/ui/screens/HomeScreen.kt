package com.kalavidara.balaga.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kalavidara.balaga.data.Troupe
import com.kalavidara.balaga.data.artForms
import com.kalavidara.balaga.data.districts
import com.kalavidara.balaga.data.sampleTroupes
import com.kalavidara.balaga.ui.components.NetworkImage
import com.kalavidara.balaga.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onTroupeClick: (Troupe) -> Unit, onSearchClick: () -> Unit) {
    var selectedDistrict by remember { mutableStateOf("All Districts") }
    var selectedArtForm  by remember { mutableStateOf("All Art Forms") }

    val filtered = remember(selectedDistrict, selectedArtForm) {
        sampleTroupes.filter { t ->
            (selectedDistrict == "All Districts" || t.district == selectedDistrict) &&
            (selectedArtForm  == "All Art Forms"  || t.artForm  == selectedArtForm)
        }
    }

    Scaffold(
        topBar = {
            Column {
                TopAppBar(
                    title = {
                        Column {
                            Text("ಕಲಾವಿದರ ಬಳಗ", fontWeight = FontWeight.Bold,
                                fontSize = 18.sp, color = Color.White)
                            Text("Folk Artist Talent Hub", fontSize = 11.sp,
                                color = Color.White.copy(alpha = 0.8f))
                        }
                    },
                    actions = {
                        IconButton(onClick = onSearchClick) {
                            Icon(Icons.Default.Search, contentDescription = "Search",
                                tint = Color.White)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Saffron)
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(SaffronDark)
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterDropdown(Modifier.weight(1f), districts, selectedDistrict) {
                        selectedDistrict = it
                    }
                    FilterDropdown(Modifier.weight(1f), artForms, selectedArtForm) {
                        selectedArtForm = it
                    }
                }
            }
        },
        containerColor = BgCream
    ) { padding ->
        if (filtered.isEmpty()) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text("No troupes found.\nTry a different filter.", color = TextSecondary,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center)
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(
                    start = 8.dp, end = 8.dp,
                    top = padding.calculateTopPadding() + 8.dp,
                    bottom = 16.dp
                ),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement   = Arrangement.spacedBy(8.dp)
            ) {
                items(filtered, key = { it.id }) { troupe ->
                    TroupeCard(troupe = troupe, onClick = { onTroupeClick(troupe) })
                }
            }
        }
    }
}

@Composable
fun TroupeCard(troupe: Troupe, onClick: () -> Unit) {
    Card(
        modifier  = Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape     = RoundedCornerShape(14.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors    = CardDefaults.cardColors(containerColor = CardBg)
    ) {
        Column {
            Box {
                NetworkImage(
                    url                = troupe.groupPhotoUrl,
                    contentDescription = troupe.name,
                    contentScale       = ContentScale.Crop,
                    modifier           = Modifier.fillMaxWidth().height(140.dp)
                )
                Surface(
                    modifier = Modifier.padding(8.dp).align(Alignment.BottomStart),
                    shape    = RoundedCornerShape(20.dp),
                    color    = DeepRed
                ) {
                    Text(troupe.artForm,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold,
                        maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
            }
            Column(modifier = Modifier.padding(10.dp)) {
                Text(troupe.name, fontWeight = FontWeight.Bold, fontSize = 13.sp,
                    color = TextPrimary, maxLines = 2, overflow = TextOverflow.Ellipsis)
                Spacer(Modifier.height(4.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("📍 ${troupe.district}", fontSize = 11.sp, color = TextSecondary)
                    Text("${troupe.memberCount} members", fontSize = 11.sp,
                        color = SaffronDark, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun FilterDropdown(
    modifier: Modifier,
    options: List<String>,
    selected: String,
    onSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    Box(modifier = modifier) {
        Surface(
            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp))
                .clickable { expanded = true },
            color = Color.White, shape = RoundedCornerShape(8.dp)
        ) {
            Text(selected, modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                fontSize = 12.sp, color = TextPrimary, maxLines = 1,
                overflow = TextOverflow.Ellipsis)
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            options.forEach { option ->
                DropdownMenuItem(
                    text    = { Text(option, fontSize = 13.sp) },
                    onClick = { onSelected(option); expanded = false }
                )
            }
        }
    }
}
