package com.example.painfortheyear.myComponents

import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun CustomButton(textMsg : String, action: () -> Int) {

    Box(modifier = Modifier
        .width(150.dp)
        .height(50.dp)
    ) {

        Button(onClick = { action }, modifier = Modifier
            .fillMaxWidth().fillMaxHeight(),
            colors = ButtonColors(
                containerColor = Color.Red,
                contentColor = Color.White,
                disabledContainerColor = Color.White,
                disabledContentColor = Color.White

            )
        ) {
            Text(text = textMsg)
        }

    }


}

@Preview
@Composable
fun CustomButtlePreview() {
    CustomButton(textMsg = "Quien Pringa?") {
        Log.e("preview", "Click on button")
    }
}