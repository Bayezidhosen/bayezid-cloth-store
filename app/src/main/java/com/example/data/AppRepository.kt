package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AppRepository(private val db: AppDatabase) {

    private val userDao = db.userDao()
    private val productDao = db.productDao()
    private val cartDao = db.cartDao()
    private val wishlistDao = db.wishlistDao()
    private val orderDao = db.orderDao()
    private val chatDao = db.chatDao()
    private val couponDao = db.couponDao()

    // User Flows
    val userProfile: Flow<UserEntity?> = userDao.getUserProfile()

    suspend fun saveUserProfile(user: UserEntity) {
        userDao.insertOrUpdateUser(user)
    }

    suspend fun updatePreferredLanguage(lang: String) {
        val current = userDao.getUserProfileSync()
        if (current != null) {
            userDao.insertOrUpdateUser(current.copy(preferredLanguage = lang))
        } else {
            userDao.insertOrUpdateUser(UserEntity(name = "Bayezid", email = "bayezid@example.com", preferredLanguage = lang))
        }
    }

    suspend fun updatePreferredCurrency(currency: String) {
        val current = userDao.getUserProfileSync()
        if (current != null) {
            userDao.insertOrUpdateUser(current.copy(preferredCurrency = currency))
        } else {
            userDao.insertOrUpdateUser(UserEntity(name = "Bayezid", email = "bayezid@example.com", preferredCurrency = currency))
        }
    }

    // Product Flows
    val allProducts: Flow<List<ProductEntity>> = productDao.getAllProductsFlow()

    fun getProductById(productId: Int): Flow<ProductEntity?> = productDao.getProductByIdFlow(productId)

    suspend fun addProduct(product: ProductEntity) {
        productDao.insertProduct(product)
    }

    suspend fun deleteProduct(productId: Int) {
        productDao.deleteProductById(productId)
    }

    // Cart Flows
    val cartItems: Flow<List<CartItemEntity>> = cartDao.getCartItemsFlow()

    suspend fun addToCart(productId: Int, size: String, color: String) {
        val existing = cartDao.getCartItemsFlow().firstOrNull()?.find {
            it.productId == productId && it.selectedSize == size && it.selectedColor == color
        }
        if (existing != null) {
            cartDao.updateQuantity(existing.id, existing.quantity + 1)
        } else {
            cartDao.insertCartItem(CartItemEntity(productId = productId, quantity = 1, selectedSize = size, selectedColor = color))
        }
    }

    suspend fun updateCartQuantity(cartId: Int, quantity: Int) {
        if (quantity <= 0) {
            cartDao.deleteCartItem(cartId)
        } else {
            cartDao.updateQuantity(cartId, quantity)
        }
    }

    suspend fun removeCartItem(cartId: Int) {
        cartDao.deleteCartItem(cartId)
    }

    suspend fun clearCart() {
        cartDao.clearCart()
    }

    // Wishlist Flows
    val wishlistItems: Flow<List<WishlistItemEntity>> = wishlistDao.getWishlistFlow()

    fun isWishlisted(productId: Int): Flow<Boolean> = wishlistDao.isWishlistedFlow(productId)

    suspend fun toggleWishlist(productId: Int) {
        val current = wishlistDao.getWishlistFlow().firstOrNull() ?: emptyList()
        val exists = current.any { it.productId == productId }
        if (exists) {
            wishlistDao.removeFromWishlist(productId)
        } else {
            wishlistDao.addToWishlist(WishlistItemEntity(productId))
        }
    }

    // Order Flows
    val orders: Flow<List<OrderEntity>> = orderDao.getOrdersFlow()

    suspend fun createOrder(items: List<CartItemEntity>, totalAmount: Double, address: String, paymentMethod: String): Int {
        val formatter = SimpleDateFormat("MMM dd, yyyy HH:mm", Locale.getDefault())
        val dateString = formatter.format(Date())
        // simple items text
        val itemsText = items.joinToString("; ") { "${it.productId}x${it.quantity}(${it.selectedSize}/${it.selectedColor})" }
        val randomTracking = "BF-" + (100000..999999).random().toString()
        val order = OrderEntity(
            dateString = dateString,
            itemsJson = itemsText,
            totalAmount = totalAmount,
            shippingAddress = address,
            paymentMethod = paymentMethod,
            status = "Pending",
            trackingNumber = randomTracking
        )
        orderDao.insertOrder(order)
        return 1
    }

    suspend fun updateOrderStatus(orderId: Int, newStatus: String) {
        orderDao.updateOrderStatus(orderId, newStatus)
    }

    // Chat Flows
    val chatMessages: Flow<List<ChatMessageEntity>> = chatDao.getChatMessagesFlow()

    suspend fun sendChatMessage(text: String, isUser: Boolean = true) {
        chatDao.insertMessage(
            ChatMessageEntity(
                messageText = text,
                senderRole = if (isUser) "User" else "Support"
            )
        )
    }

    // Coupons
    val coupons: Flow<List<CouponEntity>> = couponDao.getCouponsFlow()

    suspend fun applyCoupon(code: String): CouponEntity? {
        couponDao.clearAppliedCoupons()
        val coupon = couponDao.getCouponByCode(code.uppercase().trim())
        if (coupon != null) {
            val updated = coupon.copy(isApplied = true)
            couponDao.updateCoupon(updated)
            return updated
        }
        return null
    }

    suspend fun removeAppliedCoupons() {
        couponDao.clearAppliedCoupons()
    }

    // Initial database seed
    suspend fun initializeDbIfEmpty() {
        val existingProducts = productDao.getAllProductsSync()
        if (existingProducts.isEmpty()) {
            val products = listOf(
                // Men's Fashion
                ProductEntity(
                    name = "Imperial Velvet Sherwani",
                    nameBn = "ইম্পেরিয়াল মখমল শেরওয়ানি",
                    description = "A luxurious velvet sherwani stitched with royal gold zari work. Perfect for weddings and premium traditional occasions.",
                    descriptionBn = "রাজকীয় সোনার জরি সুতোর কারুকাজ করা একটি বিলাসবহুল মখমলের শেরওয়ানি। বিয়ে এবং বিশেষ ঐতিহ্যবাহী অনুষ্ঠানের জন্য নিখুঁত।",
                    category = "Men's Fashion",
                    categoryBn = "পুরুষদের ফ্যাশন",
                    price = 249.99,
                    discountPercent = 15,
                    imageResName = "img_hero_banner",
                    rating = 4.9f,
                    reviewsCount = 42,
                    isFeatured = true,
                    isNewArrival = true,
                    isBestSeller = true,
                    isFlashSale = false,
                    stockCount = 15,
                    availableColors = "#111827,#374151,#9CA3AF",
                    availableSizes = "M,L,XL,XXL"
                ),
                ProductEntity(
                    name = "Premium Cotton Panjabi",
                    nameBn = "প্রিমিয়াম সুতি পাঞ্জাবি",
                    description = "Handcrafted with premium organic long-staple cotton. Breathable, minimalist design suitable for daily style and gatherings.",
                    descriptionBn = "প্রিমিয়াম অর্গানিক সুতি কাপড় দ্বারা তৈরি। প্রতিদিনের স্টাইল এবং পারিবারিক অনুষ্ঠানের জন্য আরামদায়ক ও মিনিমাল ডিজাইন।",
                    category = "Men's Fashion",
                    categoryBn = "পুরুষদের ফ্যাশন",
                    price = 45.00,
                    discountPercent = 5,
                    imageResName = "img_app_icon",
                    rating = 4.7f,
                    reviewsCount = 118,
                    isFeatured = false,
                    isNewArrival = false,
                    isBestSeller = true,
                    isFlashSale = true,
                    stockCount = 120,
                    availableColors = "#FFFFFF,#F3F4F6,#FEF3C7,#E0F2FE",
                    availableSizes = "S,M,L,XL"
                ),
                // Women's Fashion
                ProductEntity(
                    name = "Royal Silk Jamdani Saree",
                    nameBn = "রাজকীয় রেশম জামদানি শাড়ি",
                    description = "Exquisite handcrafted pure silk Jamdani saree with floral weave details. A masterpiece from traditional weavers.",
                    descriptionBn = "ফুলের মোটিফ এবং ঐতিহ্যবাহী তাঁতশিল্পের দ্বারা বোনা খাঁটি রেশম জামদানি শাড়ি।",
                    category = "Women's Fashion",
                    categoryBn = "নারীদের ফ্যাশন",
                    price = 179.99,
                    discountPercent = 10,
                    imageResName = "img_hero_banner",
                    rating = 4.9f,
                    reviewsCount = 31,
                    isFeatured = true,
                    isNewArrival = true,
                    isBestSeller = false,
                    isFlashSale = false,
                    stockCount = 12,
                    availableColors = "#DC2626,#D97706,#2563EB",
                    availableSizes = "Free Size"
                ),
                ProductEntity(
                    name = "Premium Georgette Lehengha",
                    nameBn = "প্রিমিয়াম জর্জেট লেহেঙ্গা",
                    description = "Heavy embroidered georgette wedding lehenga set with silk inner. Glamorous finish and flowy drape.",
                    descriptionBn = "সিল্ক ইনার সহ ভারী সূচিকর্ম করা জর্জেট লেহেঙ্গা সেট। জমকালো এবং আকর্ষণীয় সাজের জন্য সেরা।",
                    category = "Women's Fashion",
                    categoryBn = "নারীদের ফ্যাশন",
                    price = 319.99,
                    discountPercent = 20,
                    imageResName = "img_hero_banner",
                    rating = 4.8f,
                    reviewsCount = 27,
                    isFeatured = false,
                    isNewArrival = false,
                    isBestSeller = true,
                    isFlashSale = false,
                    stockCount = 8,
                    availableColors = "#EC4899,#8B5CF6,#10B981",
                    availableSizes = "M,L,XL"
                ),
                // Kids
                ProductEntity(
                    name = "Linen Floral Summer Suit",
                    nameBn = "লিনেন ফ্লোরাল সামার স্যুট",
                    description = "Soft, anti-allergic linen apparel set for children. Cute floral embroidery and breathable tailoring.",
                    descriptionBn = "শিশুদের জন্য নরম ও আরামদায়ক লিনেন পোশাক। সুন্দর ফ্লোরাল ডিজাইন এবং টেকসই সেলাই।",
                    category = "Kids",
                    categoryBn = "বাচ্চাদের পোশাক",
                    price = 27.99,
                    discountPercent = 0,
                    imageResName = "img_app_icon",
                    rating = 4.6f,
                    reviewsCount = 18,
                    isFeatured = false,
                    isNewArrival = true,
                    isBestSeller = false,
                    isFlashSale = false,
                    stockCount = 45,
                    availableColors = "#FEF3C7,#FCE7F3,#D1FAE5",
                    availableSizes = "2T,3T,4T,5"
                ),
                // Shoes
                ProductEntity(
                    name = "Italian Premium Leather Oxfords",
                    nameBn = "ইতালীয় প্রিমিয়াম চামড়ার অক্সফোর্ড",
                    description = "Crafted with authentic hand-painted full grain calf leather. Elegant stitching and robust wooden sole construction.",
                    descriptionBn = "খাঁটি ফুল-গ্রেইন বাছুরের চামড়া দ্বারা চমৎকারভাবে তৈরি। মার্জিত সেলাই এবং দীর্ঘস্থায়ী কাঠের সোলের গঠন।",
                    category = "Shoes",
                    categoryBn = "জুতো",
                    price = 119.99,
                    discountPercent = 10,
                    imageResName = "img_app_icon",
                    rating = 4.8f,
                    reviewsCount = 67,
                    isFeatured = true,
                    isNewArrival = false,
                    isBestSeller = true,
                    isFlashSale = false,
                    stockCount = 30,
                    availableColors = "#1F2937,#4B5563,#78350F",
                    availableSizes = "40,41,42,43,44"
                ),
                // Bags
                ProductEntity(
                    name = "Classic Suede Leather Tote",
                    nameBn = "ক্লাসিক চামড়ার টোট ব্যাগ",
                    description = "Roomy minimalist tote constructed from luxurious split suede leather. Includes protective brass hardware and organizer pockets.",
                    descriptionBn = "বিলাসবহুল সোয়েড চামড়া দ্বারা নির্মিত প্রশস্ত মিনিমাল ব্যাগ। চাবি এবং ফোন রাখার জন্য আলাদা পকেট রয়েছে।",
                    category = "Bags",
                    categoryBn = "ব্যাগ",
                    price = 99.99,
                    discountPercent = 25,
                    imageResName = "img_hero_banner",
                    rating = 4.7f,
                    reviewsCount = 49,
                    isFeatured = false,
                    isNewArrival = true,
                    isBestSeller = false,
                    isFlashSale = true,
                    stockCount = 20,
                    availableColors = "#78350F,#111827,#D1D5DB",
                    availableSizes = "Medium,Large"
                ),
                // Watches
                ProductEntity(
                    name = "AeroGold Mechanical Watch",
                    nameBn = "অ্যারোগোল্ড মেকানিক্যাল ঘড়ি",
                    description = "An analog mechanical chronograph with scratch-proof sapphire crystal glass and luxury golden strap details.",
                    descriptionBn = "স্ক্র্যাচ-প্রুফ নীলকান্তমণি গ্লাস এবং বিলাসবহুল সোনালী স্ট্র্যাপ সহ একটি মেকানিক্যাল ক্রোনোগ্রাফ ঘড়ি।",
                    category = "Watches",
                    categoryBn = "ঘড়ি",
                    price = 199.99,
                    discountPercent = 30,
                    imageResName = "img_app_icon",
                    rating = 4.9f,
                    reviewsCount = 84,
                    isFeatured = true,
                    isNewArrival = false,
                    isBestSeller = true,
                    isFlashSale = false,
                    stockCount = 15,
                    availableColors = "#F59E0B,#111827,#E5E7EB",
                    availableSizes = "42mm"
                ),
                // Winter Collection
                ProductEntity(
                    name = "Himalayan Pure Cashmere Scarf",
                    nameBn = "হিমালয়ান বিশুদ্ধ কাশ্মীরি স্কার্ফ",
                    description = "100% pure Himalayan organic cashmere wool. Incredibly soft, providing luxurious warmth during cold seasons.",
                    descriptionBn = "১০০% খাঁটি হিমালয় অঞ্চলের কাশ্মীরি উলের স্কার্ফ। অত্যন্ত নরম এবং শীতে বিলাসবহুল উষ্ণতা প্রদানকারী।",
                    category = "Winter Collection",
                    categoryBn = "শীতকালীন সংগ্রহ",
                    price = 64.99,
                    discountPercent = 5,
                    imageResName = "img_hero_banner",
                    rating = 4.8f,
                    reviewsCount = 53,
                    isFeatured = false,
                    isNewArrival = true,
                    isBestSeller = false,
                    isFlashSale = false,
                    stockCount = 40,
                    availableColors = "#1F2937,#374151,#E5E7EB,#FEE2E2",
                    availableSizes = "Standard"
                ),
                // Summer Collection
                ProductEntity(
                    name = "Breathable Linen Beach Shirt",
                    nameBn = "শ্বাসপ্রশ্বাসযোগ্য লিনেন সৈকত শার্ট",
                    description = "Relaxed-fit pure organic linen shirt. Keeps you dry and stylish in warm tropical summer weather.",
                    descriptionBn = "রিল্যাক্সড-ফিট খাঁটি অর্গানিক লিনেন শার্ট। গ্রীষ্মের উষ্ণ ও আর্দ্র আবহাওয়ায় আপনাকে রাখবে সতেজ ও স্টাইলিশ।",
                    category = "Summer Collection",
                    categoryBn = "গ্রীষ্মকালীন সংগ্রহ",
                    price = 39.99,
                    discountPercent = 12,
                    imageResName = "img_hero_banner",
                    rating = 4.5f,
                    reviewsCount = 95,
                    isFeatured = false,
                    isNewArrival = false,
                    isBestSeller = false,
                    isFlashSale = true,
                    stockCount = 150,
                    availableColors = "#FFFFFF,#E0F2FE,#D1FAE5,#F3F4F6",
                    availableSizes = "M,L,XL,XXL"
                )
            )
            productDao.insertProducts(products)
        }

        // Coupons
        val existingCoupons = couponDao.getCouponsFlow().firstOrNull() ?: emptyList()
        if (existingCoupons.isEmpty()) {
            couponDao.insertCoupons(
                listOf(
                    CouponEntity("BAYEZID10", 10, "Save 10% on your entire order", "সম্পূর্ণ অর্ডারে ১০% ছাড় পান"),
                    CouponEntity("FASHION20", 20, "Save 20% on featured luxury apparel", "নির্বাচিত পোশাকে ২০% ছাড় পান"),
                    CouponEntity("FREE50", 15, "Special $15 discount for new users", "নতুন গ্রাহকদের জন্য বিশেষ ছাড়")
                )
            )
        }

        // Initialize User Profile
        val currentUser = userDao.getUserProfileSync()
        if (currentUser == null) {
            userDao.insertOrUpdateUser(
                UserEntity(
                    id = 1,
                    name = "Bayezid Hosen",
                    email = "bayezid@example.com",
                    phone = "+8801712345678",
                    isLoggedIn = true,
                    role = "User",
                    street = "Dhanmondi Road 27",
                    city = "Dhaka",
                    postalCode = "1209",
                    country = "Bangladesh",
                    preferredLanguage = "en",
                    preferredCurrency = "USD"
                )
            )
        }

        // Initial welcome chat messages
        val currentChats = chatDao.getChatMessagesFlow().firstOrNull() ?: emptyList()
        if (currentChats.isEmpty()) {
            chatDao.insertMessage(
                ChatMessageEntity(
                    messageText = "Hello! Welcome to Bayezid Fashion. How can we help you choose your premium outfit today?",
                    senderRole = "Support"
                )
            )
        }
    }
}
