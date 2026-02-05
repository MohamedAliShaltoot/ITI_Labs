package com.example.croutine

import kotlinx.coroutines.*
/*
 Create a suspend function that returns a factorial of a given
number using the async builder.
 */
suspend fun factorial(n: Int): Long = coroutineScope {
    async {
        var result = 1L
        for (i in 1..n) {
            result *= i
            delay(100)
        }
        result
    }.await()
}

fun main() {
    runBlocking {
    val result = factorial(5)
    println("Factorial: $result")
}}
