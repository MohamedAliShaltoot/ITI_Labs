package com.example.labs
fun main() {

    val person = Person("Mohamed Ali")

    val address = Person.Address(
        streetName = "Main Street",
        city = "Meet Ghamer",
        building = Building.VILLA
    )

    person.address = address

    println("Name: ${person.name}")
    println("Street: ${person.address?.streetName}")
    println("City: ${person.address?.city}")
    println("Building: ${person.address?.building}")
}


class Person(
    var name: String
) {

    var address: Address? = null


    class Address(
        var streetName: String,
        var city: String,
        var building: Building
    )
}

enum class Building {
    VILLA,
    APARTMENT
}
