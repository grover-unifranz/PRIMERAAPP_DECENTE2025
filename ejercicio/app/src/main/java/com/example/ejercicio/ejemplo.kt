package com.example.ejercicio

fun main() {
    val morningNotification = 51
    val eveningNotification = 135
    printNotificationSummary(morningNotification)
    printNotificationSummary(eveningNotification)
}
fun printNotificationSummary(numberOfMessages: Int) {
    if(numberOfMessages >= 100){
        println ("Tienes mas de 99 mensajes")

    }else{
        println ("tienes $numberOfMessages notificaiones")
    }
}