package com.example.myapplication.openclose

class NotificationService(private val notification: Notification) {

    fun sendMessage(message:String){
        notification.notify(message)
    }

}