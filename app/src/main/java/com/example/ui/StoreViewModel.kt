package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AppDatabase
import com.example.data.AppRepository
import com.example.data.CartItemEntity
import com.example.data.CouponEntity
import com.example.data.OrderEntity
import com.example.data.ProductEntity
import com.example.data.UserEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class CombinedFilters(
    val col: String?,
    val price: ClosedFloatingPointRange<Float>,
    val rat: Float,
    val disc: Boolean,
    val stock: Boolean
)

sealed interface Screen {
    object Splash : Screen
    object Auth : Screen
    object Home : Screen
    data class ProductDetail(val productId: Int) : Screen
    object Categories : Screen
    object Search : Screen
    object Cart : Screen
    object Checkout : Screen
    object Dashboard : Screen
    object Admin : Screen
    object Chat : Screen
}

class StoreViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application)
    val repository = AppRepository(db)

    // Current Navigation Screen State
    private val _currentScreen = MutableStateFlow<Screen>(Screen.Splash)
    val currentScreen: StateFlow<Screen> = _currentScreen.asStateFlow()

    // Navigation Stack for back press
    private val backStack = mutableListOf<Screen>()

    fun navigateTo(screen: Screen) {
        backStack.add(_currentScreen.value)
        _currentScreen.value = screen
    }

    fun navigateBack() {
        if (backStack.isNotEmpty()) {
            _currentScreen.value = backStack.removeAt(backStack.size - 1)
        } else {
            _currentScreen.value = Screen.Home
        }
    }

    // Initialize Database on App Launch
    init {
        viewModelScope.launch {
            repository.initializeDbIfEmpty()
        }
    }

    // User Profile flow
    val userProfile: StateFlow<UserEntity?> = repository.userProfile.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = null
    )

    // Current products list
    val products: StateFlow<List<ProductEntity>> = repository.allProducts.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // Cart and Wishlist items
    val cartItems: StateFlow<List<CartItemEntity>> = repository.cartItems.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val wishlistItems: StateFlow<List<Int>> = repository.wishlistItems
        .combine(MutableStateFlow(emptyList<Int>())) { wishlistEntities, _ ->
            wishlistEntities.map { it.productId }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Orders Flow
    val orders: StateFlow<List<OrderEntity>> = repository.orders.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // Coupons
    val coupons: StateFlow<List<CouponEntity>> = repository.coupons.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val activeCoupon = MutableStateFlow<CouponEntity?>(null)

    // Live Chat Support Flow
    val chatMessages = repository.chatMessages.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // --- Authentication States ---
    val loginEmail = MutableStateFlow("")
    val loginPassword = MutableStateFlow("")
    val registerName = MutableStateFlow("")
    val registerEmail = MutableStateFlow("")
    val registerPassword = MutableStateFlow("")
    val isOtpSent = MutableStateFlow(false)
    val otpCode = MutableStateFlow("")
    val authTab = MutableStateFlow(0) // 0 for Login, 1 for Register, 2 for Forgot Password

    fun login() {
        viewModelScope.launch {
            val user = repository.userProfile.firstOrNull()
            if (user != null) {
                repository.saveUserProfile(user.copy(isLoggedIn = true, name = if (registerName.value.isNotEmpty()) registerName.value else user.name, email = if (loginEmail.value.isNotEmpty()) loginEmail.value else user.email))
            } else {
                repository.saveUserProfile(UserEntity(name = "Bayezid Hosen", email = loginEmail.value, isLoggedIn = true))
            }
            navigateTo(Screen.Home)
        }
    }

    fun logout() {
        viewModelScope.launch {
            val user = repository.userProfile.firstOrNull()
            if (user != null) {
                repository.saveUserProfile(user.copy(isLoggedIn = false))
            }
            navigateTo(Screen.Auth)
        }
    }

    fun toggleRole() {
        viewModelScope.launch {
            val user = repository.userProfile.firstOrNull()
            if (user != null) {
                val nextRole = if (user.role == "Admin") "User" else "Admin"
                repository.saveUserProfile(user.copy(role = nextRole))
            }
        }
    }

    fun sendOtp() {
        isOtpSent.value = true
    }

    fun verifyOtp() {
        isOtpSent.value = false
        login()
    }

    // --- Search & Filtering States ---
    val searchQuery = MutableStateFlow("")
    val searchSuggestions = listOf("Sherwani", "Saree", "Panjabi", "Lehenga", "Shoes", "Bags", "Watches", "Cashmere", "Linen")
    val recentSearches = MutableStateFlow(listOf("Silk Saree", "Leather Shoes", "Designer Watch"))

    val filterCategory = MutableStateFlow<String?>(null)
    val filterBrand = MutableStateFlow<String?>(null)
    val filterSize = MutableStateFlow<String?>(null)
    val filterColor = MutableStateFlow<String?>(null)
    val filterPriceRange = MutableStateFlow(0f..350f)
    val filterMinRating = MutableStateFlow(0f)
    val filterDiscountOnly = MutableStateFlow(false)
    val filterInStockOnly = MutableStateFlow(false)

    fun resetFilters() {
        filterCategory.value = null
        filterBrand.value = null
        filterSize.value = null
        filterColor.value = null
        filterPriceRange.value = 0f..350f
        filterMinRating.value = 0f
        filterDiscountOnly.value = false
        filterInStockOnly.value = false
    }

    // Filtered Products
    val filteredProducts = combine(
        combine(products, searchQuery, filterCategory, filterSize) { prodList, query, cat, sz ->
            prodList.filter { p ->
                val matchQuery = query.isEmpty() || p.name.contains(query, ignoreCase = true) || p.nameBn.contains(query, ignoreCase = true) || p.category.contains(query, ignoreCase = true)
                val matchCat = cat == null || p.category == cat
                val matchSize = sz == null || p.availableSizes.split(",").contains(sz)
                matchQuery && matchCat && matchSize
            }
        },
        combine(filterColor, filterPriceRange, filterMinRating, filterDiscountOnly, filterInStockOnly) { col, price, rat, disc, stock ->
            CombinedFilters(col, price, rat, disc, stock)
        }
    ) { list, filters ->
        list.filter { p ->
            val matchColor = filters.col == null || p.availableColors.split(",").contains(filters.col)
            val discountedPrice = p.price * (1 - p.discountPercent / 100.0)
            val matchPrice = discountedPrice >= filters.price.start && discountedPrice <= filters.price.endInclusive
            val matchRating = p.rating >= filters.rat
            val matchDisc = !filters.disc || p.discountPercent > 0
            val matchStock = !filters.stock || p.stockCount > 0
            matchColor && matchPrice && matchRating && matchDisc && matchStock
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )



    // --- Cart Actions ---
    fun addToCart(productId: Int, size: String, color: String) {
        viewModelScope.launch {
            repository.addToCart(productId, size, color)
        }
    }

    fun updateCartQuantity(cartId: Int, qty: Int) {
        viewModelScope.launch {
            repository.updateCartQuantity(cartId, qty)
        }
    }

    fun removeCartItem(cartId: Int) {
        viewModelScope.launch {
            repository.removeCartItem(cartId)
        }
    }

    fun applyPromoCode(code: String) {
        viewModelScope.launch {
            val coupon = repository.applyCoupon(code)
            if (coupon != null) {
                activeCoupon.value = coupon
            }
        }
    }

    fun removePromoCode() {
        viewModelScope.launch {
            repository.removeAppliedCoupons()
            activeCoupon.value = null
        }
    }

    // --- Order Placement ---
    val shippingStreet = MutableStateFlow("12 Dhanmondi Luxury Avenue")
    val shippingCity = MutableStateFlow("Dhaka")
    val shippingPostal = MutableStateFlow("1209")
    val selectedPaymentMethod = MutableStateFlow("Stripe") // "Stripe", "PayPal", "SSLCommerz", "COD"

    fun placeOrder() {
        viewModelScope.launch {
            val cartList = cartItems.value
            if (cartList.isEmpty()) return@launch

            // Calculate totals
            val subtotal = cartList.sumOf { cart ->
                val p = products.value.find { it.id == cart.productId } ?: return@sumOf 0.0
                val discounted = p.price * (1 - p.discountPercent / 100.0)
                discounted * cart.quantity
            }
            val discountAmt = if (activeCoupon.value != null) subtotal * (activeCoupon.value!!.discountPercent / 100.0) else 0.0
            val total = subtotal - discountAmt + 15.0 // $15 flat shipping

            val fullAddress = "${shippingStreet.value}, ${shippingCity.value} - ${shippingPostal.value}, Bangladesh"
            repository.createOrder(cartList, total, fullAddress, selectedPaymentMethod.value)

            // Clear Cart and active coupon after order placement
            repository.clearCart()
            removePromoCode()

            // Navigate to Dashboard order tracking
            navigateTo(Screen.Dashboard)
        }
    }

    fun updateOrderStatusAdmin(orderId: Int, nextStatus: String) {
        viewModelScope.launch {
            repository.updateOrderStatus(orderId, nextStatus)
        }
    }

    // --- Wishlist toggling ---
    fun toggleWishlist(productId: Int) {
        viewModelScope.launch {
            repository.toggleWishlist(productId)
        }
    }

    // --- Support Chat ---
    val userChatInput = MutableStateFlow("")

    fun sendChatMessage() {
        val input = userChatInput.value.trim()
        if (input.isEmpty()) return
        userChatInput.value = ""

        viewModelScope.launch {
            repository.sendChatMessage(input, isUser = true)
            // Simulate customer support agent automatic reply after 1 second
            kotlinx.coroutines.delay(1000)
            val replyText = getSupportAgentResponse(input)
            repository.sendChatMessage(replyText, isUser = false)
        }
    }

    private fun getSupportAgentResponse(query: String): String {
        val q = query.lowercase()
        return when {
            q.contains("order") || q.contains("track") -> "Certainly! You can track all your orders in your Dashboard under 'My Orders'. We ship via secure express courier with real-time tracking!"
            q.contains("size") || q.contains("fitting") -> "Our sizes range from S to XXL. You can find detailed fitting dimensions directly on each product details page!"
            q.contains("return") || q.contains("refund") -> "We support a hassle-free 7-day return policy for any unworn apparel with original tags. Feel free to contact our hotline for quick pickups!"
            q.contains("discount") || q.contains("coupon") || q.contains("promo") -> "You can use code 'BAYEZID10' for 10% off your first luxury order, or 'FASHION20' for an exclusive 20% discount on featured garments!"
            q.contains("payment") || q.contains("stripe") || q.contains("cod") -> "We support multiple secure checkout methods: Stripe, PayPal, SSLCommerz (for bkash, Nagad, Visa/MasterCard) and Cash on Delivery!"
            q.contains("bangla") || q.contains("language") -> "To translate the app to Bengali, navigate to Dashboard -> Language settings and select 'বাংলা'!"
            else -> "Thank you for reaching out to Bayezid Fashion Support. Your satisfaction is our top priority. Let us know if you have any questions about our premium silk collections, tailored panjabis, or leather accessories!"
        }
    }

    // --- Localization Helper ---
    fun tr(en: String, bn: String): String {
        val lang = userProfile.value?.preferredLanguage ?: "en"
        return if (lang == "bn") bn else en
    }

    fun toggleLanguage() {
        viewModelScope.launch {
            val current = userProfile.value?.preferredLanguage ?: "en"
            val next = if (current == "en") "bn" else "en"
            repository.updatePreferredLanguage(next)
        }
    }

    fun toggleCurrency() {
        viewModelScope.launch {
            val current = userProfile.value?.preferredCurrency ?: "USD"
            val next = if (current == "USD") "BDT" else "USD"
            repository.updatePreferredCurrency(next)
        }
    }

    fun formatPrice(usdPrice: Double): String {
        val currency = userProfile.value?.preferredCurrency ?: "USD"
        return if (currency == "BDT") {
            val bdtAmount = usdPrice * 118.0
            String.format("৳%,.0f", bdtAmount)
        } else {
            String.format("$%,.2f", usdPrice)
        }
    }

    // --- Admin panel metrics ---
    val adminNewProductName = MutableStateFlow("")
    val adminNewProductCategory = MutableStateFlow("Men's Fashion")
    val adminNewProductPrice = MutableStateFlow("")
    val adminNewProductDesc = MutableStateFlow("")

    fun adminCreateProduct() {
        val name = adminNewProductName.value.trim()
        val price = adminNewProductPrice.value.toDoubleOrNull() ?: 0.0
        val desc = adminNewProductDesc.value.trim()
        val cat = adminNewProductCategory.value

        if (name.isEmpty() || price <= 0.0 || desc.isEmpty()) return

        viewModelScope.launch {
            repository.addProduct(
                ProductEntity(
                    name = name,
                    nameBn = "প্রিমিয়াম " + name,
                    description = desc,
                    descriptionBn = "অত্যন্ত সুন্দর এবং প্রিমিয়াম মানের ফ্যাশন পোশাক।",
                    category = cat,
                    categoryBn = if (cat == "Men's Fashion") "পুরুষদের ফ্যাশন" else "নারীদের ফ্যাশন",
                    price = price,
                    imageResName = "img_app_icon",
                    availableColors = "#111827,#2563EB",
                    availableSizes = "S,M,L,XL"
                )
            )
            adminNewProductName.value = ""
            adminNewProductPrice.value = ""
            adminNewProductDesc.value = ""
        }
    }
}
