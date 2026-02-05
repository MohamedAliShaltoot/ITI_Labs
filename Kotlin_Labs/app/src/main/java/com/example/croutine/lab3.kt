package com.example.croutine

import kotlinx.coroutines.*
/*
Create 2 coroutines that perform parallel tasks and cancel both
after 10 seconds. (Try to use exception handling)
 */
fun main() {
    runBlocking {
    val job1 = launch {
        try {
            while (true) {
                println("Coroutine 1 running...")
                delay(1000)
            }
        } catch (e: CancellationException) {
            println("Coroutine 1 cancelled")
        }
    }

    val job2 = launch {
        try {
            while (true) {
                println("Coroutine 2 running...")
                delay(1000)
            }
        } catch (e: CancellationException) {
            println("Coroutine 2 cancelled")
        }
    }

    delay(10000)
    println("Cancelling both coroutines...")
   // job1.cancel()
  //  job2.cancel()
job1.cancelAndJoin()
job2.cancelAndJoin()
   // joinAll(job1, job2)
}}
