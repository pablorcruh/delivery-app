package ec.com.pablorcruh.food_delivery.ui.features.auth.signup

sealed class SignupEvent {

    object Nothing: SignupEvent()
    object Success: SignupEvent()
    object Error: SignupEvent()
    object Loading: SignupEvent()
}