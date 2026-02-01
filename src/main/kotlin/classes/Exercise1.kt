package org.delcom.classes

    data class Employee(val name: String, var salary: Int)

    fun main() {
        val emp = Employee("Martha Olivia", 20)
        println(emp)
        emp.salary += 10
        println(emp)
    }