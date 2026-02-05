package com.example.labs

fun main() {

    var firstName: String?

    do {
        print("Enter first name: ")
        firstName = readLine()
    } while (firstName.isNullOrBlank() || firstName.all { it.isDigit() })

    println("Hello $firstName")
}