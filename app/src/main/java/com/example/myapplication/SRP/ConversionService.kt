package com.example.myapplication.SRP

import android.os.Build
import androidx.annotation.RequiresApi
import java.util.Random

class ConversionService(private val logger: Logger,private val notificationService: NotificationService) {

    @RequiresApi(Build.VERSION_CODES.VANILLA_ICE_CREAM)
    fun convertToPdf(fileName:String){
        println("Converting $fileName to PDF")
        logger.logAction("Time taken for Converting pdf ${Random().nextInt(1,10)}",fileName)
       notificationService.sendNotification("Converting to pdf: $fileName")

    }


}