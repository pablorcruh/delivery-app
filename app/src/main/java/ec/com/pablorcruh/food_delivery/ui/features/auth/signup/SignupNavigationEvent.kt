package ec.com.pablorcruh.food_delivery.ui.features.auth.signup

sealed class SignupNavigationEvent {

    object NavigateToLogin: SignupNavigationEvent()
    object NavigateToHome: SignupNavigationEvent()
}