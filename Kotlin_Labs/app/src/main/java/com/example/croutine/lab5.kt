package com.example.croutine

import kotlinx.coroutines.*
/*
Create a coroutine that outputs 1 to 10 using async and launch
builders. Use the delay function.
 */
fun main() {
    runBlocking {
        val job = launch {
            val asyncJob = async {
                for (i in 1..10) {
                    delay(500)
                    i
                }
            }
            for (i in 1..10) {
                delay(500)
                println(i)
            }

            asyncJob.await()
        }

        job.join()
    }
}
