package com.example.labs

interface Number {
    fun getNext(): Int
    fun reset()
    fun setStart(x: Int)
}

class ByThrees : Number {

    private var start: Int = 0
    private var current: Int = 0

    override fun getNext(): Int {
        current += 3
        return current
    }

    override fun reset() {
        current = start
    }

    override fun setStart(x: Int) {
        start = x
        current = x
    }
}
fun main() {
    val numRef: Number = ByThrees()

    numRef.setStart(0)

    println("Numbers by threes:")
    for (i in 1..5) {
        println(numRef.getNext())
    }

    println("Resetting...")
    numRef.reset()

    for (i in 1..5) {
        println(numRef.getNext())
    }
}