package com.example.croutine

import kotlinx.coroutines.*
/*
 Create a job and try to use join() and cancelAndJoin()
 */
fun main() {
    runBlocking {

        val job = launch {
            repeat(10) { i ->
                println("Working $i")
                delay(1000)
            }
        }

        delay(3000)
        println("Waiting using join()...")
        job.join()

        val job2 = launch {
            repeat(10) { i ->
                println("Job2 working $i")
                delay(1000)
            }
        }

        delay(3000)
        println("Cancelling using cancelAndJoin()...")
        job2.cancelAndJoin()

        println("Finished")
    }
}