package com.example.ui

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.data.*
import com.example.ui.theme.*
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch

@Composable
fun AppContent(viewModel: PatronViewModel) {
    val isVerified by viewModel.isAgeVerified.collectAsState()

    MaterialTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(WarmWhite)
        ) {
            // Emulate Frosted Glass blurry dynamic background
            FrostedGlassBackground()

            if (!isVerified) {
                AgeGateScreen(viewModel)
            } else {
                MainContentScreen(viewModel)
            }
        }
    }
}

@Composable
fun FrostedGlassBackground() {
    Canvas(modifier = Modifier.fillMaxSize()) {
        // Draw elegant soft background highlights (Contemporary Mexican Warm/Sandy tones + Agave highlight)
        drawCircle(
            color = Color(0xFF4A5D4E).copy(alpha = 0.08f),
            radius = size.minDimension * 0.7f,
            center = Offset(size.width * 0.9f, size.height * 0.2f)
        )
        drawCircle(
            color = Color(0xFFD4A373).copy(alpha = 0.08f),
            radius = size.minDimension * 0.6f,
            center = Offset(size.width * 0.1f, size.height * 0.7f)
        )
    }
}

@Composable
fun AgeGateScreen(viewModel: PatronViewModel) {
    val lang by viewModel.currentLanguage.collectAsState()
    var showError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(28.dp)
            .statusBarsPadding()
            .navigationBarsPadding(),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Header
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(top = 40.dp)
        ) {
            Text(
                text = "PATRÓN",
                style = MaterialTheme.typography.displayLarge.copy(
                    letterSpacing = 8.sp,
                    fontWeight = FontWeight.Light,
                    color = TextDarkPrimary
                ),
                modifier = Modifier.testTag("age_gate_brand")
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = Localization.get("sub_tagline", lang).uppercase(),
                style = MaterialTheme.typography.labelSmall.copy(
                    letterSpacing = 4.sp,
                    color = ClayTerracotta
                )
            )
        }

        // Center Glass Box
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp)
                .testTag("age_gate_box"),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White.copy(alpha = 0.65f)
            ),
            border = BorderStroke(1.dp, Color(0x221A1A1A))
        ) {
            Column(
                modifier = Modifier
                    .padding(28.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = Icons.Default.Lock,
                    contentDescription = "Age verification lock",
                    tint = AgaveGreen,
                    modifier = Modifier.size(36.dp)
                )
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = Localization.get("age_gate_title", lang),
                    style = MaterialTheme.typography.headlineMedium,
                    color = TextDarkPrimary,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = Localization.get("age_gate_body", lang),
                    style = MaterialTheme.typography.bodyLarge,
                    color = TextDarkSecondary,
                    textAlign = TextAlign.Center,
                    lineHeight = 22.sp
                )

                if (showError) {
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = Localization.get("age_gate_error", lang),
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = EarthRed,
                            fontWeight = FontWeight.Medium
                        ),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        // Action Buttons
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(
                onClick = { viewModel.verifyAge(true) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .testTag("btn_age_verified"),
                colors = ButtonDefaults.buttonColors(
                    containerColor = TextDarkPrimary,
                    contentColor = WarmWhite
                ),
                shape = RoundedCornerShape(28.dp)
            ) {
                Text(
                    text = Localization.get("age_gate_yes", lang),
                    style = MaterialTheme.typography.labelLarge.copy(
                        letterSpacing = 2.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = { showError = true },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .testTag("btn_age_declined"),
                border = BorderStroke(1.dp, TextDarkPrimary.copy(alpha = 0.3f)),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = TextDarkPrimary
                ),
                shape = RoundedCornerShape(28.dp)
            ) {
                Text(
                    text = Localization.get("age_gate_no", lang),
                    style = MaterialTheme.typography.labelLarge.copy(
                        letterSpacing = 2.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Responsible consumption footer
            Text(
                text = Localization.get("resp_consumption", lang),
                style = MaterialTheme.typography.labelSmall,
                color = TextDarkSecondary.copy(alpha = 0.7f),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun MainContentScreen(viewModel: PatronViewModel) {
    val currentTab by viewModel.currentTab.collectAsState()
    val lang by viewModel.currentLanguage.collectAsState()

    Scaffold(
        bottomBar = {
            BottomNavigationBar(
                currentTab = currentTab,
                onTabSelected = { viewModel.setTab(it) },
                lang = lang
            )
        },
        containerColor = Color.Transparent
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            AnimatedContent(
                targetState = currentTab,
                transitionSpec = {
                    fadeIn(animationSpec = tween(400)) togetherWith fadeOut(animationSpec = tween(400))
                },
                label = "MainTabsAnimation"
            ) { tab ->
                when (tab) {
                    PatronViewModel.Tab.INICIO -> HomeScreen(viewModel)
                    PatronViewModel.Tab.TEQUILA -> TequilaScreen(viewModel)
                    PatronViewModel.Tab.CÓCTELES -> CocktailsScreen(viewModel)
                    PatronViewModel.Tab.DESTILERÍA -> DistilleryScreen(viewModel)
                    PatronViewModel.Tab.EXPERIENCIAS -> ExperiencesScreen(viewModel)
                    PatronViewModel.Tab.MI_PATRÓN -> MyPatronScreen(viewModel)
                }
            }
        }
    }
}

@Composable
fun BottomNavigationBar(
    currentTab: PatronViewModel.Tab,
    onTabSelected: (PatronViewModel.Tab) -> Unit,
    lang: String
) {
    // Elegant bottom bar styling representing a "Frosted Glass" element
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(72.dp)
            .testTag("bottom_nav_bar"),
        color = Color.White.copy(alpha = 0.88f),
        border = BorderStroke(1.dp, Color(0x111A1A1A))
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 4.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            val tabs = listOf(
                Triple(PatronViewModel.Tab.INICIO, Icons.Default.Home, "inicio"),
                Triple(PatronViewModel.Tab.TEQUILA, Icons.Default.Layers, "tequila"),
                Triple(PatronViewModel.Tab.CÓCTELES, Icons.Default.LocalBar, "cócteles"),
                Triple(PatronViewModel.Tab.DESTILERÍA, Icons.Default.Terrain, "destilería"),
                Triple(PatronViewModel.Tab.EXPERIENCIAS, Icons.Default.ConfirmationNumber, "experiencias"),
                Triple(PatronViewModel.Tab.MI_PATRÓN, Icons.Default.Person, "mi_patron")
            )

            tabs.forEach { (tab, icon, labelKey) ->
                val selected = currentTab == tab
                val iconColor = if (selected) AgaveGreen else TextDarkPrimary.copy(alpha = 0.4f)
                val indicatorColor = if (selected) AgaveGreen.copy(alpha = 0.08f) else Color.Transparent

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onTabSelected(tab) }
                        .padding(vertical = 6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(indicatorColor)
                            .padding(horizontal = 12.dp, vertical = 4.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = Localization.get(labelKey, lang),
                            tint = iconColor,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = Localization.get(labelKey, lang).uppercase(),
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontSize = 8.5.sp,
                            letterSpacing = 0.5.sp,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                            color = if (selected) AgaveGreen else TextDarkSecondary.copy(alpha = 0.8f)
                        )
                    )
                }
            }
        }
    }
}

// ==========================================
// 1. HOME SCREEN
// ==========================================
@Composable
fun HomeScreen(viewModel: PatronViewModel) {
    val lang by viewModel.currentLanguage.collectAsState()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("home_screen"),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // Hero Cinematic Banner
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(380.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_patron_hero),
                    contentDescription = "Terrace overlooking Jalisco blue agave fields",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )

                // Soft Overlay Gradient
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color.Black.copy(alpha = 0.3f),
                                    WarmWhite
                                )
                            )
                        )
                )

                // Text Content
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    verticalArrangement = Arrangement.Bottom,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "PATRÓN",
                        style = MaterialTheme.typography.displayLarge.copy(
                            letterSpacing = 10.sp,
                            color = Color.White,
                            shadow = Shadow(
                                color = Color.Black.copy(alpha = 0.5f),
                                offset = Offset(1f, 3f),
                                blurRadius = 8f
                            )
                        )
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = Localization.get("sub_tagline", lang).uppercase(),
                        style = MaterialTheme.typography.labelSmall.copy(
                            letterSpacing = 3.sp,
                            color = BrandGold,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "“" + Localization.get("tagline", lang) + "”",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontStyle = FontStyle.Italic,
                            color = Color.White,
                            textAlign = TextAlign.Center,
                            shadow = Shadow(
                                color = Color.Black.copy(alpha = 0.4f),
                                offset = Offset(0f, 2f),
                                blurRadius = 4f
                            )
                        )
                    )
                }
            }
        }

        // Primary Actions Section
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                MainActionButton(
                    text = Localization.get("btn_discover", lang),
                    onClick = { viewModel.setTab(PatronViewModel.Tab.TEQUILA) },
                    testTag = "home_btn_discover",
                    primary = true
                )
                MainActionButton(
                    text = Localization.get("btn_explore", lang),
                    onClick = { viewModel.setTab(PatronViewModel.Tab.CÓCTELES) },
                    testTag = "home_btn_explore",
                    primary = false
                )
                MainActionButton(
                    text = Localization.get("btn_distillery", lang),
                    onClick = { viewModel.setTab(PatronViewModel.Tab.DESTILERÍA) },
                    testTag = "home_btn_distillery",
                    primary = false,
                    borderOnly = true
                )
            }
        }

        // Secondary Links Horizontal Row
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 28.dp),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                TextButton(
                    onClick = { viewModel.setTab(PatronViewModel.Tab.EXPERIENCIAS) },
                    modifier = Modifier.testTag("home_link_experiences")
                ) {
                    Text(
                        text = Localization.get("experiences", lang).uppercase(),
                        style = MaterialTheme.typography.labelLarge.copy(
                            letterSpacing = 1.sp,
                            color = ClayTerracotta,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
                TextButton(
                    onClick = { viewModel.setTab(PatronViewModel.Tab.MI_PATRÓN) },
                    modifier = Modifier.testTag("home_link_my_patron")
                ) {
                    Text(
                        text = Localization.get("my_patron", lang).uppercase(),
                        style = MaterialTheme.typography.labelLarge.copy(
                            letterSpacing = 1.sp,
                            color = ClayTerracotta,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
            }
        }

        // Guiding Art Phrase
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp, vertical = 16.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Divider(color = Color(0x111A1A1A), thickness = 1.dp, modifier = Modifier.width(60.dp))
                    Spacer(modifier = Modifier.height(20.dp))
                    Text(
                        text = Localization.get("guiding_phrase", lang),
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontStyle = FontStyle.Italic,
                            fontWeight = FontWeight.Light,
                            color = TextDarkSecondary,
                            textAlign = TextAlign.Center
                        )
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    Divider(color = Color(0x111A1A1A), thickness = 1.dp, modifier = Modifier.width(60.dp))
                }
            }
        }

        // Responsible consumption footer banner
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White.copy(alpha = 0.5f))
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = Localization.get("resp_consumption", lang),
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = TextDarkSecondary.copy(alpha = 0.6f),
                        letterSpacing = 1.sp
                    ),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun MainActionButton(
    text: String,
    onClick: () -> Unit,
    testTag: String,
    primary: Boolean,
    borderOnly: Boolean = false
) {
    if (primary) {
        Button(
            onClick = onClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .testTag(testTag),
            colors = ButtonDefaults.buttonColors(
                containerColor = TextDarkPrimary,
                contentColor = WarmWhite
            ),
            shape = RoundedCornerShape(27.dp)
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge.copy(
                    letterSpacing = 1.5.sp,
                    fontWeight = FontWeight.Bold
                )
            )
        }
    } else if (borderOnly) {
        OutlinedButton(
            onClick = onClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .testTag(testTag),
            border = BorderStroke(1.dp, TextDarkPrimary.copy(alpha = 0.2f)),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = TextDarkPrimary
            ),
            shape = RoundedCornerShape(27.dp)
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge.copy(
                    letterSpacing = 1.5.sp,
                    fontWeight = FontWeight.Bold
                )
            )
        }
    } else {
        OutlinedButton(
            onClick = onClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .testTag(testTag),
            border = BorderStroke(1.dp, TextDarkPrimary),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = TextDarkPrimary
            ),
            shape = RoundedCornerShape(27.dp)
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge.copy(
                    letterSpacing = 1.5.sp,
                    fontWeight = FontWeight.Bold
                )
            )
        }
    }
}


// ==========================================
// 2. TEQUILA COLLECTION & BOTTLE EXPERIENCES
// ==========================================
@Composable
fun TequilaScreen(viewModel: PatronViewModel) {
    val lang by viewModel.currentLanguage.collectAsState()
    val allProducts by viewModel.products.collectAsState()
    val selectedId by viewModel.selectedProductId.collectAsState()
    val rotationAngle by viewModel.bottleRotationAngle.collectAsState()

    var activeCategory by remember { mutableStateOf("ALL") }
    val filteredProducts = remember(allProducts, activeCategory) {
        if (activeCategory == "ALL") allProducts
        else allProducts.filter { it.category == activeCategory }
    }

    val selectedProduct = remember(allProducts, selectedId) {
        allProducts.find { it.id == selectedId } ?: allProducts.firstOrNull()
    }

    var isNoteDialogOpen by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("tequila_screen"),
        contentPadding = PaddingValues(bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // Screen Header
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = Localization.get("categories", lang).uppercase(),
                    style = MaterialTheme.typography.titleLarge.copy(
                        letterSpacing = 3.sp,
                        color = ClayTerracotta
                    )
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Lujo Mexicano Contemporáneo",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = TextDarkSecondary
                    )
                )
            }
        }

        // Category Filter Row
        item {
            val categories = listOf("ALL", "BLANCO", "REPOSADO", "AÑEJO", "CRISTALINO", "EDICIONES ESPECIALES")
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("tequila_category_filters"),
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(categories) { cat ->
                    val selected = cat == activeCategory
                    val chipColor = if (selected) AgaveGreen else Color.White.copy(alpha = 0.6f)
                    val textColor = if (selected) WarmWhite else TextDarkPrimary

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(chipColor)
                            .border(
                                width = 1.dp,
                                color = if (selected) Color.Transparent else TextDarkPrimary.copy(alpha = 0.1f),
                                shape = RoundedCornerShape(20.dp)
                            )
                            .clickable { activeCategory = cat }
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                            .testTag("filter_chip_$cat")
                    ) {
                        Text(
                            text = if (cat == "ALL") Localization.get("all", lang).uppercase() else cat,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = textColor
                            )
                        )
                    }
                }
            }
        }

        // Horizontal Product Showcase
        item {
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp)
                    .testTag("tequila_list"),
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(filteredProducts) { prod ->
                    val isSelected = prod.id == selectedId
                    val borderBrush = if (isSelected) {
                        Brush.linearGradient(listOf(BrandGold, ClayTerracotta))
                    } else {
                        Brush.linearGradient(listOf(Color.Transparent, Color.Transparent))
                    }

                    Card(
                        modifier = Modifier
                            .width(160.dp)
                            .fillMaxHeight()
                            .clickable { viewModel.selectProduct(prod.id) }
                            .testTag("tequila_item_${prod.id}"),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White.copy(alpha = 0.6f)
                        ),
                        border = BorderStroke(if (isSelected) 2.dp else 1.dp, borderBrush)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(100.dp)
                                    .clip(RoundedCornerShape(8.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.img_patron_bottles),
                                    contentDescription = prod.name,
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Crop
                                )
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = prod.name,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = TextDarkPrimary,
                                    textAlign = TextAlign.Center
                                )
                                Text(
                                    text = prod.category,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = ClayTerracotta
                                )
                            }
                        }
                    }
                }
            }
        }

        // Selected Bottle Interactive Experience Section
        selectedProduct?.let { prod ->
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .testTag("bottle_experience_panel"),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White.copy(alpha = 0.75f)
                    ),
                    border = BorderStroke(1.dp, Color(0x111A1A1A))
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = Localization.get("explore_bottle", lang),
                            style = MaterialTheme.typography.labelLarge.copy(
                                letterSpacing = 2.sp,
                                color = TextDarkSecondary
                            )
                        )
                        Spacer(modifier = Modifier.height(16.dp))

                        // Interactive Rotatable Bottle Canvas
                        Box(
                            modifier = Modifier
                                .size(240.dp)
                                .pointerInput(Unit) {
                                    detectDragGestures { change, dragAmount ->
                                        change.consume()
                                        // Spin bottle horizontally
                                        viewModel.rotateBottle(-dragAmount.x * 0.4f)
                                    }
                                }
                                .testTag("rotatable_bottle"),
                            contentAlignment = Alignment.Center
                        ) {
                            // Render double layer with rotation to emulate 3D physical rotation
                            Image(
                                painter = painterResource(id = R.drawable.img_patron_bottles),
                                contentDescription = "Rotatable bottle highlight",
                                modifier = Modifier
                                    .size(200.dp)
                                    .rotate(rotationAngle)
                                    .clip(CircleShape),
                                contentScale = ContentScale.Crop
                            )

                            // Subtle rotation compass
                            Canvas(modifier = Modifier.size(230.dp)) {
                                drawCircle(
                                    color = BrandGold.copy(alpha = 0.2f),
                                    style = androidx.compose.ui.graphics.drawscope.Stroke(width = 4f)
                                )
                            }
                        }

                        Text(
                            text = Localization.get("rotate_instruction", lang),
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontStyle = FontStyle.Italic,
                                color = TextDarkSecondary
                            ),
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        // Detailed Metadata Specs
                        Text(
                            text = prod.name,
                            style = MaterialTheme.typography.displayMedium,
                            color = TextDarkPrimary
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (lang == "es") prod.descriptionEs else prod.descriptionEn,
                            style = MaterialTheme.typography.bodyLarge,
                            color = TextDarkSecondary,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(20.dp))
                        Divider(color = Color(0x111A1A1A))
                        Spacer(modifier = Modifier.height(16.dp))

                        // Tasting profile Grid
                        TastingProfileRow(
                            label = Localization.get("aroma", lang),
                            text = if (lang == "es") prod.aromaEs else prod.aromaEn,
                            icon = Icons.Outlined.Eco
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        TastingProfileRow(
                            label = Localization.get("palate", lang),
                            text = if (lang == "es") prod.palateEs else prod.palateEn,
                            icon = Icons.Outlined.LocalFlorist
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        TastingProfileRow(
                            label = Localization.get("finish", lang),
                            text = if (lang == "es") prod.finishEs else prod.finishEn,
                            icon = Icons.Outlined.WineBar
                        )

                        Spacer(modifier = Modifier.height(16.dp))
                        Divider(color = Color(0x111A1A1A))
                        Spacer(modifier = Modifier.height(16.dp))

                        // Extra geographical and craftsman specs
                        BulletSpecRow(Localization.get("production", lang), if (lang == "es") prod.productionEs else prod.productionEn)
                        BulletSpecRow(Localization.get("suggested_serve", lang), if (lang == "es") prod.suggestedServeEs else prod.suggestedServeEn)
                        BulletSpecRow(Localization.get("food_pairing", lang), if (lang == "es") prod.foodPairingEs else prod.foodPairingEn)
                        BulletSpecRow(Localization.get("provenance", lang), if (lang == "es") prod.provenanceEs else prod.provenanceEn)

                        Spacer(modifier = Modifier.height(24.dp))

                        // Add Tasting Note & Favorite Row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            val isFavFlow = viewModel.isItemFavorite(prod.id)
                            val isFav by isFavFlow.collectAsState(initial = false)

                            IconButton(
                                onClick = { viewModel.toggleFavorite(prod.id, "PRODUCT") },
                                modifier = Modifier.testTag("btn_favorite_product")
                            ) {
                                Icon(
                                    imageVector = if (isFav) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                    contentDescription = "Favorite",
                                    tint = if (isFav) EarthRed else TextDarkPrimary
                                )
                            }

                            Button(
                                onClick = { isNoteDialogOpen = true },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = AgaveGreen
                                ),
                                shape = RoundedCornerShape(20.dp),
                                modifier = Modifier.testTag("btn_add_tasting_note")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Create,
                                    contentDescription = "Tasting Note",
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = Localization.get("new_note", lang),
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    // Interactive Tasting Notes dialog overlay
    if (isNoteDialogOpen && selectedProduct != null) {
        Dialog(
            onDismissRequest = { isNoteDialogOpen = false },
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            TastingNoteForm(
                viewModel = viewModel,
                tequilaId = selectedProduct.id,
                tequilaName = selectedProduct.name,
                lang = lang,
                onDismiss = { isNoteDialogOpen = false }
            )
        }
    }
}

@Composable
fun TastingProfileRow(label: String, text: String, icon: ImageVector) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = AgaveGreen,
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(
                text = label.uppercase(),
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = ClayTerracotta
                )
            )
            Text(
                text = text,
                style = MaterialTheme.typography.bodyLarge,
                color = TextDarkPrimary
            )
        }
    }
}

@Composable
fun BulletSpecRow(title: String, description: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium.copy(
                color = AgaveGreen,
                fontSize = 14.sp
            )
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = description,
            style = MaterialTheme.typography.bodyLarge,
            color = TextDarkSecondary
        )
        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Composable
fun TastingNoteForm(
    viewModel: PatronViewModel,
    tequilaId: String,
    tequilaName: String,
    lang: String,
    onDismiss: () -> Unit
) {
    var rating by remember { mutableStateOf(5) }
    var colorText by remember { mutableStateOf("") }
    var aromaText by remember { mutableStateOf("") }
    var palateText by remember { mutableStateOf("") }
    var finishText by remember { mutableStateOf("") }
    var customNotes by remember { mutableStateOf("") }

    Card(
        modifier = Modifier
            .fillMaxWidth(0.92f)
            .padding(vertical = 24.dp)
            .statusBarsPadding()
            .navigationBarsPadding()
            .testTag("tasting_note_dialog"),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = WarmWhite)
    ) {
        Column(
            modifier = Modifier
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = Localization.get("tasting_notes", lang).uppercase(),
                style = MaterialTheme.typography.titleLarge.copy(
                    letterSpacing = 2.sp,
                    color = ClayTerracotta
                )
            )
            Text(
                text = tequilaName,
                style = MaterialTheme.typography.headlineMedium,
                color = TextDarkPrimary
            )

            // Rating Stars
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = Localization.get("rating", lang) + ":",
                    style = MaterialTheme.typography.titleMedium
                )
                (1..5).forEach { star ->
                    IconButton(
                        onClick = { rating = star },
                        modifier = Modifier.size(36.dp)
                    ) {
                        Icon(
                            imageVector = if (star <= rating) Icons.Default.Star else Icons.Default.StarBorder,
                            contentDescription = "$star Stars",
                            tint = BrandGold,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }
            }

            // Input Fields
            LuxuryTextField(
                value = colorText,
                onValueChange = { colorText = it },
                label = Localization.get("color_label", lang),
                testTag = "input_note_color"
            )

            LuxuryTextField(
                value = aromaText,
                onValueChange = { aromaText = it },
                label = Localization.get("aroma", lang),
                testTag = "input_note_aroma"
            )

            LuxuryTextField(
                value = palateText,
                onValueChange = { palateText = it },
                label = Localization.get("palate", lang),
                testTag = "input_note_palate"
            )

            LuxuryTextField(
                value = finishText,
                onValueChange = { finishText = it },
                label = Localization.get("finish", lang),
                testTag = "input_note_finish"
            )

            LuxuryTextField(
                value = customNotes,
                onValueChange = { customNotes = it },
                label = Localization.get("notes_placeholder", lang),
                singleLine = false,
                testTag = "input_note_custom"
            )

            // Action Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = onDismiss,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = TextDarkPrimary),
                    border = BorderStroke(1.dp, TextDarkPrimary.copy(alpha = 0.2f))
                ) {
                    Text(text = "CANCELAR")
                }

                Button(
                    onClick = {
                        viewModel.saveTastingNote(
                            tequilaId = tequilaId,
                            tequilaName = tequilaName,
                            rating = rating,
                            color = colorText,
                            aroma = aromaText,
                            palate = palateText,
                            finish = finishText,
                            notes = customNotes
                        )
                        onDismiss()
                    },
                    modifier = Modifier.weight(1.5f).testTag("btn_save_tasting_note"),
                    colors = ButtonDefaults.buttonColors(containerColor = TextDarkPrimary)
                ) {
                    Text(text = Localization.get("save_note", lang))
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LuxuryTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    singleLine: Boolean = true,
    testTag: String
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(text = label, style = MaterialTheme.typography.bodyMedium) },
        modifier = Modifier
            .fillMaxWidth()
            .testTag(testTag),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = AgaveGreen,
            unfocusedBorderColor = TextDarkPrimary.copy(alpha = 0.15f),
            focusedLabelColor = AgaveGreen,
            unfocusedLabelColor = TextDarkSecondary
        ),
        shape = RoundedCornerShape(12.dp),
        singleLine = singleLine,
        maxLines = if (singleLine) 1 else 4
    )
}


// ==========================================
// 3. COCKTAIL DISCOVERY & RECIPES ENGINE
// ==========================================
@Composable
fun CocktailsScreen(viewModel: PatronViewModel) {
    val lang by viewModel.currentLanguage.collectAsState()
    val allCocktails by viewModel.cocktails.collectAsState()
    val selectedProfile by viewModel.selectedProfile.collectAsState()
    val selectedIngredients by viewModel.selectedIngredients.collectAsState()
    val isBarMode by viewModel.isBarMode.collectAsState()
    val batchMultiplier by viewModel.batchMultiplier.collectAsState()

    // Dynamic Filtering Engine
    val filteredCocktails = remember(allCocktails, selectedProfile, selectedIngredients) {
        allCocktails.filter { cock ->
            val profileMatch = selectedProfile == null || cock.profiles.split(",").contains(selectedProfile)
            val ingredientMatch = selectedIngredients.isEmpty() || selectedIngredients.all { cock.ingredientsList.split(",").contains(it) }
            profileMatch && ingredientMatch
        }
    }

    var selectedCocktail by remember { mutableStateOf<CocktailEntity?>(null) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("cocktails_screen"),
        contentPadding = PaddingValues(bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // Mode Switch Header
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp)
                    .testTag("bartender_mode_switch_panel"),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isBarMode) Charcoal else Color.White.copy(alpha = 0.75f)
                ),
                border = BorderStroke(1.dp, Color(0x111A1A1A))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = Localization.get("bar_mode", lang).uppercase(),
                            style = MaterialTheme.typography.titleMedium.copy(
                                color = if (isBarMode) BrandGold else AgaveGreen,
                                fontWeight = FontWeight.Bold
                            )
                        )
                        Text(
                            text = Localization.get("bar_mode_desc", lang),
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = if (isBarMode) TextLightSecondary else TextDarkSecondary
                            )
                        )
                    }
                    Switch(
                        checked = isBarMode,
                        onCheckedChange = { viewModel.setBarMode(it) },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = BrandGold,
                            checkedTrackColor = AgaveDeep
                        ),
                        modifier = Modifier.testTag("switch_bar_mode")
                    )
                }
            }
        }

        if (selectedCocktail == null) {
            // Filter configuration panel
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .testTag("cocktail_filters_card"),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.5f)),
                    border = BorderStroke(1.dp, Color(0x111A1A1A))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = Localization.get("profile_filter", lang).uppercase(),
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = ClayTerracotta
                            )
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        // Profile Row
                        val profiles = listOf("DULCE", "CÍTRICO", "FRESCO", "SECO", "AHUMADO", "INTENSO")
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(profiles) { prof ->
                                val selected = selectedProfile == prof
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(if (selected) AgaveGreen else Color.White)
                                        .border(1.dp, if (selected) Color.Transparent else Color(0x221A1A1A), RoundedCornerShape(12.dp))
                                        .clickable { viewModel.toggleProfileFilter(prof) }
                                        .padding(horizontal = 12.dp, vertical = 6.dp)
                                        .testTag("profile_filter_$prof")
                                ) {
                                    Text(
                                        text = prof,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = if (selected) WarmWhite else TextDarkPrimary,
                                            fontWeight = FontWeight.Bold
                                        )
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = Localization.get("ingredient_filter", lang).uppercase(),
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = ClayTerracotta
                            )
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        // Ingredient Row
                        val ingredients = listOf("LIMON", "TORONJA", "NARANJA", "AGAVE", "CHILE", "MENTA", "JENGIBRE")
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(ingredients) { ing ->
                                val selected = selectedIngredients.contains(ing)
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(if (selected) ClayTerracotta else Color.White)
                                        .border(1.dp, if (selected) Color.Transparent else Color(0x221A1A1A), RoundedCornerShape(12.dp))
                                        .clickable { viewModel.toggleIngredientFilter(ing) }
                                        .padding(horizontal = 12.dp, vertical = 6.dp)
                                        .testTag("ingredient_filter_$ing")
                                ) {
                                    Text(
                                        text = ing,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = if (selected) WarmWhite else TextDarkPrimary,
                                            fontWeight = FontWeight.Bold
                                        )
                                    )
                                }
                            }
                        }

                        if (selectedProfile != null || selectedIngredients.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(12.dp))
                            TextButton(
                                onClick = { viewModel.clearCocktailFilters() },
                                modifier = Modifier.align(Alignment.End).testTag("btn_clear_filters")
                            ) {
                                Text(
                                    text = Localization.get("clear_filters", lang),
                                    style = MaterialTheme.typography.labelLarge.copy(color = EarthRed)
                                )
                            }
                        }
                    }
                }
            }

            // Cocktail List
            if (filteredCocktails.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(40.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = Localization.get("no_cocktails_found", lang),
                            style = MaterialTheme.typography.bodyLarge,
                            color = TextDarkSecondary
                        )
                    }
                }
            } else {
                items(filteredCocktails) { cock ->
                    CocktailListItem(
                        cock = cock,
                        lang = lang,
                        isBarMode = isBarMode,
                        onClick = { selectedCocktail = cock }
                    )
                }
            }
        } else {
            // Detailed Recipe card mode
            item {
                IconButton(
                    onClick = { selectedCocktail = null },
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .testTag("btn_close_recipe")
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back")
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(text = Localization.get("btn_back", lang), style = MaterialTheme.typography.titleMedium)
                    }
                }
            }

            item {
                val isFavFlow = viewModel.isItemFavorite(selectedCocktail!!.id)
                val isFav by isFavFlow.collectAsState(initial = false)

                CocktailDetailedCard(
                    cock = selectedCocktail!!,
                    lang = lang,
                    isBarMode = isBarMode,
                    multiplier = batchMultiplier,
                    isFav = isFav,
                    onToggleFav = { viewModel.toggleFavorite(selectedCocktail!!.id, "COCKTAIL") },
                    onMultiplierChange = { viewModel.setBatchMultiplier(it) }
                )
            }
        }
    }
}

@Composable
fun CocktailListItem(
    cock: CocktailEntity,
    lang: String,
    isBarMode: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .clickable { onClick() }
            .testTag("cocktail_item_${cock.id}"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isBarMode) Charcoal else Color.White.copy(alpha = 0.7f)
        ),
        border = BorderStroke(1.dp, if (isBarMode) DividerGold else Color(0x111A1A1A))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_paloma_cocktail),
                    contentDescription = cock.name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = cock.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = if (isBarMode) BrandGold else TextDarkPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (lang == "es") cock.descriptionEs else cock.descriptionEn,
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (isBarMode) TextLightSecondary else TextDarkSecondary,
                    maxLines = 2
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Text(
                        text = "⏱ " + (if (lang == "es") cock.timeEs else cock.timeEn),
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = if (isBarMode) BrandGold else ClayTerracotta
                        )
                    )
                    Text(
                        text = "⚡ " + (if (lang == "es") cock.difficultyEs else cock.difficultyEn),
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = if (isBarMode) BrandGold else ClayTerracotta
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun CocktailDetailedCard(
    cock: CocktailEntity,
    lang: String,
    isBarMode: Boolean,
    multiplier: Int,
    isFav: Boolean,
    onToggleFav: () -> Unit,
    onMultiplierChange: (Int) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .testTag("cocktail_recipe_detailed"),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isBarMode) Charcoal else Color.White.copy(alpha = 0.85f)
        ),
        border = BorderStroke(2.dp, if (isBarMode) BrandGold else DividerGold)
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "RECETA DE AUTOR",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = if (isBarMode) BrandGold else ClayTerracotta,
                            letterSpacing = 2.sp,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = cock.name,
                        style = MaterialTheme.typography.displayMedium,
                        color = if (isBarMode) BrandGold else TextDarkPrimary
                    )
                }

                IconButton(onClick = onToggleFav) {
                    Icon(
                        imageVector = if (isFav) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Favorite",
                        tint = if (isFav) EarthRed else (if (isBarMode) BrandGold else TextDarkPrimary)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Professional batch calculator for bartenders
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("batch_calculator"),
                colors = CardDefaults.cardColors(
                    containerColor = if (isBarMode) Color.Black else Color.White.copy(alpha = 0.5f)
                ),
                border = BorderStroke(1.dp, Color(0x111A1A1A))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = Localization.get("calculator", lang).uppercase(),
                        style = MaterialTheme.typography.titleMedium.copy(
                            color = if (isBarMode) BrandGold else AgaveGreen,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    Text(
                        text = Localization.get("batch_multiply_desc", lang),
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (isBarMode) TextLightSecondary else TextDarkSecondary
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = Localization.get("servings", lang) + ": $multiplier",
                            style = MaterialTheme.typography.headlineLarge.copy(
                                color = if (isBarMode) BrandGold else TextDarkPrimary
                            )
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            IconButton(
                                onClick = { if (multiplier > 1) onMultiplierChange(multiplier - 1) },
                                modifier = Modifier
                                    .background(if (isBarMode) Charcoal else WarmWhite, CircleShape)
                                    .testTag("btn_multiply_decrease")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Remove,
                                    contentDescription = "Decrease",
                                    tint = if (isBarMode) BrandGold else TextDarkPrimary
                                )
                            }
                            IconButton(
                                onClick = { onMultiplierChange(multiplier + 1) },
                                modifier = Modifier
                                    .background(if (isBarMode) Charcoal else WarmWhite, CircleShape)
                                    .testTag("btn_multiply_increase")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Add,
                                    contentDescription = "Increase",
                                    tint = if (isBarMode) BrandGold else TextDarkPrimary
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Scaling list ingredients
            Text(
                text = Localization.get("ingredients", lang).uppercase(),
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = if (isBarMode) BrandGold else ClayTerracotta,
                    letterSpacing = 1.sp
                )
            )
            Spacer(modifier = Modifier.height(8.dp))

            val originalIngredients = if (lang == "es") cock.ingredientsEs else cock.ingredientsEn
            // Parse ingredient lines and multiply quantity values
            val scaledIngredients = remember(originalIngredients, multiplier) {
                originalIngredients.lines().joinToString("\n") { line ->
                    val mlMatch = """(\d+)\s*ml""".toRegex().find(line)
                    if (mlMatch != null) {
                        val originalMl = mlMatch.groupValues[1].toInt()
                        val scaledMl = originalMl * multiplier
                        line.replace(mlMatch.value, "$scaledMl ml")
                    } else {
                        line
                    }
                }
            }

            Text(
                text = scaledIngredients,
                style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 24.sp),
                color = if (isBarMode) TextLightPrimary else TextDarkPrimary
            )

            Spacer(modifier = Modifier.height(20.dp))
            Divider(color = if (isBarMode) DividerGold else Color(0x111A1A1A))
            Spacer(modifier = Modifier.height(20.dp))

            // Preparation steps
            Text(
                text = Localization.get("preparation", lang).uppercase(),
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = if (isBarMode) BrandGold else ClayTerracotta,
                    letterSpacing = 1.sp
                )
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = if (lang == "es") cock.preparationEs else cock.preparationEn,
                style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 24.sp),
                color = if (isBarMode) TextLightPrimary else TextDarkPrimary
            )

            Spacer(modifier = Modifier.height(20.dp))
            Divider(color = if (isBarMode) DividerGold else Color(0x111A1A1A))
            Spacer(modifier = Modifier.height(20.dp))

            // Glassware & Garnish
            Row(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = Localization.get("glassware", lang).uppercase(),
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = if (isBarMode) BrandGold else ClayTerracotta
                        )
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = if (lang == "es") cock.glasswareEs else cock.glasswareEn,
                        style = MaterialTheme.typography.bodyLarge,
                        color = if (isBarMode) TextLightSecondary else TextDarkSecondary
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = Localization.get("garnish", lang).uppercase(),
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = if (isBarMode) BrandGold else ClayTerracotta
                        )
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = if (lang == "es") cock.garnishEs else cock.garnishEn,
                        style = MaterialTheme.typography.bodyLarge,
                        color = if (isBarMode) TextLightSecondary else TextDarkSecondary
                    )
                }
            }
        }
    }
}


// ==========================================
// 4. DISTILLERY, AGAVE CYCLE & ORIGIN MAP
// ==========================================
@Composable
fun DistilleryScreen(viewModel: PatronViewModel) {
    val lang by viewModel.currentLanguage.collectAsState()
    val selectedStep by viewModel.selectedProcessStep.collectAsState()
    val activeHotspotId by viewModel.selectedMapHotspot.collectAsState()

    var isArOpen by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("distillery_screen"),
        contentPadding = PaddingValues(bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // Hero AR scanner entry
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 8.dp)
                    .testTag("ar_scanner_card"),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.8f)),
                border = BorderStroke(1.dp, Color(0x111A1A1A))
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.QrCodeScanner,
                        contentDescription = "AR Scanner",
                        tint = AgaveGreen,
                        modifier = Modifier.size(36.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = Localization.get("ar_camera", lang).uppercase(),
                        style = MaterialTheme.typography.titleMedium,
                        color = TextDarkPrimary
                    )
                    Text(
                        text = Localization.get("ar_desc", lang),
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextDarkSecondary,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = { isArOpen = true },
                        colors = ButtonDefaults.buttonColors(containerColor = TextDarkPrimary),
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier.testTag("btn_open_ar")
                    ) {
                        Text(text = Localization.get("ar_scan_btn", lang))
                    }
                }
            }
        }

        // Jalisco Vector Interactive Map
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .testTag("jalisco_map_card"),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.65f)),
                border = BorderStroke(1.dp, Color(0x111A1A1A))
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = Localization.get("jalisco_map", lang).uppercase(),
                        style = MaterialTheme.typography.titleLarge.copy(
                            color = ClayTerracotta,
                            letterSpacing = 1.sp
                        )
                    )
                    Text(
                        text = Localization.get("map_desc", lang),
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextDarkSecondary
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Simulated Vector Map Grid
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp)
                            .background(WarmSand.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                            .border(1.dp, Color(0x111A1A1A), RoundedCornerShape(12.dp))
                            .testTag("jalisco_vector_map"),
                        contentAlignment = Alignment.Center
                    ) {
                        // Drawing some raw contour boundaries representing Jalisco regions
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            drawCircle(color = Color(0x33B45338), radius = 120f, center = Offset(size.width * 0.4f, size.height * 0.5f))
                            drawCircle(color = Color(0x22005F41), radius = 180f, center = Offset(size.width * 0.6f, size.height * 0.4f))
                        }

                        // Hotspots placement
                        HotspotMarker(
                            label = "Atotonilco (Hacienda)",
                            selected = activeHotspotId == "distillery",
                            alignOffset = Offset(-60f, -20f),
                            onClick = { viewModel.selectMapHotspot("distillery") },
                            modifier = Modifier.testTag("hotspot_distillery")
                        )

                        HotspotMarker(
                            label = "Los Altos",
                            selected = activeHotspotId == "highlands",
                            alignOffset = Offset(80f, -40f),
                            onClick = { viewModel.selectMapHotspot("highlands") },
                            modifier = Modifier.testTag("hotspot_highlands")
                        )

                        HotspotMarker(
                            label = "El Valle",
                            selected = activeHotspotId == "valley",
                            alignOffset = Offset(-100f, 60f),
                            onClick = { viewModel.selectMapHotspot("valley") },
                            modifier = Modifier.testTag("hotspot_valley")
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Explanatory detail of active hotspot
                    AnimatedContent(targetState = activeHotspotId) { hotspot ->
                        val (title, body) = when (hotspot) {
                            "highlands" -> Pair(
                                Localization.get("map_highlands_title", lang),
                                Localization.get("map_highlands_desc", lang)
                            )
                            "valley" -> Pair(
                                Localization.get("map_valley_title", lang),
                                Localization.get("map_valley_desc", lang)
                            )
                            else -> Pair(
                                Localization.get("map_distillery_title", lang),
                                Localization.get("map_distillery_desc", lang)
                            )
                        }

                        Column(modifier = Modifier.testTag("map_info_panel")) {
                            Text(
                                text = title,
                                style = MaterialTheme.typography.titleMedium.copy(color = AgaveGreen, fontWeight = FontWeight.Bold)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = body,
                                style = MaterialTheme.typography.bodyLarge,
                                color = TextDarkSecondary
                            )
                        }
                    }
                }
            }
        }

        // Interactive Agave Cycle timeline section
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .testTag("agave_timeline_card"),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.65f)),
                border = BorderStroke(1.dp, Color(0x111A1A1A))
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = Localization.get("agave_timeline", lang).uppercase(),
                        style = MaterialTheme.typography.titleLarge.copy(
                            color = ClayTerracotta,
                            letterSpacing = 1.sp
                        )
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    val steps = listOf(
                        Localization.get("agave", lang),
                        Localization.get("cosecha", lang),
                        Localization.get("horno", lang),
                        Localization.get("extraccion", lang),
                        Localization.get("fermentacion", lang),
                        Localization.get("destilacion_timeline", lang),
                        Localization.get("maduracion", lang),
                        Localization.get("tequila", lang)
                    )

                    // Horizontal step buttons
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.testTag("timeline_row")
                    ) {
                        itemsIndexed(steps) { idx, step ->
                            val isSelected = idx == selectedStep
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(if (isSelected) AgaveGreen else Color.White)
                                    .clickable { viewModel.selectProcessStep(idx) }
                                    .border(1.dp, Color(0x111A1A1A), RoundedCornerShape(12.dp))
                                    .padding(horizontal = 14.dp, vertical = 8.dp)
                                    .testTag("timeline_step_$idx")
                            ) {
                                Text(
                                    text = step.uppercase(),
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = if (isSelected) WarmWhite else TextDarkPrimary,
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Detail cards corresponding to selected step
                    val stepDescriptionKey = when (selectedStep) {
                        0 -> "campos_desc"
                        1 -> "campos_desc" // Harvest details are part of fields cycle
                        2 -> "hornos_desc"
                        3 -> "hornos_desc" // Extraction description falls under cooking and milling
                        4 -> "destilacion_desc" // Fermentation and distillation details
                        5 -> "destilacion_desc"
                        6 -> "envejecimiento_desc"
                        else -> "embotellado_desc"
                    }

                    val stepTitle = steps[selectedStep]
                    val stepDesc = Localization.get(stepDescriptionKey, lang)

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("timeline_detail_panel")
                    ) {
                        Text(
                            text = "${selectedStep + 1}. $stepTitle",
                            style = MaterialTheme.typography.headlineMedium.copy(color = AgaveGreen)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = stepDesc,
                            style = MaterialTheme.typography.bodyLarge,
                            color = TextDarkSecondary
                        )
                    }
                }
            }
        }

        // Virtual Distillery Walkthrough
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
            ) {
                Text(
                    text = Localization.get("distillery_walk", lang).uppercase(),
                    style = MaterialTheme.typography.titleLarge.copy(
                        color = ClayTerracotta,
                        letterSpacing = 1.sp
                    )
                )
                Text(
                    text = Localization.get("walkthrough_desc", lang),
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextDarkSecondary
                )
            }
        }

        val walkLocations = listOf(
            Pair("hacienda", "hacienda_desc"),
            Pair("campos", "campos_desc"),
            Pair("hornos", "hornos_desc"),
            Pair("destilacion", "destilacion_desc"),
            Pair("envejecimiento", "envejecimiento_desc"),
            Pair("embotellado", "embotellado_desc")
        )

        items(walkLocations) { (titleKey, descKey) ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .testTag("walk_card_$titleKey"),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.7f)),
                border = BorderStroke(1.dp, Color(0x111A1A1A))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = Localization.get(titleKey, lang),
                        style = MaterialTheme.typography.titleLarge.copy(color = AgaveGreen)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = Localization.get(descKey, lang),
                        style = MaterialTheme.typography.bodyLarge,
                        color = TextDarkSecondary
                    )
                }
            }
        }
    }

    if (isArOpen) {
        Dialog(
            onDismissRequest = { isArOpen = false },
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            ArScannerDialog(
                viewModel = viewModel,
                lang = lang,
                onDismiss = { isArOpen = false }
            )
        }
    }
}

@Composable
fun HotspotMarker(
    label: String,
    selected: Boolean,
    alignOffset: Offset,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .offset(x = alignOffset.x.dp, y = alignOffset.y.dp)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        val animationScale by rememberInfiniteTransition().animateFloat(
            initialValue = 1f,
            targetValue = 1.5f,
            animationSpec = infiniteRepeatable(
                animation = tween(1200, easing = LinearEasing),
                repeatMode = RepeatMode.Reverse
            )
        )

        // Radar circle pulse
        Box(
            modifier = Modifier
                .size(24.dp)
                .rotate(animationScale * 360f)
                .background(
                    if (selected) ClayTerracotta.copy(alpha = 0.3f) else AgaveGreen.copy(alpha = 0.2f),
                    CircleShape
                )
        )

        // Solid core
        Box(
            modifier = Modifier
                .size(12.dp)
                .background(
                    if (selected) ClayTerracotta else AgaveGreen,
                    CircleShape
                )
        )
    }
}

@Composable
fun ArScannerDialog(
    viewModel: PatronViewModel,
    lang: String,
    onDismiss: () -> Unit
) {
    val detectedTarget by viewModel.arDetectedTarget.collectAsState()

    Card(
        modifier = Modifier
            .fillMaxSize()
            .testTag("ar_scanner_dialog"),
        shape = RoundedCornerShape(0.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Black)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Simulated Camera feeds representing scanning matrix
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(28.dp),
                verticalArrangement = Arrangement.SpaceBetween,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Top header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "PATRÓN AR CAMERA",
                        style = MaterialTheme.typography.titleMedium.copy(color = WarmWhite, letterSpacing = 2.sp)
                    )

                    IconButton(onClick = onDismiss) {
                        Icon(imageVector = Icons.Default.Close, contentDescription = "Close Scanner", tint = WarmWhite)
                    }
                }

                // Scanning bracket HUD in center
                Box(
                    modifier = Modifier
                        .size(280.dp)
                        .border(2.dp, Brush.linearGradient(listOf(BrandGold, ClayTerracotta)), RoundedCornerShape(24.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    val scanLineY by rememberInfiniteTransition().animateFloat(
                        initialValue = -120f,
                        targetValue = 120f,
                        animationSpec = infiniteRepeatable(
                            animation = tween(2000, easing = LinearOutSlowInEasing),
                            repeatMode = RepeatMode.Reverse
                        )
                    )

                    // Laser line
                    Divider(
                        color = BrandGold,
                        thickness = 2.dp,
                        modifier = Modifier
                            .fillMaxWidth(0.85f)
                            .offset(y = scanLineY.dp)
                    )

                    if (detectedTarget != null) {
                        Column(
                            modifier = Modifier
                                .background(Color.Black.copy(alpha = 0.85f), RoundedCornerShape(12.dp))
                                .padding(16.dp)
                                .testTag("ar_detected_card"),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(imageVector = Icons.Default.CheckCircle, contentDescription = "Detected", tint = BrandGold, modifier = Modifier.size(32.dp))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = Localization.get("ar_detected_title", lang),
                                style = MaterialTheme.typography.headlineLarge.copy(color = WarmWhite)
                            )
                            Text(
                                text = when (detectedTarget) {
                                    PatronViewModel.ArTarget.BOTTLE -> "Patrón Tequila Bottle Core"
                                    PatronViewModel.ArTarget.COCKTAIL -> "Craft Paloma / Margarita Mix"
                                    else -> "Organic Jalisco Weber Agave Core"
                                },
                                style = MaterialTheme.typography.bodyLarge,
                                color = TextLightSecondary,
                                textAlign = TextAlign.Center
                            )
                        }
                    } else {
                        Text(
                            text = Localization.get("ar_scanning", lang),
                            style = MaterialTheme.typography.bodyMedium.copy(color = TextLightSecondary),
                            textAlign = TextAlign.Center
                        )
                    }
                }

                // Interaction controls to mock scanned triggers
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "SIMULAR DETECCIÓN DE ELEMENTOS:",
                        style = MaterialTheme.typography.labelSmall.copy(color = TextLightSecondary)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = { viewModel.detectArTarget(PatronViewModel.ArTarget.BOTTLE) },
                            colors = ButtonDefaults.buttonColors(containerColor = Charcoal),
                            modifier = Modifier.testTag("btn_mock_ar_bottle")
                        ) {
                            Text(text = "BOTELLA", color = BrandGold)
                        }
                        Button(
                            onClick = { viewModel.detectArTarget(PatronViewModel.ArTarget.COCKTAIL) },
                            colors = ButtonDefaults.buttonColors(containerColor = Charcoal),
                            modifier = Modifier.testTag("btn_mock_ar_cocktail")
                        ) {
                            Text(text = "CÓCTEEL", color = BrandGold)
                        }
                        Button(
                            onClick = { viewModel.detectArTarget(PatronViewModel.ArTarget.AGAVE) },
                            colors = ButtonDefaults.buttonColors(containerColor = Charcoal),
                            modifier = Modifier.testTag("btn_mock_ar_agave")
                        ) {
                            Text(text = "AGAVE", color = BrandGold)
                        }
                    }
                }
            }
        }
    }
}


// ==========================================
// 5. SIGNATURE EXPERIENCES & RESERVATIONS MARKETPLACE
// ==========================================
@Composable
fun ExperiencesScreen(viewModel: PatronViewModel) {
    val lang by viewModel.currentLanguage.collectAsState()
    val allExperiences by viewModel.experiences.collectAsState()

    var bookingExperienceId by remember { mutableStateOf<String?>(null) }
    val bookingExperience = remember(allExperiences, bookingExperienceId) {
        allExperiences.find { it.id == bookingExperienceId }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("experiences_screen"),
        contentPadding = PaddingValues(bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // Title
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = Localization.get("experiences", lang).uppercase(),
                    style = MaterialTheme.typography.titleLarge.copy(
                        letterSpacing = 2.sp,
                        color = ClayTerracotta
                    )
                )
                Text(
                    text = "El arte de vivir con intención.",
                    style = MaterialTheme.typography.bodyMedium.copy(color = TextDarkSecondary)
                )
            }
        }

        items(allExperiences) { exp ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .testTag("experience_item_${exp.id}"),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.75f)),
                border = BorderStroke(1.dp, Color(0x111A1A1A))
            ) {
                Column {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp)
                    ) {
                        Image(
                            painter = painterResource(
                                id = if (exp.id == "tasting_hacienda") R.drawable.img_patron_hero else R.drawable.img_paloma_cocktail
                            ),
                            contentDescription = exp.nameEs,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    }

                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = if (lang == "es") exp.nameEs else exp.nameEn,
                            style = MaterialTheme.typography.headlineLarge,
                            color = TextDarkPrimary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (lang == "es") exp.descriptionEs else exp.descriptionEn,
                            style = MaterialTheme.typography.bodyLarge,
                            color = TextDarkSecondary
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        // Details specs
                        DetailBadgeRow(Icons.Default.Event, exp.date)
                        DetailBadgeRow(Icons.Default.Place, if (lang == "es") exp.locationEs else exp.locationEn)
                        DetailBadgeRow(Icons.Default.Schedule, if (lang == "es") exp.durationEs else exp.durationEn)
                        DetailBadgeRow(Icons.Default.Payment, if (lang == "es") exp.priceEs else exp.priceEn)

                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${Localization.get("reservation_slots", lang)}: ${exp.availableSlots}",
                                style = MaterialTheme.typography.titleMedium.copy(color = ClayTerracotta)
                            )

                            Button(
                                onClick = { bookingExperienceId = exp.id },
                                colors = ButtonDefaults.buttonColors(containerColor = TextDarkPrimary),
                                shape = RoundedCornerShape(20.dp),
                                modifier = Modifier.testTag("btn_book_${exp.id}")
                            ) {
                                Text(text = Localization.get("reservation_title", lang).uppercase())
                            }
                        }
                    }
                }
            }
        }
    }

    if (bookingExperience != null) {
        Dialog(
            onDismissRequest = { bookingExperienceId = null },
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            ReservationForm(
                viewModel = viewModel,
                experience = bookingExperience,
                lang = lang,
                onDismiss = { bookingExperienceId = null }
            )
        }
    }
}

@Composable
fun DetailBadgeRow(icon: ImageVector, text: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(imageVector = icon, contentDescription = null, tint = AgaveGreen, modifier = Modifier.size(16.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = text, style = MaterialTheme.typography.bodyLarge, color = TextDarkSecondary)
    }
}

@Composable
fun ReservationForm(
    viewModel: PatronViewModel,
    experience: ExperienceEntity,
    lang: String,
    onDismiss: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf(2) }
    var success by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth(0.92f)
            .padding(vertical = 24.dp)
            .statusBarsPadding()
            .navigationBarsPadding()
            .testTag("reservation_dialog"),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = WarmWhite)
    ) {
        Column(
            modifier = Modifier
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = Localization.get("reservation_title", lang).uppercase(),
                style = MaterialTheme.typography.titleLarge.copy(
                    letterSpacing = 2.sp,
                    color = ClayTerracotta
                )
            )

            Text(
                text = if (lang == "es") experience.nameEs else experience.nameEn,
                style = MaterialTheme.typography.headlineMedium,
                color = TextDarkPrimary,
                textAlign = TextAlign.Center
            )

            if (!success) {
                LuxuryTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = Localization.get("res_name", lang),
                    testTag = "input_res_name"
                )

                LuxuryTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = Localization.get("res_email", lang),
                    testTag = "input_res_email"
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = Localization.get("res_qty", lang),
                        style = MaterialTheme.typography.bodyLarge
                    )

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        IconButton(
                            onClick = { if (quantity > 1) quantity-- },
                            modifier = Modifier
                                .background(Color.White, CircleShape)
                                .border(1.dp, Color(0x111A1A1A), CircleShape)
                        ) {
                            Icon(imageVector = Icons.Default.Remove, contentDescription = "Less")
                        }

                        Text(
                            text = "$quantity",
                            style = MaterialTheme.typography.headlineLarge,
                            modifier = Modifier.padding(horizontal = 8.dp)
                        )

                        IconButton(
                            onClick = { quantity++ },
                            modifier = Modifier
                                .background(Color.White, CircleShape)
                                .border(1.dp, Color(0x111A1A1A), CircleShape)
                        ) {
                            Icon(imageVector = Icons.Default.Add, contentDescription = "More")
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = TextDarkPrimary),
                        border = BorderStroke(1.dp, TextDarkPrimary.copy(alpha = 0.2f))
                    ) {
                        Text(text = "CANCELAR")
                    }

                    Button(
                        onClick = {
                            viewModel.bookExperience(
                                experienceId = experience.id,
                                experienceName = if (lang == "es") experience.nameEs else experience.nameEn,
                                date = experience.date,
                                time = "18:00",
                                name = name,
                                email = email,
                                quantity = quantity
                            )
                            success = true
                        },
                        enabled = name.isNotBlank() && email.isNotBlank(),
                        modifier = Modifier.weight(1.5f).testTag("btn_confirm_reservation"),
                        colors = ButtonDefaults.buttonColors(containerColor = TextDarkPrimary)
                    ) {
                        Text(text = Localization.get("res_book", lang))
                    }
                }
            } else {
                // Booking confirmed message
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "Success",
                    tint = AgaveGreen,
                    modifier = Modifier.size(64.dp)
                )
                Text(
                    text = Localization.get("res_success", lang),
                    style = MaterialTheme.typography.bodyLarge,
                    color = TextDarkSecondary,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = onDismiss,
                    colors = ButtonDefaults.buttonColors(containerColor = TextDarkPrimary),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = "CERRAR")
                }
            }
        }
    }
}


// ==========================================
// 6. PROFILE, NOTES JOURNAL & LOCATIONS SEARCH
// ==========================================
@Composable
fun MyPatronScreen(viewModel: PatronViewModel) {
    val lang by viewModel.currentLanguage.collectAsState()
    val allFavorites by viewModel.favorites.collectAsState()
    val allNotes by viewModel.tastingNotes.collectAsState()
    val allReservations by viewModel.reservations.collectAsState()
    val allProducts by viewModel.products.collectAsState()
    val allCocktails by viewModel.cocktails.collectAsState()
    val allVenues by viewModel.venues.collectAsState()

    val locationGranted by viewModel.locationPermissionGranted.collectAsState()

    var activeSubTab by remember { mutableStateOf("FAVORITES") }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("my_patron_screen"),
        contentPadding = PaddingValues(bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // App settings configuration header
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 8.dp)
                    .testTag("profile_header_card"),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.8f)),
                border = BorderStroke(1.dp, Color(0x111A1A1A))
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = Localization.get("my_patron", lang).uppercase(),
                        style = MaterialTheme.typography.titleLarge.copy(
                            color = ClayTerracotta,
                            letterSpacing = 1.sp
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Language toggler
                    Button(
                        onClick = { viewModel.setLanguage(if (lang == "es") "en" else "es") },
                        colors = ButtonDefaults.buttonColors(containerColor = TextDarkPrimary),
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier.testTag("btn_toggle_lang")
                    ) {
                        Icon(imageVector = Icons.Default.Language, contentDescription = "Language", modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = Localization.get("btn_lang_switch", lang))
                    }
                }
            }
        }

        // Subtabs bar: FAVORITES, JOURNAL, RESERVATIONS, VENUES
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .testTag("profile_subtabs"),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SubTabButton("FAVORITES", activeSubTab == "FAVORITES", "★ " + Localization.get("my_favorites", lang), { activeSubTab = "FAVORITES" })
                SubTabButton("JOURNAL", activeSubTab == "JOURNAL", "✏ " + Localization.get("tasting_notes", lang), { activeSubTab = "JOURNAL" })
            }
        }

        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SubTabButton("RESERVATIONS", activeSubTab == "RESERVATIONS", "🗓 " + Localization.get("my_reservations", lang), { activeSubTab = "RESERVATIONS" })
                SubTabButton("VENUES", activeSubTab == "VENUES", "📍 " + Localization.get("nearby_bars", lang), { activeSubTab = "VENUES" })
            }
        }

        // Subtab content list dynamic loading
        when (activeSubTab) {
            "FAVORITES" -> {
                if (allFavorites.isEmpty()) {
                    item {
                        EmptyProfileBox(Localization.get("no_favorites", lang))
                    }
                } else {
                    items(allFavorites) { fav ->
                        val matchedProd = allProducts.find { it.id == fav.itemId }
                        val matchedCock = allCocktails.find { it.id == fav.itemId }

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp)
                                .testTag("favorite_item_${fav.itemId}"),
                            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.5f))
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        text = matchedProd?.name ?: matchedCock?.name ?: fav.itemId,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = TextDarkPrimary
                                    )
                                    Text(
                                        text = fav.type,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = ClayTerracotta
                                    )
                                }
                                IconButton(
                                    onClick = { viewModel.toggleFavorite(fav.itemId, fav.type) },
                                    modifier = Modifier.testTag("btn_remove_fav_${fav.itemId}")
                                ) {
                                    Icon(imageVector = Icons.Default.Favorite, contentDescription = "Remove", tint = EarthRed)
                                }
                            }
                        }
                    }
                }
            }

            "JOURNAL" -> {
                if (allNotes.isEmpty()) {
                    item {
                        EmptyProfileBox(Localization.get("empty_notes", lang))
                    }
                } else {
                    items(allNotes) { note ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp)
                                .testTag("tasting_note_item_${note.id}"),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.65f))
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text(text = note.tequilaName, style = MaterialTheme.typography.titleMedium.copy(color = AgaveGreen))
                                        Text(text = "★ ".repeat(note.rating), style = MaterialTheme.typography.labelSmall.copy(color = BrandGold))
                                    }

                                    IconButton(
                                        onClick = { viewModel.deleteTastingNote(note) },
                                        modifier = Modifier.testTag("btn_delete_note_${note.id}")
                                    ) {
                                        Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete", tint = TextDarkSecondary)
                                    }
                                }

                                if (note.color.isNotBlank()) BulletNoteSpec(Localization.get("color_label", lang), note.color)
                                if (note.aroma.isNotBlank()) BulletNoteSpec(Localization.get("aroma", lang), note.aroma)
                                if (note.palate.isNotBlank()) BulletNoteSpec(Localization.get("palate", lang), note.palate)
                                if (note.finish.isNotBlank()) BulletNoteSpec(Localization.get("finish", lang), note.finish)
                                if (note.notes.isNotBlank()) {
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(text = note.notes, style = MaterialTheme.typography.bodyLarge, fontStyle = FontStyle.Italic)
                                }
                            }
                        }
                    }
                }
            }

            "RESERVATIONS" -> {
                val matchedReservations = allReservations
                if (matchedReservations.isEmpty()) {
                    item {
                        EmptyProfileBox(Localization.get("no_favorites", lang))
                    }
                } else {
                    items(matchedReservations) { res ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp)
                                .testTag("reservation_item_${res.id}"),
                            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.65f))
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(text = res.experienceName, style = MaterialTheme.typography.headlineLarge)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(text = "🗓 ${res.date} • 👤 ${res.quantity} paxs", style = MaterialTheme.typography.bodyLarge)
                                Text(text = "📧 ${res.email}", style = MaterialTheme.typography.bodyMedium, color = TextDarkSecondary)
                                Spacer(modifier = Modifier.height(8.dp))
                                Box(
                                    modifier = Modifier
                                        .background(AgaveGreen.copy(alpha = 0.1f), RoundedCornerShape(4.dp))
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                ) {
                                    Text(
                                        text = if (lang == "es") res.statusEs else res.statusEn,
                                        style = MaterialTheme.typography.labelSmall.copy(color = AgaveGreen, fontWeight = FontWeight.Bold)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            "VENUES" -> {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp)
                    ) {
                        Button(
                            onClick = { viewModel.setLocationPermissionGranted(!locationGranted) },
                            colors = ButtonDefaults.buttonColors(containerColor = TextDarkPrimary),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("btn_request_location")
                        ) {
                            Icon(imageVector = Icons.Default.MyLocation, contentDescription = "Location", modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = Localization.get("location_btn", lang))
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = if (locationGranted) Localization.get("location_status", lang) else Localization.get("location_denied", lang),
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontStyle = FontStyle.Italic,
                                color = if (locationGranted) AgaveGreen else EarthRed
                            ),
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

                items(allVenues) { ven ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp)
                            .testTag("venue_item_${ven.id}"),
                        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.6f))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(text = ven.name, style = MaterialTheme.typography.titleMedium, color = TextDarkPrimary)
                                Text(
                                    text = ven.distance,
                                    style = MaterialTheme.typography.labelSmall.copy(color = ClayTerracotta, fontWeight = FontWeight.Bold)
                                )
                            }
                            Text(
                                text = if (lang == "es") ven.typeEs else ven.typeEn,
                                style = MaterialTheme.typography.labelSmall,
                                color = ClayTerracotta
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(text = ven.address, style = MaterialTheme.typography.bodyLarge, color = TextDarkSecondary)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = ven.phone, style = MaterialTheme.typography.bodyMedium, color = TextDarkSecondary)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun RowScope.SubTabButton(
    id: String,
    selected: Boolean,
    text: String,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .weight(1f)
            .clip(RoundedCornerShape(12.dp))
            .background(if (selected) AgaveGreen else Color.White)
            .border(1.dp, if (selected) Color.Transparent else Color(0x111A1A1A), RoundedCornerShape(12.dp))
            .clickable { onClick() }
            .padding(12.dp)
            .testTag("subtab_$id"),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall.copy(
                color = if (selected) WarmWhite else TextDarkPrimary,
                fontWeight = FontWeight.Bold
            ),
            maxLines = 1,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun EmptyProfileBox(text: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(40.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            color = TextDarkSecondary,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun BulletNoteSpec(label: String, text: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp)
    ) {
        Text(
            text = "$label: ",
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, color = ClayTerracotta)
        )
        Text(text = text, style = MaterialTheme.typography.bodyLarge, color = TextDarkPrimary)
    }
}
