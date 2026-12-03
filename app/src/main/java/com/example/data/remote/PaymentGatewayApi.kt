package com.example.data.remote

import com.squareup.moshi.JsonClass
import retrofit2.http.Body
import retrofit2.http.POST

@JsonClass(generateAdapter = true)
data class GatewayVerifyRequestDto(
    val orderId: String,
    val userId: String,
    val gateway: String,
    val paymentMode: String,
    val amountBdt: Int,
    val senderPhone: String,
    val transactionId: String,
    val bookIds: List<String>
)

@JsonClass(generateAdapter = true)
data class GatewayVerifyResponseDto(
    val verified: Boolean,
    val orderId: String,
    val gatewayReference: String,
    val status: String,
    val message: String
)

/**
 * Backend API contract for server-side Bangladesh payment verification.
 * Official bKash, Nagad, and Rocket merchant secrets live exclusively on the backend server.
 */
interface PaymentGatewayApi {
    @POST("payments/bkash/execute")
    suspend fun verifyBkashCheckout(@Body request: GatewayVerifyRequestDto): GatewayVerifyResponseDto

    @POST("payments/nagad/verify")
    suspend fun verifyNagadCheckout(@Body request: GatewayVerifyRequestDto): GatewayVerifyResponseDto

    @POST("payments/rocket/verify")
    suspend fun verifyRocketCheckout(@Body request: GatewayVerifyRequestDto): GatewayVerifyResponseDto

    @POST("payments/send-money/submit")
    suspend fun submitSendMoney(@Body request: GatewayVerifyRequestDto): GatewayVerifyResponseDto
}
