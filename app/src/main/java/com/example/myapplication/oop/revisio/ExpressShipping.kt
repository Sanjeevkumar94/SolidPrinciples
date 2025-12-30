package com.example.myapplication.oop.revisio

class ExpressShipping(var weight: Double, var destination: String):ShippingAbstraction {
    override fun calculateCost(): Double  = weight *2


    override fun getDetail() {
        println("Standard Shipping to $destination : $weight kg")
    }
}