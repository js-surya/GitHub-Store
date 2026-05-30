package zed.rainxch.githubstore.app.onboarding

sealed interface OnboardingEvent {
    data class NavigateToSignIn(
        val returnToOnboarding: Boolean,
    ) : OnboardingEvent

    data object NavigateToHome : OnboardingEvent
}
