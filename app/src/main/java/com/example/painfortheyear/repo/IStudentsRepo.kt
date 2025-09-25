package com.example.painfortheyear.repo

import com.example.painfortheyear.myComponents.StudentData

interface IStudentsRepo {

    fun addStudent(student : StudentData) : StudentData

    fun getStudents() : List<StudentData>
}