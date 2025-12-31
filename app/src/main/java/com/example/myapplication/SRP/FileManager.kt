package com.example.myapplication.SRP

class FileManager(private val logger: Logger, private  val notificationService: NotificationService) {

    var files=ArrayList<String>()


    fun openFile(fileName:String){
        if(files.contains(fileName)){
             logger.logAction("Opening File:",fileName)
           notificationService.sendNotification("Push Opening File: $fileName")
        }else{
          notificationService.sendNotification("File not found $fileName")

        }
    }


    fun saveFile(fileName: String){
        files.add(fileName)
        logger.logAction("Saving File:",fileName)
        notificationService.sendNotification("Saved File $fileName")

    }
}