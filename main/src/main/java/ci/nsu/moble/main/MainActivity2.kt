package ci.nsu.moble.people

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                MainScreen()
            }
        }
    }
}

private val colorsMap = mapOf(
    "Red" to Color(0xFFFF0000),
    "Orange" to Color(0xFFFFA500),
    "Yellow" to Color(0xFFFFFF00),
    "Green" to Color(0xFF00FF00),
    "Blue" to Color(0xFF0000FF),
    "Indigo" to Color(0xFF4B0082),
    "Violet" to Color(0xFFEE82EE)
)

@Composable
fun MainScreen() {
    var selectedColor by remember { mutableStateOf<Color?>(null) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(selectedColor ?: Color.White)
    ) {
        Column(
            modifier = Modifier.align(Alignment.Center)
        ) {
            Text(
                text = "Выберите цвет:",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(16.dp)
            )
            LazyColumn {
                items(colorsMap.toList()) { (name, color) ->
                    ColorItem(
                        name = name,
                        color = color,
                        onItemClick = { selectedColor = color }
                    )
                }
            }
        }
    }
}

@Composable
fun ColorItem(name: String, color: Color, onItemClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onItemClick() }
            .padding(16.dp)
    ) {
        Text(
            text = name,
            color = color,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}