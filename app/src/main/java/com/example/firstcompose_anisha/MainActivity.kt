package com.example.firstcompose_anisha

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.firstcompose_anisha.ui.theme.FirstCompose_AnishaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FirstCompose_AnishaTheme {
                ModifierExperimentScreen()
            }
        }
    }
}

@Composable
fun ModifierExperimentScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(30.dp)
    ) {

        Text("Experiment 1: Padding Modifier")

        PaddingExample()

        Text("Experiment 2: fillMaxWidth Modifier")

        FillWidthExample()

        Text("Experiment 3: Weight Modifier")

        WeightExample()
    }
}

@Composable
fun PaddingExample() {

    Column(
        modifier = Modifier
            .background(Color.LightGray)
            .padding(20.dp)
    ) {
        Text("This text has padding")
        Button(onClick = {}) {
            Text("Click Me")
        }
    }
}

@Composable
fun FillWidthExample() {

    Button(
        onClick = {},
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Text("Full Width Button")
    }
}

@Composable
fun WeightExample() {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
    ) {

        Box(
            modifier = Modifier
                .weight(1f)
                .background(Color.Red),
            contentAlignment = Alignment.Center
        ) {
            Text("Box 1")
        }

        Box(
            modifier = Modifier
                .weight(1f)
                .background(Color.Blue),
            contentAlignment = Alignment.Center
        ) {
            Text("Box 2")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewModifierExperiments() {
    FirstCompose_AnishaTheme {
        ModifierExperimentScreen()
    }
}