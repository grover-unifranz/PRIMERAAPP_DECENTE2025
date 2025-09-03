package com.example.unit1

fun main() {
    val morningNotification = 51
    val eveningNotification = 135
    printNotificationSummary(numberOfMessages = morningNotification)
    printNotificationSummary(numberOfMessages = eveningNotification)
}
fun printNotificationSummary(numberOfMessages: Int) {
    if(numberOfMessages>=100){
        println("Tienes mas de 99 ntificaciones")
    }else{
        println("Tienes $numberOfMessages notificaciones")
    }
}
/*package com.example.unit1

fun main() {

    println("Ingrese primer valor")
    var a: Int = readLine()!!.toInt()
    println("Ingrese segundo valor")
    var b: Int = readLine()!!.toInt()

    var resultadosuma:Int = suma(a, b)
    var resutadoresta:Int = resta(a, b)
    var resultadomultiplicacion:Int = multiplicar(a, b)
    println("la suma es: $resultadosuma")
    println("La resta es: $resutadoresta")
    println("La multiplicaciaon es : $resultadomultiplicacion")
}

fun suma(a: Int, b: Int):Int {
    return a + b
}

fun resta(a: Int, b: Int):Int {
    return a - b
}

fun multiplicar(a: Int, b: Int):Int {
    return a * b
}*/