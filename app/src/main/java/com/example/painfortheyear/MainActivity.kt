package com.example.painfortheyear

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.painfortheyear.pages.SelectorPage
import com.example.painfortheyear.repo.IStudentsRepo
import com.example.painfortheyear.repo.StudentsRepo
import com.example.painfortheyear.ui.theme.PainForTheYearTheme
import com.example.painfortheyear.viewModels.MainActivityVM

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val vm = MainActivityVM()

        vm.getAllStudents()

        enableEdgeToEdge()
        setContent {
            PainForTheYearTheme {

                SelectorPage(vm = vm)

            }
        }
    }
}

