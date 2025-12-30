package ke.altruism.a_budget

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "ABudget",
    ) {
        App()
    }
}