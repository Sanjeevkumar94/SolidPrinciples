package com.example.myapplication.SRP

import android.os.Build
import androidx.annotation.RequiresApi

@RequiresApi(Build.VERSION_CODES.VANILLA_ICE_CREAM)
fun main() {

    val  fileName = "kotlin.kt"
    val logger: Logger by lazy {
        Logger()
    }

    val notificationService: NotificationService by lazy {
        NotificationService()
    }

    val fileManager: FileManager by lazy {
        FileManager(logger, notificationService)
    }

    val conversionService :ConversionService by lazy {
        ConversionService(logger,notificationService)
    }

    val thumbnailService: ThumbnailService by lazy {
        ThumbnailService(logger,notificationService)
    }


    fileManager.saveFile(fileName)
    fileManager.openFile(fileName)

    conversionService.convertToPdf(fileName)
    thumbnailService.generateThumbnail(fileName)





}