package com.example.myapplication.SRP

import android.os.Build
import androidx.annotation.RequiresApi
import java.util.Random


class ThumbnailService(private val logger: Logger, private val notificationService: NotificationService) {



    @RequiresApi(Build.VERSION_CODES.VANILLA_ICE_CREAM)
    fun generateThumbnail(fileName:String){

        println("Generating Thumbnail for file: $fileName")
        logger.logAction("Time taken for thumbnail generation ${Random().nextInt(1,10)}",fileName)
        notificationService.sendNotification("Generated Thumbnail for: $fileName")

    }

}