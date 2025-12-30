package ke.altruism.a_budget.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import androidx.savedstate.serialization.SavedStateConfiguration
import ke.altruism.a_budget.ui.Home
import ke.altruism.a_budget.ui.OnBoarding
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

@Composable
fun NavigationRoot(
    modifier: Modifier = Modifier,
) {
    val backStack = rememberNavBackStack(
        configuration = SavedStateConfiguration {
            serializersModule = SerializersModule {
                polymorphic(NavKey::class) {
                    subclass(Route.OnboardingScreen::class, Route.OnboardingScreen.serializer())
                    subclass(Route.HomeScreen::class, Route.HomeScreen.serializer())
                }
            }
        },
        Route.OnboardingScreen
    )

    NavDisplay(
        backStack = backStack,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = { key ->
            when(key) {
                is Route.OnboardingScreen -> {
                    NavEntry(key) {
                        OnBoarding(
                            onGetStartedClick = {
                               backStack.add(Route.HomeScreen(it))
                            }
                        )
                    }
                }
                is Route.HomeScreen -> {
                    NavEntry(key) {
                        Home(key.username)
                    }
                }
                else -> error("UnKnown Nav Key : $key")
            }
        }
    )
}