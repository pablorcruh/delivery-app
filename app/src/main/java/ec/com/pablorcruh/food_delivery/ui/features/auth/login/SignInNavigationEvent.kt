package ec.com.pablorcruh.food_delivery.ui.features.auth.login

sealed class SignInNavigationEvent {

    object NavigateToSignUp: SignInNavigationEvent()
    object NavigateToHome: SignInNavigationEvent()
}