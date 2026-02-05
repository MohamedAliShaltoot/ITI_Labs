package com.example.croutine

import kotlinx.coroutines.*
/*
Create a suspend function that takes an array as an inputs and
outputs the summation of its elements.
 */
suspend fun sumArray(arr: IntArray): Int = coroutineScope {
    async {
        var sum = 0
        for (num in arr) {
            delay(100)
            sum += num
        }
        sum
    }.await()
}

fun main() {
    runBlocking {
    val result = sumArray(intArrayOf(1, 2, 3, 4, 5))
    println("Sum: $result")
}}
