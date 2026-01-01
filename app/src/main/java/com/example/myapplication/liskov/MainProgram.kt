package com.example.myapplication.liskov

fun main(){

    val shapeRectangle:Shape = Rectangle(10,10)
    val shapeSquare:Shape = Square(5)

    println(shapeSquare.area())
    println(shapeRectangle.area())
}