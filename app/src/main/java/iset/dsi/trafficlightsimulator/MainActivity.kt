package iset.dsi.trafficlightsimulator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import iset.dsi.trafficlightsimulator.ui.theme.TrafficLightSimulatorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TrafficLightSimulatorTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    TrafficLightScreen()
                }
            }
        }
    }
}

@Composable
fun TrafficLightScreen() {
    // 0 = Red, 1 = Yellow, 2 = Green
    var currentState by rememberSaveable { mutableStateOf(0) }

    val (color, label) = when (currentState) {
        0 -> Pair(Color(0xFFE74C3C), "RED")
        1 -> Pair(Color(0xFFF1C40F), "YELLOW")
        2 -> Pair(Color(0xFF2ECC71), "GREEN")
        else -> Pair(Color.Gray, "UNKNOWN")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Traffic Light",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Colored circle
        Box(
            modifier = Modifier
                .size(160.dp)
                .background(color = color, shape = CircleShape)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = label, fontSize = 28.sp)

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { currentState = (currentState + 1) % 3 }
        ) {
            Text("Next Light")
        }

        Spacer(modifier = Modifier.height(18.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(
                onClick = { currentState = 0 },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE74C3C))
            ) {
                Text("STOP")
            }

            Button(
                onClick = { currentState = 2 },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2ECC71))
            ) {
                Text("GO")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TrafficLightPreview() {
    TrafficLightSimulatorTheme {
        TrafficLightScreen()
    }
}
