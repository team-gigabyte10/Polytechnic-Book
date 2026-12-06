package com.example.domain.model

enum class UserRole(val label: String) {
    STUDENT("Student"),
    ADMIN("Admin")
}

enum class PaymentGateway(
    val displayName: String,
    val merchantNumber: String,
    val accountType: String,
    val accentHex: Long
) {
    BKASH(
        displayName = "bKash",
        merchantNumber = "01711-004829",
        accountType = "Merchant / Personal",
        accentHex = 0xFFD12053
    ),
    NAGAD(
        displayName = "Nagad",
        merchantNumber = "01819-004829",
        accountType = "Merchant / Personal",
        accentHex = 0xFFEC1D24
    ),
    ROCKET(
        displayName = "Rocket",
        merchantNumber = "01911-0048296",
        accountType = "DBBL Mobile Banking",
        accentHex = 0xFF8C3494
    )
}

enum class PaymentMode(val label: String, val subtitle: String) {
    GATEWAY_CHECKOUT(
        label = "Official Gateway Checkout",
        subtitle = "Instant verification & automatic book unlock"
    ),
    SEND_MONEY(
        label = "Send Money (Manual TrxID)",
        subtitle = "Send to PolyBook number & submit TrxID for approval"
    )
}

enum class OrderStatus(val label: String) {
    PENDING_VERIFICATION("Pending Verification"),
    VERIFIED("Verified & Unlocked"),
    REJECTED("Rejected")
}

enum class AppThemeMode(val label: String) {
    SYSTEM("System"),
    LIGHT("Light"),
    DARK("Dark")
}

enum class ReaderTheme(val label: String) {
    PAPER("Paper"),
    SEPIA("Sepia"),
    NIGHT("Night")
}

data class ReaderSettings(
    val fontSizeSp: Int = 16,
    val readerTheme: ReaderTheme = ReaderTheme.PAPER
)

data class CheckoutRequest(
    val gateway: PaymentGateway,
    val paymentMode: PaymentMode,
    val senderPhone: String,
    val transactionId: String,
    val otpCode: String = ""
)

data class GatewaySalesStat(
    val gateway: String,
    val totalBdt: Int,
    val orderCount: Int
)

data class TechnologySalesStat(
    val technology: String,
    val bookCount: Int,
    val revenueBdt: Int
)

data class AdminAnalyticsSummary(
    val totalRevenueBdt: Int = 0,
    val verifiedOrdersCount: Int = 0,
    val pendingOrdersCount: Int = 0,
    val totalStudentsCount: Int = 0,
    val totalBooksCount: Int = 0,
    val gatewayStats: List<GatewaySalesStat> = emptyList(),
    val technologyStats: List<TechnologySalesStat> = emptyList()
)
