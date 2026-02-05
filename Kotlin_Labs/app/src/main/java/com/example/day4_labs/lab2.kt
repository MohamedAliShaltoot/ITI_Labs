package com.example.day4_labs

fun calculator(
    a: Double, b: Double, operation: (Double, Double) -> Double): Double {
    return operation(a, b)
}
val add = { x: Double, y: Double -> x + y }
val subtract = { x: Double, y: Double -> x - y }
val multiply = { x: Double, y: Double -> x * y }
val divide = { x: Double, y: Double ->
    if (y != 0.0) x / y else 0.0
}

fun main() {
    println("Add: " + calculator(10.0, 5.0, add))
    println("Subtract: " + calculator(10.0, 5.0, subtract))
    println("Multiply: " + calculator(10.0, 5.0, multiply))
    println("Divide: " + calculator(10.0, 5.0, divide))
}
