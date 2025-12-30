package com.example.myapplication.oop.revisio

class ShipmentService {

    val shippingList = ArrayList<ShippingAbstraction>()


    fun addShipment(shippingAbstraction: ShippingAbstraction) {
        shippingList.add(shippingAbstraction)
    }

    fun calculate(): Double {
        var total = 0.0
        shippingList.forEach {
            total += it.calculateCost()
        }
        return total
    }
    fun displayAllshipping(){
        shippingList.forEach {
           it.getDetail()
        }
    }

}