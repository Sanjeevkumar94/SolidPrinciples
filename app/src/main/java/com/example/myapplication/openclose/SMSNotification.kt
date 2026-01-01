package com.example.myapplication.openclose

class SMSNotification : Notification {
    override fun notify(message: String) {
        println("Sending SMS Notification $message")

    }
}