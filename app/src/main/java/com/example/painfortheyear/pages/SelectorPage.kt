package com.example.painfortheyear.pages

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.painfortheyear.myComponents.CustomButton
import com.example.painfortheyear.myComponents.StudentData
import com.example.painfortheyear.myComponents.CustomList
import com.example.painfortheyear.viewModels.MainActivityVM

@Composable
fun SelectorPage(vm: MainActivityVM) {

    val studentsState by vm.students.observeAsState()
    var st = studentsState
    if (studentsState == null) {
        st = ArrayList()
    }

    Column(modifier = Modifier.fillMaxWidth().fillMaxWidth()) {
        CustomList(names = st!!)
        CustomButton(textMsg = "Random") {
            //TO-DO
            return@CustomButton 0
        }

    }


}


@Preview
@Composable
fun SelectorPagePreview() {

    val vm = MainActivityVM()
    vm.getAllStudents()

    SelectorPage(vm)


}