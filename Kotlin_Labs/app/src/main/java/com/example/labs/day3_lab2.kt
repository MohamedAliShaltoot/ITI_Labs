package com.example.labs
import kotlin.math.PI
abstract class Shape {

    protected var dim: Double = 0.0
        set(value){
            field = value
        }
        get():Double{
            return field
        }
//    fun setDim(d: Double) {
//        dim = d
//    }
//
//    fun getDim(): Double {
//        return dim
//    }

    abstract fun calcArea(): Double
}
class Rectangle(private var width: Double, private var height: Double) : Shape() {

    fun setHeight(h: Double) {
        height = h
    }

    fun getHeight(): Double {
        return height
    }

    override fun calcArea(): Double {
        return width * height
    }
}

class Circle(private var radius: Double) : Shape() {

    override fun calcArea(): Double {
        return PI * radius * radius
    }
}
class Triangle(private var base: Double, private var height: Double) : Shape() {

    fun setHeight(h: Double) {
        height = h
    }

    fun getHeight(): Double {
        return height
    }

    override fun calcArea(): Double {
        return 0.5 * base * height
    }
}
class Picture(
    private val s1: Shape,
    private val s2: Shape,
    private val s3: Shape
) {

    fun sumAreas(): Double {
        return s1.calcArea() + s2.calcArea() + s3.calcArea()
    }
}
fun main() {
var user = XX(1)
    user.id=1
    val rect: Shape = Rectangle(4.0, 5.0)
    val circle: Shape = Circle(3.0)
    val triangle: Shape = Triangle(6.0, 4.0)

    val picture = Picture(rect, circle, triangle)

    println("Sum of areas = ${picture.sumAreas()}")
}

class XX constructor(var id:Int ){

    fun mmm(){
        id
    }

}