package com.example.app_unifranz

fun main() {
    val a: Int = 30
    val b: Int = 65

    val resultadosuma: Int = suma(a, b)
    val resultadoresta: Int = resta(a, b)
    val resultadomulti: Int = multiplicar(a, b)
    println("La suma es $resultadosuma")
    println("La resta es $resultadoresta")
    println("La multiplicacion es $resultadomulti")
}

fun suma(a: Int, b: Int): Int {
    return a + b
}

fun resta(a: Int, b: Int): Int {
    return a - b
}

fun multiplicar(a: Int, b: Int): Int {
    return a * b
}