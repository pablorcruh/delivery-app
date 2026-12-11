package ec.com.pablorcruh.food_delivery.ui.features.auth.login

sealed class SignInEvent {
    object Nothing: SignInEvent()
    object Success: SignInEvent()
    object Error: SignInEvent()
    object Loading: SignInEvent()
}