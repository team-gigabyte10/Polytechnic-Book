package com.example.data.remote

import com.example.domain.model.CheckoutRequest
import com.example.domain.model.OrderStatus
import com.example.domain.model.PaymentGateway
import com.example.domain.model.PaymentMode
import kotlinx.coroutines.delay
import java.util.Locale
import kotlin.random.Random

data class PaymentVerificationOutcome(
    val status: OrderStatus,
    val normalizedTrxId: String,
    val message: String
)

/**
 * Validates Bangladesh mobile wallet numbers (01XXXXXXXXX), transaction IDs,
 * and orchestrates gateway checkout vs. Send Money verification states.
 */
class PaymentVerificationService {

    private val bdPhoneRegex = Regex("^01[3-9]\\d{8}$")
    private val trxIdRegex = Regex("^[A-Za-z0-9]{6,20}$")

    fun validateRequest(request: CheckoutRequest): String? {
        val cleanPhone = request.senderPhone.replace("-", "").replace(" ", "").trim()
        if (!bdPhoneRegex.matches(cleanPhone)) {
            return "Enter a valid 11-digit Bangladesh mobile number (e.g., 017XXXXXXXX)."
        }
        return when (request.paymentMode) {
            PaymentMode.GATEWAY_CHECKOUT -> {
                if (request.otpCode.trim().length < 4) {
                    "Enter the 4–6 digit gateway verification code to authorize payment."
                } else {
                    null
                }
            }
            PaymentMode.SEND_MONEY -> {
                val cleanTrx = request.transactionId.trim()
                if (!trxIdRegex.matches(cleanTrx)) {
                    "Enter a valid ${request.gateway.displayName} Transaction ID (6–20 alphanumeric characters)."
                } else {
                    null
                }
            }
        }
    }

    suspend fun processPayment(
        request: CheckoutRequest
    ): Result<PaymentVerificationOutcome> {
        val validationError = validateRequest(request)
        if (validationError != null) {
            return Result.failure(IllegalArgumentException(validationError))
        }

        // Brief realistic verification processing window
        delay(650)

        return when (request.paymentMode) {
            PaymentMode.GATEWAY_CHECKOUT -> {
                val prefix = when (request.gateway) {
                    PaymentGateway.BKASH -> "BKS"
                    PaymentGateway.NAGAD -> "NGD"
                    PaymentGateway.ROCKET -> "RKT"
                }
                val suffix = (1000000..9999999).random(Random.Default).toString()
                val generatedTrx = "$prefix$suffix"
                Result.success(
                    PaymentVerificationOutcome(
                        status = OrderStatus.VERIFIED,
                        normalizedTrxId = generatedTrx,
                        message = "${request.gateway.displayName} payment verified. Books unlocked in your Library!"
                    )
                )
            }
            PaymentMode.SEND_MONEY -> {
                val cleanTrx = request.transactionId.trim().uppercase(Locale.US)
                Result.success(
                    PaymentVerificationOutcome(
                        status = OrderStatus.PENDING_VERIFICATION,
                        normalizedTrxId = cleanTrx,
                        message = "Send Money TrxID $cleanTrx submitted for Admin verification. Your books will unlock upon approval."
                    )
                )
            }
        }
    }
}
