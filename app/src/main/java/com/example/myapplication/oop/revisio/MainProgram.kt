package com.example.myapplication.oop.revisio



fun main(){

    var standardShipping = StandardShipping(100.00,"Delhi")
    var expressShipping = ExpressShipping(200.00, "Delhi")

    var shipmentService = ShipmentService()

    shipmentService.addShipment(standardShipping)
    shipmentService.addShipment(expressShipping)

    shipmentService.displayAllshipping()
    println("Total Cost is ${shipmentService.calculate()}")
}