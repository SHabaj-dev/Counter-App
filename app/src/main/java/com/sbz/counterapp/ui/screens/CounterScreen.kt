package com.sbz.counterapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.sbz.counterapp.ui.components.CustomButton

@Composable
fun CounterScreen(modifier: Modifier = Modifier) {

    var counter by rememberSaveable {
        mutableIntStateOf(0)
    }

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Count: $counter",
            style = MaterialTheme.typography.headlineMedium
        )

        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {

            CustomButton(buttonText = "Increase") {
                counter++
            }
            Spacer(modifier = Modifier.width(8.dp))
            CustomButton(buttonText = "Reset") {
                counter = 0
            }
            Spacer(modifier = Modifier.width(8.dp))
            CustomButton(buttonText = "Decrease") {
                if (counter > 0) {
                    counter--
                }
            }

        }

    }

}

@Preview(showSystemUi = true, showBackground = true)
@Composable
private fun CounterScreenPreview() {
    CounterScreen()
}