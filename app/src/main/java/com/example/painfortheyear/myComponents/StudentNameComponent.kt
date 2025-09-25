package com.example.painfortheyear.myComponents

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun StudentName(name : String, isChosen : Boolean) {

    Box(modifier = Modifier
        .fillMaxWidth().background(Color.White)



    ) {
        Text(text = name)
    }

}

@Preview
@Composable
fun StudentNamePreview() {
    StudentName("MARCOS PERFECTO ARJONA", true)
}