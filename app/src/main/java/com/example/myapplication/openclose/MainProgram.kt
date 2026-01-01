package com.example.myapplication.openclose

fun main(){
    pushClick()
    smsClick()
}

fun pushClick(){
    val notificationService = NotificationService(PushNotification())
    notificationService.sendMessage("Clicked on push")
}

fun smsClick(){
    val notificationService = NotificationService(SMSNotification())
    notificationService.sendMessage("Clicked on SMS")
}