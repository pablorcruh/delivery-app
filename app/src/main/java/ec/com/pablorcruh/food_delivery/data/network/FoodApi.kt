package ec.com.pablorcruh.food_delivery.data.network

import ec.com.pablorcruh.food_delivery.data.models.AuthResponse
import ec.com.pablorcruh.food_delivery.data.models.SigninRequest
import ec.com.pablorcruh.food_delivery.data.models.SignupRequest
import retrofit2.http.Body
import retrofit2.http.POST

interface FoodApi {

    @POST("auth/signup")
    suspend fun signup(@Body request: SignupRequest): AuthResponse

    @POST("auth/login")
    suspend fun login (@Body request: SigninRequest): AuthResponse
}