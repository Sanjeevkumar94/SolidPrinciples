package com.example.myapplication.oop.revisio

class StandardShipping(var weight: Double, var destination: String):ShippingAbstraction {

    override fun calculateCost(): Double  = weight *1

    override fun getDetail() {
        println("Standard Shipping to $destination : $weight kg")
    }

}