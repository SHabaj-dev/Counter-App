package com.sbz.counterapp.ui.components

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun CustomButton(
    modifier: Modifier = Modifier,
    buttonText: String,
    onCounterUpdate: () -> Unit
) {

    Button(
        onClick = onCounterUpdate
    ) {
        Text(text = buttonText)
    }


}