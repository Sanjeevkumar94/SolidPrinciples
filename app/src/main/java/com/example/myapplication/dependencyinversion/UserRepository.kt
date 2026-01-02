package com.example.myapplication.dependencyinversion

import android.provider.ContactsContract.Data

class UserRepository(private val dataBase: DataBase) {
    fun saveUser(userName: String) {
        dataBase.saveDb(userName)
    }

}

class MongoDB:DataBase{
    override fun saveDb(userName: String) {
        println("Save db in MongoDB $userName")

    }

}

class MySql:DataBase {
    override fun saveDb(userName: String) {
        println("Save db in mysql $userName")
    }
}


interface DataBase{
    fun saveDb(userName:String)
}


fun main(){
    val myySql:DataBase = MySql()
    UserRepository(myySql).saveUser("Sanjeev")
    UserRepository(MongoDB()).saveUser("Kumar")
}