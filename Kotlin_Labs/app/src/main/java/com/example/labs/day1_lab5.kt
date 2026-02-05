package com.example.labs


fun main(){

    var firstName :String?
    var lastName :String?
    val msg1 :String="Enter first name: "
    val msg2 :String="Enter last name: "
    do{
        print(msg1)
        firstName = readLine()
    }while (firstName.isNullOrBlank() ||  firstName.all { it.isDigit() })
    do{
        print(msg2)
        lastName = readLine()
    }while (lastName.isNullOrBlank() ||  lastName.all { it.isDigit() })
    fullName(firstName,lastName)
}
fun fullName(firstName:String,lastName:String){
    print("Full name is $firstName $lastName")
}
