package com.example.myapplication.openclose

class PushNotification:Notification {
    override fun notify(message: String) {
        println("Sending Push Notification $message")

    }
}