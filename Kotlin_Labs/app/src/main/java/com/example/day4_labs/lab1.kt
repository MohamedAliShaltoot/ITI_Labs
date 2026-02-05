package com.example.day4_labs

data class Person(
    val id: Int,
    val name: String,
    val gender: String
)
fun main(){
    val person = Person(1, "Alex", "Male").apply {
        println("Person created")
    }

    val nameLength = person.let {
        it.name.length
    }
    println("Name length: $nameLength")


    person.also {
        println("Person details: $it")
    }


}