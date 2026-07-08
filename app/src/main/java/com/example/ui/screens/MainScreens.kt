package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CurrencyExchange
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocalMall
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.material.icons.filled.Payment
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.ProductEntity
import com.example.ui.Screen
import com.example.ui.StoreViewModel
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppShell(
    viewModel: StoreViewModel,
    content: @Composable (PaddingValues) -> Unit
) {
    val currentScreen by viewModel.currentScreen.collectAsState()
    val cartItems by viewModel.cartItems.collectAsState()
    val userProfile by viewModel.userProfile.collectAsState()

    var showQrScanner by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            if (currentScreen != Screen.Splash && currentScreen != Screen.Auth) {
                TopAppBar(
                    title = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "BAYEZID",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 3.sp,
                                fontFamily = FontFamily.Serif,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "FASHION",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Light,
                                letterSpacing = 3.sp,
                                fontFamily = FontFamily.Serif,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                    },
                    navigationIcon = {
                        if (currentScreen !is Screen.Home) {
                            IconButton(onClick = { viewModel.navigateBack() }) {
                                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Go Back")
                            }
                        }
                    },
                    actions = {
                        // QR Scanner trigger
                        IconButton(onClick = { showQrScanner = true }) {
                            Icon(Icons.Default.QrCodeScanner, contentDescription = "QR Scanner", tint = MaterialTheme.colorScheme.secondary)
                        }

                        // Admin panel quick toggler for evaluation
                        IconButton(onClick = {
                            viewModel.toggleRole()
                        }) {
                            Icon(
                                imageVector = Icons.Default.AdminPanelSettings,
                                contentDescription = "Admin Toggle",
                                tint = if (userProfile?.role == "Admin") MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f)
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface,
                        titleContentColor = MaterialTheme.colorScheme.onSurface
                    ),
                    modifier = Modifier.shadow(2.dp)
                )
            }
        },
        bottomBar = {
            if (currentScreen != Screen.Splash && currentScreen != Screen.Auth) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    tonalElevation = 8.dp
                ) {
                    NavigationBarItem(
                        selected = currentScreen is Screen.Home,
                        onClick = { viewModel.navigateTo(Screen.Home) },
                        icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                        label = { Text(viewModel.tr("Home", "হোম"), fontSize = 10.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.secondary,
                            selectedTextColor = MaterialTheme.colorScheme.secondary,
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    )

                    NavigationBarItem(
                        selected = currentScreen is Screen.Categories,
                        onClick = { viewModel.navigateTo(Screen.Categories) },
                        icon = { Icon(Icons.Default.Category, contentDescription = "Categories") },
                        label = { Text(viewModel.tr("Explore", "ক্যাটাগরি"), fontSize = 10.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.secondary,
                            selectedTextColor = MaterialTheme.colorScheme.secondary,
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    )

                    NavigationBarItem(
                        selected = currentScreen is Screen.Cart,
                        onClick = { viewModel.navigateTo(Screen.Cart) },
                        icon = {
                            val cartCount = cartItems.sumOf { it.quantity }
                            if (cartCount > 0) {
                                BadgedBox(badge = { Badge { Text(cartCount.toString()) } }) {
                                    Icon(Icons.Default.LocalMall, contentDescription = "Cart")
                                }
                            } else {
                                Icon(Icons.Default.LocalMall, contentDescription = "Cart")
                            }
                        },
                        label = { Text(viewModel.tr("Cart", "ব্যাগ"), fontSize = 10.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.secondary,
                            selectedTextColor = MaterialTheme.colorScheme.secondary,
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    )

                    NavigationBarItem(
                        selected = currentScreen is Screen.Dashboard,
                        onClick = { viewModel.navigateTo(Screen.Dashboard) },
                        icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                        label = { Text(viewModel.tr("Profile", "প্রোফাইল"), fontSize = 10.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.secondary,
                            selectedTextColor = MaterialTheme.colorScheme.secondary,
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    )

                    NavigationBarItem(
                        selected = currentScreen is Screen.Chat,
                        onClick = { viewModel.navigateTo(Screen.Chat) },
                        icon = { Icon(Icons.Default.SupportAgent, contentDescription = "Live Chat") },
                        label = { Text(viewModel.tr("Support", "সাপোর্ট"), fontSize = 10.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.secondary,
                            selectedTextColor = MaterialTheme.colorScheme.secondary,
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    )
                }
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
            content(PaddingValues(0.dp))

            // Active Interactive QR/Barcode scanner simulation overlay
            AnimatedVisibility(
                visible = showQrScanner,
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                QrScannerMockOverlay(
                    onClose = { showQrScanner = false },
                    onScanSuccess = { code ->
                        showQrScanner = false
                        viewModel.applyPromoCode(code)
                        viewModel.navigateTo(Screen.Cart)
                    }
                )
            }
        }
    }
}

// 1. HOME SCREEN IMPLEMENTATION
@Composable
fun HomeScreen(viewModel: StoreViewModel, paddingValues: PaddingValues) {
    val products by viewModel.products.collectAsState()
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(scrollState)
            .testTag("home_screen_container")
    ) {
        // Welcome and Hero Banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(240.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_hero_banner),
                contentDescription = "Hero Fashion Banner",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            // Dark premium shade blending
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.85f))
                        )
                    )
            )

            // Hero Text overlays
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(20.dp)
            ) {
                Text(
                    text = viewModel.tr("BAYEZID HAUTE COUTURE", "বায়েজীদ হাউট কোচার"),
                    color = MaterialTheme.colorScheme.secondary, // gold
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = viewModel.tr("SUMMER COUTURE '26", "গ্রীষ্মকালীন সংগ্রহ '২৬"),
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 1.sp,
                    fontFamily = FontFamily.Serif
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = viewModel.tr("Experience the ultimate premium apparel styling.", "অভিজ্ঞতা নিন সেরা প্রিমিয়াম পোশাকের কারুকার্যে।"),
                    color = Color.White.copy(alpha = 0.7f),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Normal
                )
            }

            // Quick Floating Search Launcher
            Card(
                shape = CircleShape,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.95f)),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 16.dp, start = 16.dp, end = 16.dp)
                    .fillMaxWidth()
                    .clickable { viewModel.navigateTo(Screen.Search) }
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Search, contentDescription = "Search icon", tint = Color.Gray)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = viewModel.tr("Search premium sherwanis, sarees, watches...", "খুঁজুন প্রিমিয়াম শেরওয়ানি, শাড়ি, ঘড়ি..."),
                        color = Color.Gray,
                        fontSize = 12.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    Icon(Icons.Default.Mic, contentDescription = "Voice Search icon", tint = MaterialTheme.colorScheme.secondary)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // QUICK CATEGORY NAV CHIPS
        val categoriesList = listOf(
            Pair("Men's Fashion", "পুরুষ"),
            Pair("Women's Fashion", "নারী"),
            Pair("Kids", "শিশু"),
            Pair("Shoes", "জুতো"),
            Pair("Bags", "ব্যাগ"),
            Pair("Watches", "ঘড়ি"),
            Pair("Winter Collection", "শীতকালীন"),
            Pair("Summer Collection", "গ্রীষ্মকালীন")
        )

        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            categoriesList.forEach { cat ->
                Card(
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    modifier = Modifier
                        .border(0.5.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
                        .clickable {
                            viewModel.filterCategory.value = cat.first
                            viewModel.navigateTo(Screen.Search)
                        }
                ) {
                    Text(
                        text = viewModel.tr(cat.first, cat.second),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.5.sp,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // FLASH SALE SECTION WITH REAL COUNTDOWN SIMULATOR
        FlashSaleBanner(viewModel)

        Spacer(modifier = Modifier.height(28.dp))

        // FEATURED COLLECTIONS
        ProductHorizontalGridSection(
            titleEn = "FEATURED COLLECTIONS",
            titleBn = "ফিচার্ড কালেকশন",
            products = products.filter { it.isFeatured },
            viewModel = viewModel
        )

        Spacer(modifier = Modifier.height(28.dp))

        // NEW ARRIVALS
        ProductHorizontalGridSection(
            titleEn = "NEW ARRIVALS",
            titleBn = "নতুন আগমন",
            products = products.filter { it.isNewArrival },
            viewModel = viewModel
        )

        Spacer(modifier = Modifier.height(28.dp))

        // BEST SELLERS
        ProductHorizontalGridSection(
            titleEn = "BEST SELLERS",
            titleBn = "বেস্ট সেলার্স",
            products = products.filter { it.isBestSeller },
            viewModel = viewModel
        )

        Spacer(modifier = Modifier.height(28.dp))

        // REVIEWS & TESTIMONIALS Carousel Mock
        MockReviewsSection(viewModel)

        Spacer(modifier = Modifier.height(32.dp))

        // NEWSLETTER SUBSCRIPTION
        NewsletterSubscriptionBox(viewModel)

        Spacer(modifier = Modifier.height(48.dp))
    }
}

@Composable
fun FlashSaleBanner(viewModel: StoreViewModel) {
    var ticks by remember { mutableStateOf(10500) } // Mock countdown ticks

    LaunchedEffect(key1 = true) {
        while (ticks > 0) {
            delay(1000)
            ticks--
        }
    }

    val hours = ticks / 3600
    val minutes = (ticks % 3600) / 60
    val seconds = ticks % 60
    val timeString = String.format("%02d:%02d:%02d", hours, minutes, seconds)

    val flashProducts = viewModel.products.collectAsState().value.filter { it.isFlashSale }

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = viewModel.tr("FLASH SALE", "ফ্ল্যাশ সেল"),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 1.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.width(12.dp))
                // Animated glowing Timer card
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondary),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        text = timeString,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Text(
                text = viewModel.tr("View All", "সব দেখুন"),
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.clickable {
                    viewModel.filterDiscountOnly.value = true
                    viewModel.navigateTo(Screen.Search)
                }
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            flashProducts.forEach { product ->
                ProductGridItem(product = product, viewModel = viewModel, width = 150.dp)
            }
        }
    }
}

@Composable
fun ProductHorizontalGridSection(
    titleEn: String,
    titleBn: String,
    products: List<ProductEntity>,
    viewModel: StoreViewModel
) {
    if (products.isEmpty()) return

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = viewModel.tr(titleEn, titleBn),
                fontSize = 15.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 1.sp,
                color = MaterialTheme.colorScheme.onBackground
            )

            Text(
                text = viewModel.tr("See More", "আরো দেখুন"),
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.clickable {
                    viewModel.navigateTo(Screen.Categories)
                }
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            products.forEach { product ->
                ProductGridItem(product = product, viewModel = viewModel, width = 160.dp)
            }
        }
    }
}

@Composable
fun ProductGridItem(
    product: ProductEntity,
    viewModel: StoreViewModel,
    width: Dp
) {
    val isWishlisted by viewModel.wishlistItems.collectAsState()
    val wish = isWishlisted.contains(product.id)

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .width(width)
            .clickable { viewModel.navigateTo(Screen.ProductDetail(product.id)) }
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
            ) {
                // Image layer
                val imageRes = if (product.imageResName == "img_app_icon") R.drawable.img_app_icon else R.drawable.img_hero_banner
                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = product.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                // Discount Badge
                if (product.discountPercent > 0) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(8.dp)
                            .clip(RoundedCornerShape(6.dp))
                            .background(MaterialTheme.colorScheme.secondary)
                            .padding(horizontal = 6.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = "-${product.discountPercent}%",
                            color = Color.White,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                // Favorite Toggle
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.85f))
                        .clickable { viewModel.toggleWishlist(product.id) },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (wish) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Wishlist",
                        tint = if (wish) Color.Red else Color.Gray,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            Column(modifier = Modifier.padding(10.dp)) {
                Text(
                    text = product.category.uppercase(),
                    color = MaterialTheme.colorScheme.secondary,
                    fontSize = 8.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 0.5.sp
                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = viewModel.tr(product.name, product.nameBn),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Ratings
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Star, contentDescription = null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(11.dp))
                    Spacer(modifier = Modifier.width(2.dp))
                    Text(
                        text = product.rating.toString(),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                // Price structure
                Row(verticalAlignment = Alignment.CenterVertically) {
                    val discounted = product.price * (1 - product.discountPercent / 100.0)
                    Text(
                        text = viewModel.formatPrice(discounted),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )

                    if (product.discountPercent > 0) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = viewModel.formatPrice(product.price),
                            fontSize = 10.sp,
                            textDecoration = TextDecoration.LineThrough,
                            color = Color.Gray
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun MockReviewsSection(viewModel: StoreViewModel) {
    val reviews = listOf(
        Pair("Bayezid H.", "The Velvet Sherwani is absolutely outstanding. Stitched to pure luxury! Standard fast delivery."),
        Pair("Nusrat J.", "Beautiful Jamdani Saree. The gold work is incredibly premium. Thank you Bayezid Fashion!"),
        Pair("Imran K.", "Ordered the Italian leather Oxford shoes. Excellent premium wooden sole and perfect fit.")
    )

    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = viewModel.tr("CUSTOMER REVIEWS", "গ্রাহকদের মতামত"),
            fontSize = 15.sp,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = 1.sp,
            modifier = Modifier.padding(horizontal = 16.dp),
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(14.dp))

        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            reviews.forEach { rev ->
                Card(
                    modifier = Modifier
                        .width(260.dp)
                        .height(110.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Star, contentDescription = null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(12.dp))
                            Icon(Icons.Default.Star, contentDescription = null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(12.dp))
                            Icon(Icons.Default.Star, contentDescription = null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(12.dp))
                            Icon(Icons.Default.Star, contentDescription = null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(12.dp))
                            Icon(Icons.Default.Star, contentDescription = null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(12.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(rev.first, fontWeight = FontWeight.Bold, fontSize = 11.sp, color = MaterialTheme.colorScheme.onBackground)
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = rev.second,
                            fontSize = 11.sp,
                            color = Color.Gray,
                            maxLines = 3,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun NewsletterSubscriptionBox(viewModel: StoreViewModel) {
    var emailInput by remember { mutableStateOf("") }
    var subSuccess by remember { mutableStateOf(false) }

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = viewModel.tr("JOIN THE BAYEZID CLUB", "বায়েজীদ ক্লাবে যোগ দিন"),
                color = MaterialTheme.colorScheme.secondary,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                letterSpacing = 1.5.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = viewModel.tr("Subscribe for 15% discount on next luxury arrivals.", "সাবস্ক্রাইব করে পরবর্তী পোশাকে ১৫% ছাড় পান।"),
                color = Color.White,
                fontWeight = FontWeight.Normal,
                fontSize = 12.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(20.dp))

            if (subSuccess) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(viewModel.tr("Thank you for subscribing!", "সাবস্ক্রাইব করার জন্য ধন্যবাদ!"), color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }
            } else {
                OutlinedTextField(
                    value = emailInput,
                    onValueChange = { emailInput = it },
                    placeholder = { Text("Enter your premium email", color = Color.White.copy(alpha = 0.5f)) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = MaterialTheme.colorScheme.secondary,
                        unfocusedBorderColor = Color.White.copy(alpha = 0.3f),
                        focusedContainerColor = Color.White.copy(alpha = 0.05f),
                        unfocusedContainerColor = Color.White.copy(alpha = 0.05f)
                    ),
                    trailingIcon = {
                        IconButton(onClick = {
                            if (emailInput.contains("@")) {
                                subSuccess = true
                            }
                        }) {
                            Icon(Icons.AutoMirrored.Filled.Send, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                        }
                    }
                )
            }
        }
    }
}

// 2. CATEGORIES SCREEN IMPLEMENTATION
@Composable
fun CategoriesScreen(viewModel: StoreViewModel, paddingValues: PaddingValues) {
    val categoriesList = listOf(
        Triple("Men's Fashion", "পুরুষদের ফ্যাশন", R.drawable.img_app_icon),
        Triple("Women's Fashion", "নারীদের ফ্যাশন", R.drawable.img_hero_banner),
        Triple("Kids", "বাচ্চাদের পোশাক", R.drawable.img_app_icon),
        Triple("Shoes", "জুতো এবং স্যান্ডেল", R.drawable.img_app_icon),
        Triple("Bags", "বিলাসবহুল ব্যাগ", R.drawable.img_hero_banner),
        Triple("Watches", "ডিজাইনার ঘড়ি", R.drawable.img_app_icon),
        Triple("Accessories", "ফ্যাশন এক্সেসরিজ", R.drawable.img_app_icon),
        Triple("Winter Collection", "শীতকালীন সংগ্রহ", R.drawable.img_hero_banner),
        Triple("Summer Collection", "গ্রীষ্মকালীন সংগ্রহ", R.drawable.img_hero_banner)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("categories_screen_container")
    ) {
        Text(
            text = viewModel.tr("EXPLORE COLLECTIONS", "সংগ্রহসমূহ খুঁজুন"),
            fontSize = 18.sp,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = 1.sp,
            modifier = Modifier.padding(16.dp),
            color = MaterialTheme.colorScheme.onBackground
        )

        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(categoriesList) { cat ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(130.dp)
                        .clickable {
                            viewModel.filterCategory.value = cat.first
                            viewModel.navigateTo(Screen.Search)
                        },
                    shape = RoundedCornerShape(20.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        Image(
                            painter = painterResource(id = cat.third),
                            contentDescription = cat.first,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )

                        // Rich dual gradient overlay
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(Color.Black.copy(alpha = 0.8f), Color.Transparent)
                                    )
                                )
                        )

                        Column(
                            modifier = Modifier
                                .align(Alignment.CenterStart)
                                .padding(24.dp)
                        ) {
                            Text(
                                text = cat.first.uppercase(),
                                color = MaterialTheme.colorScheme.secondary,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.5.sp
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = cat.second,
                                color = Color.White,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Serif
                            )
                        }
                    }
                }
            }
        }
    }
}

// 3. SEARCH & ADVANCED FILTER SCREEN
@Composable
fun SearchScreen(viewModel: StoreViewModel, paddingValues: PaddingValues) {
    val searchQuery by viewModel.searchQuery.collectAsState()
    val filteredProducts by viewModel.filteredProducts.collectAsState()
    val recentSearches by viewModel.recentSearches.collectAsState()

    var showFiltersDrawer by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("search_screen_container")
    ) {
        // Search Input Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { viewModel.searchQuery.value = it },
                placeholder = { Text(viewModel.tr("Search luxury styles...", "খুঁজুন নতুন স্টাইল...")) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                modifier = Modifier
                    .weight(1f)
                    .testTag("search_input_field"),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.secondary,
                    focusedLabelColor = MaterialTheme.colorScheme.secondary
                ),
                singleLine = true
            )

            Spacer(modifier = Modifier.width(10.dp))

            // Advanced Filter toggle button
            IconButton(
                onClick = { showFiltersDrawer = true },
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.primaryContainer)
            ) {
                Icon(Icons.Default.FilterList, contentDescription = "Advanced Filters", tint = MaterialTheme.colorScheme.secondary)
            }
        }

        if (searchQuery.isEmpty() && filteredProducts.size == viewModel.products.value.size) {
            // SHOW SUGGESTIONS AND RECENT SEARCHES
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                Text(
                    text = viewModel.tr("Recent Searches", "সাম্প্রতিক অনুসন্ধান"),
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(10.dp))
                recentSearches.forEach { search ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { viewModel.searchQuery.value = search }
                            .padding(vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.History, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(search, fontSize = 13.sp, color = MaterialTheme.colorScheme.onBackground)
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = viewModel.tr("Popular Suggestions", "জনপ্রিয় ক্যাটাগরি"),
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    viewModel.searchSuggestions.forEach { sug ->
                        Card(
                            shape = CircleShape,
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                            modifier = Modifier.clickable { viewModel.searchQuery.value = sug }
                        ) {
                            Text(
                                sug,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                }
            }
        } else {
            // SHOW SEARCH RESULTS
            if (filteredProducts.isEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(Icons.Default.Info, contentDescription = null, modifier = Modifier.size(64.dp), tint = Color.LightGray)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = viewModel.tr("No matching styles found", "কোনো পোশাক খুঁজে পাওয়া যায়নি"),
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = viewModel.tr("Try adjusting your advanced filter criteria.", "অনুগ্রহ করে ফিল্টার পরিবর্তন করে চেষ্টা করুন।"),
                        color = Color.Gray,
                        fontSize = 12.sp,
                        textAlign = TextAlign.Center
                    )
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    items(filteredProducts) { product ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { viewModel.navigateTo(Screen.ProductDetail(product.id)) },
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            shape = RoundedCornerShape(16.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                        ) {
                            Row(modifier = Modifier.padding(12.dp)) {
                                val imageRes = if (product.imageResName == "img_app_icon") R.drawable.img_app_icon else R.drawable.img_hero_banner
                                Image(
                                    painter = painterResource(id = imageRes),
                                    contentDescription = product.name,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(80.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                )

                                Spacer(modifier = Modifier.width(16.dp))

                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = product.category.uppercase(),
                                        color = MaterialTheme.colorScheme.secondary,
                                        fontSize = 8.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = viewModel.tr(product.name, product.nameBn),
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp,
                                        color = MaterialTheme.colorScheme.onBackground
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        val discounted = product.price * (1 - product.discountPercent / 100.0)
                                        Text(
                                            text = viewModel.formatPrice(discounted),
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 14.sp,
                                            color = MaterialTheme.colorScheme.onBackground
                                        )
                                        if (product.discountPercent > 0) {
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(
                                                text = viewModel.formatPrice(product.price),
                                                textDecoration = TextDecoration.LineThrough,
                                                fontSize = 10.sp,
                                                color = Color.Gray
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // FLOATING DRAWER FOR FILTERS
        AnimatedVisibility(
            visible = showFiltersDrawer,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            AdvancedFiltersDrawer(
                viewModel = viewModel,
                onClose = { showFiltersDrawer = false }
            )
        }
    }
}

@Composable
fun AdvancedFiltersDrawer(viewModel: StoreViewModel, onClose: () -> Unit) {
    val category by viewModel.filterCategory.collectAsState()
    val size by viewModel.filterSize.collectAsState()
    val priceRange by viewModel.filterPriceRange.collectAsState()
    val discountOnly by viewModel.filterDiscountOnly.collectAsState()
    val stockOnly by viewModel.filterInStockOnly.collectAsState()

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .clickable { onClose() },
        color = Color.Black.copy(alpha = 0.5f)
    ) {
        Box(contentAlignment = Alignment.CenterEnd) {
            Card(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(300.dp)
                    .clickable(enabled = false) { },
                shape = RoundedCornerShape(topStart = 24.dp, bottomStart = 24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(viewModel.tr("Filters", "ফিল্টার সমূহ"), fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        IconButton(onClick = onClose) {
                            Icon(Icons.Default.Close, contentDescription = "Close")
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Reset Filters
                    TextButton(onClick = { viewModel.resetFilters() }) {
                        Text(viewModel.tr("Reset All", "সব রিসেট করুন"), color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.Bold)
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // 1. Category selector
                    Text("Category", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    Spacer(modifier = Modifier.height(6.dp))
                    listOf("Men's Fashion", "Women's Fashion", "Kids", "Shoes", "Bags", "Watches").forEach { cat ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { viewModel.filterCategory.value = cat }
                        ) {
                            RadioButton(
                                selected = category == cat,
                                onClick = { viewModel.filterCategory.value = cat },
                                colors = RadioButtonDefaults.colors(selectedColor = MaterialTheme.colorScheme.secondary)
                            )
                            Text(cat, fontSize = 12.sp)
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // 2. Sizes
                    Text("Select Size", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("S", "M", "L", "XL", "Free Size").forEach { sz ->
                            val isSelected = size == sz
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.primaryContainer)
                                    .clickable { viewModel.filterSize.value = if (isSelected) null else sz }
                                    .padding(horizontal = 12.dp, vertical = 6.dp)
                            ) {
                                Text(sz, color = if (isSelected) Color.White else MaterialTheme.colorScheme.secondary, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // 3. Price slider
                    Text("Price Range (${viewModel.formatPrice(priceRange.start.toDouble())} - ${viewModel.formatPrice(priceRange.endInclusive.toDouble())})", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    RangeSlider(
                        value = priceRange,
                        onValueChange = { viewModel.filterPriceRange.value = it },
                        valueRange = 0f..350f,
                        colors = SliderDefaults.colors(
                            thumbColor = MaterialTheme.colorScheme.secondary,
                            activeTrackColor = MaterialTheme.colorScheme.secondary
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // 4. In Stock only
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                        Switch(
                            checked = stockOnly,
                            onCheckedChange = { viewModel.filterInStockOnly.value = it },
                            colors = SwitchDefaults.colors(checkedThumbColor = MaterialTheme.colorScheme.secondary)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text("In Stock Only", fontSize = 12.sp)
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // 5. Discount only
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                        Switch(
                            checked = discountOnly,
                            onCheckedChange = { viewModel.filterDiscountOnly.value = it },
                            colors = SwitchDefaults.colors(checkedThumbColor = MaterialTheme.colorScheme.secondary)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text("Discount Offers Only", fontSize = 12.sp)
                    }

                    Spacer(modifier = Modifier.height(28.dp))

                    Button(
                        onClick = onClose,
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("APPLY FILTERS", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

// 4. PRODUCT DETAIL SCREEN
@Composable
fun ProductDetailScreen(viewModel: StoreViewModel, productId: Int, paddingValues: PaddingValues) {
    val products by viewModel.products.collectAsState()
    val isWishlisted by viewModel.wishlistItems.collectAsState()

    val product = products.find { it.id == productId } ?: return

    val wish = isWishlisted.contains(product.id)

    var selectedSize by remember { mutableStateOf(product.availableSizes.split(",").firstOrNull() ?: "M") }
    var selectedColor by remember { mutableStateOf(product.availableColors.split(",").firstOrNull() ?: "#111827") }
    var isZoomed by remember { mutableStateOf(false) }

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(scrollState)
            .testTag("product_detail_screen_container")
    ) {
        // Main Image Gallery with Zoom trigger
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(320.dp)
        ) {
            val imageRes = if (product.imageResName == "img_app_icon") R.drawable.img_app_icon else R.drawable.img_hero_banner
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = product.name,
                contentScale = if (isZoomed) ContentScale.FillBounds else ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .clickable { isZoomed = !isZoomed }
            )

            // Zoom helper tips overlay
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.Black.copy(alpha = 0.6f))
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(
                    text = if (isZoomed) "Tap to unzoom" else "Tap image to zoom",
                    color = Color.White,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Column(modifier = Modifier.padding(20.dp)) {
            // Category & Rating
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = product.category.uppercase(),
                    color = MaterialTheme.colorScheme.secondary,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Star, contentDescription = null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${product.rating} (${product.reviewsCount} reviews)",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Name
            Text(
                text = viewModel.tr(product.name, product.nameBn),
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                fontFamily = FontFamily.Serif,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Pricing structure
            Row(verticalAlignment = Alignment.CenterVertically) {
                val discounted = product.price * (1 - product.discountPercent / 100.0)
                Text(
                    text = viewModel.formatPrice(discounted),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.secondary
                )

                if (product.discountPercent > 0) {
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = viewModel.formatPrice(product.price),
                        textDecoration = TextDecoration.LineThrough,
                        fontSize = 14.sp,
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.width(12.dp))
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(MaterialTheme.colorScheme.primaryContainer)
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "SAVE ${product.discountPercent}%",
                            color = MaterialTheme.colorScheme.secondary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Description
            Text(
                text = viewModel.tr("Product Details", "পণ্য বিবরণী"),
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = viewModel.tr(product.description, product.descriptionBn),
                color = Color.Gray,
                fontSize = 12.sp,
                lineHeight = 18.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Stock availability indicator
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(if (product.stockCount > 0) Color.Green else Color.Red)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (product.stockCount > 0) "In Stock - ${product.stockCount} units available" else "Out of Stock",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (product.stockCount > 0) Color.DarkGray else Color.Red
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Color Selector
            Text(viewModel.tr("Available Colors", "রঙ নির্বাচন করুন"), fontWeight = FontWeight.Bold, fontSize = 12.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                product.availableColors.split(",").forEach { col ->
                    val colorObj = Color(android.graphics.Color.parseColor(col))
                    val isSelected = selectedColor == col
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(colorObj)
                            .border(
                                width = if (isSelected) 2.5.dp else 1.dp,
                                color = if (isSelected) MaterialTheme.colorScheme.secondary else Color.LightGray,
                                shape = CircleShape
                            )
                            .clickable { selectedColor = col },
                        contentAlignment = Alignment.Center
                    ) {
                        if (isSelected) {
                            Icon(Icons.Default.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Size Selector
            Text(viewModel.tr("Select Size", "সাইজ নির্বাচন করুন"), fontWeight = FontWeight.Bold, fontSize = 12.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                product.availableSizes.split(",").forEach { sz ->
                    val isSelected = selectedSize == sz
                    Box(
                        modifier = Modifier
                            .size(width = 54.dp, height = 38.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.primaryContainer)
                            .clickable { selectedSize = sz },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = sz,
                            color = if (isSelected) Color.White else MaterialTheme.colorScheme.secondary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Shopping actions (Add to Wishlist, Add to Cart)
            Row(modifier = Modifier.fillMaxWidth()) {
                // Add to Wishlist toggle
                IconButton(
                    onClick = { viewModel.toggleWishlist(product.id) },
                    modifier = Modifier
                        .size(54.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Icon(
                        imageVector = if (wish) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Wishlist",
                        tint = if (wish) Color.Red else MaterialTheme.colorScheme.secondary
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                // Add to Cart
                Button(
                    onClick = {
                        viewModel.addToCart(product.id, selectedSize, selectedColor)
                        viewModel.navigateTo(Screen.Cart)
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(54.dp)
                        .testTag("add_to_cart_button"),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(viewModel.tr("ADD TO LUXURY CART", "ব্যাগে যুক্ত করুন"), fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimary)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Buy Now Direct Button
            Button(
                onClick = {
                    viewModel.addToCart(product.id, selectedSize, selectedColor)
                    viewModel.navigateTo(Screen.Checkout)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(viewModel.tr("BUY NOW (SECURE ORDER)", "সরাসরি কিনুন"), fontWeight = FontWeight.Bold, color = Color.White)
            }

            Spacer(modifier = Modifier.height(32.dp))

            // SIMILAR PRODUCTS SECTION
            val similar = products.filter { it.category == product.category && it.id != product.id }
            if (similar.isNotEmpty()) {
                Text(viewModel.tr("SIMILAR PRODUCTS", "অনুরূপ পোশাকসমূহ"), fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    similar.forEach { item ->
                        ProductGridItem(product = item, viewModel = viewModel, width = 140.dp)
                    }
                }
            }
        }
    }
}

// 5. SHOPPING CART SCREEN
@Composable
fun CartScreen(viewModel: StoreViewModel, paddingValues: PaddingValues) {
    val cartItems by viewModel.cartItems.collectAsState()
    val products by viewModel.products.collectAsState()
    val activeCoupon by viewModel.activeCoupon.collectAsState()

    var promoInput by remember { mutableStateOf("") }
    var promoError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("cart_screen_container")
    ) {
        Text(
            text = viewModel.tr("YOUR SHOPPING CART", "আপনার শপিং ব্যাগ"),
            fontSize = 18.sp,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = 1.sp,
            modifier = Modifier.padding(16.dp),
            color = MaterialTheme.colorScheme.onBackground
        )

        if (cartItems.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(Icons.Default.LocalMall, contentDescription = null, modifier = Modifier.size(64.dp), tint = Color.LightGray)
                Spacer(modifier = Modifier.height(16.dp))
                Text(viewModel.tr("Your luxury cart is empty", "শপিং ব্যাগ খালি রয়েছে"), fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = { viewModel.navigateTo(Screen.Home) },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                ) {
                    Text("START SHOPPING", color = Color.White)
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(cartItems) { cartItem ->
                    val p = products.find { it.id == cartItem.productId }
                    if (p != null) {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            shape = RoundedCornerShape(16.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                        ) {
                            Row(modifier = Modifier.padding(12.dp)) {
                                val imageRes = if (p.imageResName == "img_app_icon") R.drawable.img_app_icon else R.drawable.img_hero_banner
                                Image(
                                    painter = painterResource(id = imageRes),
                                    contentDescription = p.name,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(70.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                )

                                Spacer(modifier = Modifier.width(16.dp))

                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = viewModel.tr(p.name, p.nameBn),
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp,
                                        color = MaterialTheme.colorScheme.onBackground
                                    )

                                    Spacer(modifier = Modifier.height(4.dp))

                                    Text(
                                        text = "Size: ${cartItem.selectedSize}  |  Color: ${cartItem.selectedColor}",
                                        fontSize = 10.sp,
                                        color = Color.Gray
                                    )

                                    Spacer(modifier = Modifier.height(6.dp))

                                    val discounted = p.price * (1 - p.discountPercent / 100.0)
                                    Text(
                                        text = viewModel.formatPrice(discounted * cartItem.quantity),
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                }

                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    IconButton(
                                        onClick = { viewModel.removeCartItem(cartItem.id) },
                                        modifier = Modifier.size(24.dp)
                                    ) {
                                        Icon(Icons.Default.Delete, contentDescription = "Delete Item", tint = Color.Red, modifier = Modifier.size(16.dp))
                                    }

                                    Spacer(modifier = Modifier.height(10.dp))

                                    // Quantity Selector Row
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier
                                            .clip(CircleShape)
                                            .background(MaterialTheme.colorScheme.primaryContainer)
                                            .padding(horizontal = 4.dp)
                                    ) {
                                        IconButton(
                                            onClick = { viewModel.updateCartQuantity(cartItem.id, cartItem.quantity - 1) },
                                            modifier = Modifier.size(24.dp)
                                        ) {
                                            Icon(Icons.Default.Remove, contentDescription = "Decrease", modifier = Modifier.size(12.dp), tint = MaterialTheme.colorScheme.secondary)
                                        }

                                        Text(
                                            text = cartItem.quantity.toString(),
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 4.dp),
                                            color = MaterialTheme.colorScheme.onBackground
                                        )

                                        IconButton(
                                            onClick = { viewModel.updateCartQuantity(cartItem.id, cartItem.quantity + 1) },
                                            modifier = Modifier.size(24.dp)
                                        ) {
                                            Icon(Icons.Default.Add, contentDescription = "Increase", modifier = Modifier.size(12.dp), tint = MaterialTheme.colorScheme.secondary)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Calculation Summary Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    // Promo code input row
                    if (activeCoupon != null) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .background(MaterialTheme.colorScheme.primaryContainer)
                                .padding(horizontal = 12.dp, vertical = 6.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                "Coupon Active: ${activeCoupon!!.code} (${activeCoupon!!.discountPercent}% OFF)",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            IconButton(onClick = { viewModel.removePromoCode() }, modifier = Modifier.size(20.dp)) {
                                Icon(Icons.Default.Close, contentDescription = "Remove coupon", modifier = Modifier.size(14.dp), tint = Color.Red)
                            }
                        }
                    } else {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            OutlinedTextField(
                                value = promoInput,
                                onValueChange = {
                                    promoInput = it
                                    promoError = false
                                },
                                placeholder = { Text("Coupon Code (BAYEZID10)", fontSize = 11.sp) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp),
                                shape = RoundedCornerShape(8.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Button(
                                onClick = {
                                    if (promoInput.trim().isNotEmpty()) {
                                        viewModel.applyPromoCode(promoInput)
                                        promoInput = ""
                                    } else {
                                        promoError = true
                                    }
                                },
                                shape = RoundedCornerShape(8.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                            ) {
                                Text("APPLY", fontSize = 11.sp)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    val subtotal = cartItems.sumOf { cart ->
                        val p = products.find { it.id == cart.productId } ?: return@sumOf 0.0
                        val discounted = p.price * (1 - p.discountPercent / 100.0)
                        discounted * cart.quantity
                    }
                    val discountAmt = if (activeCoupon != null) subtotal * (activeCoupon!!.discountPercent / 100.0) else 0.0
                    val shipping = 15.0
                    val grandTotal = subtotal - discountAmt + shipping

                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                        Text("Subtotal", color = Color.Gray, fontSize = 12.sp)
                        Text(viewModel.formatPrice(subtotal), fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                    if (discountAmt > 0) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                            Text("Discount", color = Color.Gray, fontSize = 12.sp)
                            Text("-${viewModel.formatPrice(discountAmt)}", fontWeight = FontWeight.Bold, color = Color.Red, fontSize = 12.sp)
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                        Text("Estimated Shipping", color = Color.Gray, fontSize = 12.sp)
                        Text(viewModel.formatPrice(shipping), fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    HorizontalDivider(color = Color.LightGray.copy(alpha = 0.5f))
                    Spacer(modifier = Modifier.height(8.dp))

                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                        Text(viewModel.tr("Total Price", "সর্বমোট মূল্য"), fontWeight = FontWeight.ExtraBold, fontSize = 15.sp)
                        Text(viewModel.formatPrice(grandTotal), fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.secondary, fontSize = 16.sp)
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = { viewModel.navigateTo(Screen.Checkout) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("checkout_button"),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(viewModel.tr("PROCEED TO CHECKOUT", "চেকআউট করুন"), fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }
            }
        }
    }
}

// 6. CHECKOUT SCREEN IMPLEMENTATION
@Composable
fun CheckoutScreen(viewModel: StoreViewModel, paddingValues: PaddingValues) {
    val cartItems by viewModel.cartItems.collectAsState()
    val products by viewModel.products.collectAsState()
    val activeCoupon by viewModel.activeCoupon.collectAsState()

    val street by viewModel.shippingStreet.collectAsState()
    val city by viewModel.shippingCity.collectAsState()
    val postal by viewModel.shippingPostal.collectAsState()
    val selectedPayment by viewModel.selectedPaymentMethod.collectAsState()

    val scrollState = rememberScrollState()

    val subtotal = cartItems.sumOf { cart ->
        val p = products.find { it.id == cart.productId } ?: return@sumOf 0.0
        val discounted = p.price * (1 - p.discountPercent / 100.0)
        discounted * cart.quantity
    }
    val discountAmt = if (activeCoupon != null) subtotal * (activeCoupon!!.discountPercent / 100.0) else 0.0
    val shipping = 15.0
    val grandTotal = subtotal - discountAmt + shipping

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(scrollState)
            .testTag("checkout_screen_container")
    ) {
        Text(
            text = viewModel.tr("SECURE CHECKOUT", "নিরাপদ পেমেন্ট ও চেকআউট"),
            fontSize = 18.sp,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = 1.sp,
            modifier = Modifier.padding(16.dp),
            color = MaterialTheme.colorScheme.onBackground
        )

        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            // Shipping Address Form
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("1. Shipping Address", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = street,
                        onValueChange = { viewModel.shippingStreet.value = it },
                        label = { Text("Street Address") },
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = MaterialTheme.colorScheme.secondary)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = city,
                            onValueChange = { viewModel.shippingCity.value = it },
                            label = { Text("City") },
                            modifier = Modifier.weight(1f),
                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = MaterialTheme.colorScheme.secondary)
                        )

                        OutlinedTextField(
                            value = postal,
                            onValueChange = { viewModel.shippingPostal.value = it },
                            label = { Text("Postal Code") },
                            modifier = Modifier.weight(1f),
                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = MaterialTheme.colorScheme.secondary)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Payment Methods Panel
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("2. Payment Gateway Method", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Spacer(modifier = Modifier.height(12.dp))

                    val gateways = listOf(
                        Pair("SSLCommerz", "Bkash / Nagad / Local Cards"),
                        Pair("Stripe", "Visa / MasterCard Credit"),
                        Pair("PayPal", "Express International Checkout"),
                        Pair("COD", "Cash On Delivery (BDT Cash)")
                    )

                    gateways.forEach { gateway ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { viewModel.selectedPaymentMethod.value = gateway.first }
                                .padding(vertical = 4.dp)
                        ) {
                            RadioButton(
                                selected = selectedPayment == gateway.first,
                                onClick = { viewModel.selectedPaymentMethod.value = gateway.first },
                                colors = RadioButtonDefaults.colors(selectedColor = MaterialTheme.colorScheme.secondary)
                            )
                            Column(modifier = Modifier.padding(start = 8.dp)) {
                                Text(gateway.first, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                Text(gateway.second, fontSize = 10.sp, color = Color.Gray)
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Order Summaries
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("3. Order Summary Details", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Spacer(modifier = Modifier.height(12.dp))

                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                        Text("Items Subtotal", fontSize = 11.sp, color = Color.Gray)
                        Text(viewModel.formatPrice(subtotal), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }

                    if (discountAmt > 0) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                            Text("Coupon Discount", fontSize = 11.sp, color = Color.Gray)
                            Text("-${viewModel.formatPrice(discountAmt)}", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.Red)
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))
                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                        Text("Shipping & Duties", fontSize = 11.sp, color = Color.Gray)
                        Text(viewModel.formatPrice(shipping), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    HorizontalDivider(color = Color.LightGray.copy(alpha = 0.5f))
                    Spacer(modifier = Modifier.height(8.dp))

                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                        Text("Amount Payable", fontWeight = FontWeight.ExtraBold, fontSize = 14.sp)
                        Text(viewModel.formatPrice(grandTotal), fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.secondary, fontSize = 15.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Place Order Button with custom triggers
            Button(
                onClick = { viewModel.placeOrder() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("place_order_button"),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Payment, contentDescription = null, tint = Color.White)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(viewModel.tr("PLACE SECURE ORDER", "অর্ডার সম্পূর্ণ করুন"), fontWeight = FontWeight.Bold, color = Color.White)
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

// 7. USER DASHBOARD (PROFILE, SETTINGS, AND HISTORIC ORDER TRACKING)
@Composable
fun DashboardScreen(viewModel: StoreViewModel, paddingValues: PaddingValues) {
    val userProfile by viewModel.userProfile.collectAsState()
    val orders by viewModel.orders.collectAsState()

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(scrollState)
            .testTag("dashboard_screen_container")
    ) {
        // Profile Info Card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.primary)
                .padding(vertical = 32.dp, horizontal = 16.dp)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                Image(
                    painter = painterResource(id = R.drawable.img_app_icon),
                    contentDescription = "User Avatar",
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .border(2.dp, MaterialTheme.colorScheme.secondary, CircleShape)
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = userProfile?.name ?: "Guest User",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif
                )

                Text(
                    text = userProfile?.email ?: "guest@example.com",
                    color = Color.White.copy(alpha = 0.6f),
                    fontSize = 11.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(MaterialTheme.colorScheme.secondary)
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "VIP FASHION CLUB MEMBER",
                        color = Color.White,
                        fontSize = 8.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.sp
                    )
                }
            }
        }

        Column(modifier = Modifier.padding(16.dp)) {
            // Dynamic Currency & Language Toggler
            Text("Settings & Customizations", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = MaterialTheme.colorScheme.onBackground)
            Spacer(modifier = Modifier.height(10.dp))

            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    // Language Switcher (EN / BN)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { viewModel.toggleLanguage() }
                            .padding(vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Language, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                            Spacer(modifier = Modifier.width(12.dp))
                            Text("Language (ভাষা)", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                        Text(
                            text = if (userProfile?.preferredLanguage == "bn") "বাংলা" else "English (US)",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }

                    HorizontalDivider(color = Color.LightGray.copy(alpha = 0.3f))

                    // Currency Switcher (USD / BDT)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { viewModel.toggleCurrency() }
                            .padding(vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.CurrencyExchange, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                            Spacer(modifier = Modifier.width(12.dp))
                            Text("Preferred Currency", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                        Text(
                            text = userProfile?.preferredCurrency ?: "USD ($)",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }

                    HorizontalDivider(color = Color.LightGray.copy(alpha = 0.3f))

                    // Easy bypass Admin dashboard trigger
                    if (userProfile?.role == "Admin") {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { viewModel.navigateTo(Screen.Admin) }
                                .padding(vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.AdminPanelSettings, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                                Spacer(modifier = Modifier.width(12.dp))
                                Text("Open Admin Management", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                            Icon(Icons.Default.Navigation, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color.Gray)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Order History / Real-time tracking
            Text(viewModel.tr("MY ORDERS & LIVE TRACKING", "আমার অর্ডার এবং লাইভ ট্র্যাকিং"), fontWeight = FontWeight.Bold, fontSize = 13.sp, color = MaterialTheme.colorScheme.onBackground)
            Spacer(modifier = Modifier.height(10.dp))

            if (orders.isEmpty()) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(Icons.Default.LocalShipping, contentDescription = null, modifier = Modifier.size(48.dp), tint = Color.LightGray)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(viewModel.tr("You have no active orders.", "কোনো সক্রিয় অর্ডার নেই।"), fontSize = 12.sp, color = Color.Gray)
                    }
                }
            } else {
                orders.forEach { order ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text("Order Tracking ID: ${order.trackingNumber}", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                    Text(order.dateString, fontSize = 10.sp, color = Color.Gray)
                                }

                                // Interactive animated status pill
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(
                                            when (order.status) {
                                                "Pending" -> Color(0xFFF59E0B).copy(alpha = 0.15f)
                                                "Processing" -> Color(0xFF2563EB).copy(alpha = 0.15f)
                                                "Shipped" -> Color(0xFF8B5CF6).copy(alpha = 0.15f)
                                                "Delivered" -> Color(0xFF10B981).copy(alpha = 0.15f)
                                                else -> Color.Gray.copy(alpha = 0.15f)
                                            }
                                        )
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                ) {
                                    Text(
                                        text = order.status.uppercase(),
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = when (order.status) {
                                            "Pending" -> Color(0xFFD97706)
                                            "Processing" -> Color(0xFF2563EB)
                                            "Shipped" -> Color(0xFF8B5CF6)
                                            "Delivered" -> Color(0xFF10B981)
                                            else -> Color.Gray
                                        }
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            Text("Method: ${order.paymentMethod}  |  Address: ${order.shippingAddress}", fontSize = 10.sp, color = Color.Gray)

                            Spacer(modifier = Modifier.height(8.dp))

                            // Interactive Live Tracking Progress bar
                            val progress = when (order.status) {
                                "Pending" -> 0.2f
                                "Processing" -> 0.5f
                                "Shipped" -> 0.8f
                                "Delivered" -> 1.0f
                                else -> 0.0f
                            }
                            Column {
                                LinearProgressIndicator(
                                    progress = { progress },
                                    color = MaterialTheme.colorScheme.secondary,
                                    trackColor = Color.LightGray.copy(alpha = 0.3f),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(6.dp)
                                        .clip(CircleShape)
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text("Pending", fontSize = 8.sp, fontWeight = if (order.status == "Pending") FontWeight.Bold else FontWeight.Normal)
                                    Text("Processing", fontSize = 8.sp, fontWeight = if (order.status == "Processing") FontWeight.Bold else FontWeight.Normal)
                                    Text("Shipped", fontSize = 8.sp, fontWeight = if (order.status == "Shipped") FontWeight.Bold else FontWeight.Normal)
                                    Text("Delivered", fontSize = 8.sp, fontWeight = if (order.status == "Delivered") FontWeight.Bold else FontWeight.Normal)
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Total Charged: ${viewModel.formatPrice(order.totalAmount)}",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onBackground
                                )

                                TextButton(onClick = { viewModel.navigateTo(Screen.Chat) }) {
                                    Text("Support Chat", fontSize = 11.sp, color = MaterialTheme.colorScheme.secondary)
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { viewModel.logout() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("LOG OUT SECURELY", color = Color.White, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

// 8. ADMIN PANEL (PRODUCT & INVENTORY CREATION, ORDER STATUS TOGGLER, REPORTS)
@Composable
fun AdminPanelScreen(viewModel: StoreViewModel, paddingValues: PaddingValues) {
    val products by viewModel.products.collectAsState()
    val orders by viewModel.orders.collectAsState()

    val nameInput by viewModel.adminNewProductName.collectAsState()
    val priceInput by viewModel.adminNewProductPrice.collectAsState()
    val descInput by viewModel.adminNewProductDesc.collectAsState()
    val categoryInput by viewModel.adminNewProductCategory.collectAsState()

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(scrollState)
            .testTag("admin_panel_screen_container")
    ) {
        Text(
            text = "ADMIN CONTROL DASHBOARD",
            fontSize = 18.sp,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = 1.sp,
            modifier = Modifier.padding(16.dp),
            color = MaterialTheme.colorScheme.onBackground
        )

        // Metrics Quick Cards Row
        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                // Total Sales mock card
                Card(
                    modifier = Modifier.weight(1f),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text("Sales Revenue", fontSize = 10.sp, color = Color.Gray)
                        Text("$1,850.00", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
                    }
                }

                // Inventory Count card
                Card(
                    modifier = Modifier.weight(1f),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text("Total Apparel", fontSize = 10.sp, color = Color.Gray)
                        Text("${products.size} Products", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // 1. Create Product Form
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Add Premium New Product", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = nameInput,
                        onValueChange = { viewModel.adminNewProductName.value = it },
                        label = { Text("Apparel Item Name") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = priceInput,
                            onValueChange = { viewModel.adminNewProductPrice.value = it },
                            label = { Text("Price (USD)") },
                            modifier = Modifier.weight(1f),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                        )

                        OutlinedTextField(
                            value = categoryInput,
                            onValueChange = { viewModel.adminNewProductCategory.value = it },
                            label = { Text("Category Selection") },
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        value = descInput,
                        onValueChange = { viewModel.adminNewProductDesc.value = it },
                        label = { Text("Apparel Description details") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = { viewModel.adminCreateProduct() },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                    ) {
                        Text("SAVE PRODUCT TO CACHE", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // 2. Manage Orders Toggler
            Text("User Active Orders List", fontWeight = FontWeight.Bold, fontSize = 13.sp)
            Spacer(modifier = Modifier.height(10.dp))

            if (orders.isEmpty()) {
                Text("No user orders placed yet.", fontSize = 11.sp, color = Color.Gray)
            } else {
                orders.forEach { order ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("ID: ${order.trackingNumber}  |  Amt: ${viewModel.formatPrice(order.totalAmount)}", fontWeight = FontWeight.Bold, fontSize = 11.sp)

                                // Spinner-like toggles
                                Row {
                                    listOf("Pending", "Processing", "Shipped", "Delivered").forEach { st ->
                                        val isCurrent = order.status == st
                                        Box(
                                            modifier = Modifier
                                                .padding(horizontal = 2.dp)
                                                .clip(RoundedCornerShape(4.dp))
                                                .background(if (isCurrent) MaterialTheme.colorScheme.primary else Color.LightGray.copy(alpha = 0.3f))
                                                .clickable { viewModel.updateOrderStatusAdmin(order.id, st) }
                                                .padding(horizontal = 4.dp, vertical = 2.dp)
                                        ) {
                                            Text(st, fontSize = 8.sp, color = if (isCurrent) Color.White else Color.Gray, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

// 9. LIVE SUPPORT CHAT WITH AUTOMATED ASSISTANT RESPONSES
@Composable
fun ChatScreen(viewModel: StoreViewModel, paddingValues: PaddingValues) {
    val messages by viewModel.chatMessages.collectAsState()
    val userInput by viewModel.userChatInput.collectAsState()

    val focusManager = LocalFocusManager.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("chat_screen_container")
    ) {
        // Chat Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.primaryContainer)
                .padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.SupportAgent, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(
                        text = "Bayezid Assistant CARE",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Text("Automated Luxury Advisor - Online", fontSize = 10.sp, color = Color.Gray)
                }
            }
        }

        // Messages scrolling log
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(messages) { msg ->
                val isUser = msg.senderRole == "User"
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
                ) {
                    Card(
                        shape = RoundedCornerShape(
                            topStart = 16.dp,
                            topEnd = 16.dp,
                            bottomStart = if (isUser) 16.dp else 2.dp,
                            bottomEnd = if (isUser) 2.dp else 16.dp
                        ),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isUser) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.primaryContainer
                        ),
                        modifier = Modifier.widthIn(max = 280.dp)
                    ) {
                        Text(
                            text = msg.messageText,
                            fontSize = 12.sp,
                            modifier = Modifier.padding(12.dp),
                            color = if (isUser) Color.White else MaterialTheme.colorScheme.secondary
                        )
                    }
                }
            }
        }

        // Input bottom strip
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surface)
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = userInput,
                onValueChange = { viewModel.userChatInput.value = it },
                placeholder = { Text("Ask about orders, sizing, fabrics...", fontSize = 12.sp) },
                modifier = Modifier
                    .weight(1f)
                    .testTag("chat_input_field"),
                shape = CircleShape,
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.secondary
                ),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                keyboardActions = KeyboardActions(onSend = {
                    viewModel.sendChatMessage()
                    focusManager.clearFocus()
                })
            )

            Spacer(modifier = Modifier.width(8.dp))

            IconButton(
                onClick = {
                    viewModel.sendChatMessage()
                    focusManager.clearFocus()
                },
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary)
            ) {
                Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Send Message", tint = MaterialTheme.colorScheme.secondary)
            }
        }
    }
}

// 10. ACTIVE INTERACTIVE QR & BARCODE SCANNER MOCK OVERLAY
@Composable
fun QrScannerMockOverlay(onClose: () -> Unit, onScanSuccess: (String) -> Unit) {
    var lineOffset by remember { mutableStateOf(0f) }

    LaunchedEffect(key1 = true) {
        while (true) {
            lineOffset += 4f
            if (lineOffset > 250f) {
                lineOffset = 0f
            }
            delay(16)
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.Black.copy(alpha = 0.85f)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("SCAN PROMO QR CODE", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                IconButton(onClick = onClose) {
                    Icon(Icons.Default.Close, contentDescription = "Close", tint = Color.White)
                }
            }

            Spacer(modifier = Modifier.height(48.dp))

            // Scanner box framing with canvas green lasers
            Box(
                modifier = Modifier
                    .size(260.dp)
                    .border(2.dp, Color.White, RoundedCornerShape(16.dp))
                    .padding(2.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val lineY = lineOffset
                    drawLine(
                        color = Color.Green,
                        start = Offset(0f, lineY),
                        end = Offset(size.width, lineY),
                        strokeWidth = 3f
                    )
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.QrCodeScanner, contentDescription = null, modifier = Modifier.size(64.dp), tint = Color.White.copy(alpha = 0.3f))
                    Spacer(modifier = Modifier.height(10.dp))
                    Text("Place barcode inside guidelines", color = Color.White.copy(alpha = 0.5f), fontSize = 10.sp)
                }
            }

            Spacer(modifier = Modifier.height(48.dp))

            Text("TAP A PRE-SET CODE BELOW TO SIMULATE", color = Color.White.copy(alpha = 0.5f), fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                listOf("BAYEZID10", "FASHION20").forEach { code ->
                    Button(
                        onClick = { onScanSuccess(code) },
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("Simulate code $code", fontSize = 11.sp)
                    }
                }
            }
        }
    }
}
