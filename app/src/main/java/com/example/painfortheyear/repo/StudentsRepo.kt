package com.example.painfortheyear.repo

import com.example.painfortheyear.myComponents.StudentData

class StudentsRepo : IStudentsRepo {

    val studentsMock = ArrayList<StudentData>()

    init {
        studentsMock.add(StudentData("Marcos", false))
        studentsMock.add(StudentData("Pedro", false))
    }


    override fun addStudent(student: StudentData): StudentData {
        studentsMock.add(student)
        return student
    }

    override fun getStudents(): List<StudentData> {
        return studentsMock
    }


}