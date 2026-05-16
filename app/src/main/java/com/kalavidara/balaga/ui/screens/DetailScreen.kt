package com.kalavidara.balaga.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kalavidara.balaga.data.Troupe
import com.kalavidara.balaga.ui.components.NetworkImage
import com.kalavidara.balaga.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(troupe: Troupe, onBack: () -> Unit, onCallTroupe: (String) -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(troupe.name, color = Color.White, maxLines = 1,
                        overflow = TextOverflow.Ellipsis)
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Saffron)
            )
        },
        containerColor = BgCream
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            // Hero image with gradient overlay
            Box {
                NetworkImage(
                    url = troupe.groupPhotoUrl, contentDescription = troupe.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxWidth().height(220.dp)
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.5f))
                            )
                        )
                )
            }

            Column(modifier = Modifier.padding(16.dp)) {

                // Art form badge
                Surface(shape = RoundedCornerShape(20.dp), color = DeepRed) {
                    Text(troupe.artForm,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                        color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }

                Spacer(Modifier.height(8.dp))

                Text(troupe.name, fontSize = 22.sp, fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif, color = TextPrimary)

                Spacer(Modifier.height(4.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("📍 ${troupe.district}", fontSize = 14.sp, color = TextSecondary)
                    Text("👥 ${troupe.memberCount} Members", fontSize = 14.sp,
                        color = SaffronDark, fontWeight = FontWeight.Bold)
                }

                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = Divider)

                // About
                Text("About", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                Spacer(Modifier.height(6.dp))
                Text(troupe.description, fontSize = 14.sp, color = TextSecondary, lineHeight = 21.sp)

                Spacer(Modifier.height(16.dp))

                // Contact card
                InfoCard("Contact") {
                    InfoRow("🎭 Lead", troupe.leadContact)
                    InfoRow("📞 Phone", troupe.phone)
                }

                Spacer(Modifier.height(12.dp))

                // Performance details card
                InfoCard("Performance Details") {
                    InfoRow("🎵 Instruments", troupe.instruments.joinToString(", "))
                    InfoRow("🥁 Equipment", troupe.equipmentNote)
                    InfoRow("🗺️ Service Area", troupe.serviceArea)
                }

                Spacer(Modifier.height(16.dp))

                // Gallery
                Text("Portfolio Gallery", fontSize = 16.sp, fontWeight = FontWeight.Bold,
                    color = TextPrimary)
                Spacer(Modifier.height(8.dp))
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(end = 8.dp)
                ) {
                    items(troupe.galleryImages) { url ->
                        Card(
                            shape = RoundedCornerShape(10.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                        ) {
                            NetworkImage(
                                url = url, contentDescription = "Gallery",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.width(140.dp).height(110.dp)
                            )
                        }
                    }
                }

                Spacer(Modifier.height(24.dp))

                // Booking button
                Button(
                    onClick = { onCallTroupe(troupe.phone) },
                    modifier = Modifier.fillMaxWidth().height(54.dp),
                    shape = RoundedCornerShape(27.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Saffron)
                ) {
                    Text("📞  Book This Troupe", fontSize = 16.sp,
                        fontWeight = FontWeight.Bold, color = Color.White)
                }

                Spacer(Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun InfoCard(title: String, content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier  = Modifier.fillMaxWidth(),
        shape     = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        colors    = CardDefaults.cardColors(containerColor = CardBg)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = SaffronDark)
            Spacer(Modifier.height(8.dp))
            content()
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(modifier = Modifier.padding(vertical = 3.dp)) {
        Text("$label: ", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
        Text(value, fontSize = 14.sp, color = TextSecondary, modifier = Modifier.weight(1f))
    }
}
