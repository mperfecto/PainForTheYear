package com.example.painfortheyear.viewModels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.painfortheyear.myComponents.StudentData
import com.example.painfortheyear.repo.IStudentsRepo
import com.example.painfortheyear.repo.StudentsRepo

class MainActivityVM : ViewModel() {

    val students : MutableLiveData<List<StudentData>> = MutableLiveData()
    val repo : IStudentsRepo = StudentsRepo()

    fun getAllStudents() {

        students.postValue(repo.getStudents())

    }

}