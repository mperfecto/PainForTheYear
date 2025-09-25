package com.example.painfortheyear.myComponents

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview


class StudentData (var name : String, var isChosen : Boolean)

@Composable
fun CustomList(names : List<StudentData>) {
    Column (modifier = Modifier) {
        names.forEach { studentData ->
            StudentName(studentData.name, studentData.isChosen)
        }

    }
}

@Preview
@Composable
fun customListPreview() {
    val students = ArrayList<StudentData>()
    CustomList(students)
}