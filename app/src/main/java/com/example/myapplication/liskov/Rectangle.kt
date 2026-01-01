package com.example.myapplication.liskov

class Rectangle( private val width:Int, private val height:Int):Shape {
    override fun area(): Int = width*height
}