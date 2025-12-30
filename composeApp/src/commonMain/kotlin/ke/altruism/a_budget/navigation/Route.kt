package ke.altruism.a_budget.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface Route: NavKey {

    @Serializable
    data object OnboardingScreen: Route, NavKey

    @Serializable
    data class HomeScreen(val username: String): Route, NavKey
}