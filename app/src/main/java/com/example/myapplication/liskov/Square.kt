package com.example.myapplication.liskov

class Square( private val side:Int):Shape {
    override fun area(): Int  = side*side
}