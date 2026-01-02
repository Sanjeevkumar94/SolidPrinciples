package com.example.myapplication.interfacesegrgation

class Human:Eatable,Worker {
    override fun eat() {
        println("Eat")
    }

    override fun work() {
       println("Work")
    }
}