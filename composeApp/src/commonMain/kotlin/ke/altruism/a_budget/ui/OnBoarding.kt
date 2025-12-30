package ke.altruism.a_budget.ui

import abudget.composeapp.generated.resources.Res
import abudget.composeapp.generated.resources.onboarding_ic
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource

@Composable
fun OnBoarding(
    onGetStartedClick: (String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.Start
    ) {
        Spacer(modifier = Modifier.weight(1f))
        Image(
            painterResource(Res.drawable.onboarding_ic),
            null
        )

        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = "Get clarity. Get control.",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Light
        )

        Text(
            text = "Know where your money goes. Clarity brings confidence in your financial journey.",
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Light
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Control comes from knowing your habits.\n" +
                    "Discover where your money goes and make smarter choices.",
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Light
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.extraSmall,
            onClick = {
                onGetStartedClick("Engineer")
            }) {
            Text("Get started")
        }
    }
}