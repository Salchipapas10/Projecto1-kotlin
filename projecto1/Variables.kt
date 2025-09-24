package com.example.projecto1
//esto es un comentario de una sola linea

/*
esto es un comentario
de varias
lineas
que bendicio
no me la creo
wow
 */
//Datos de tipo string

val stringEjemplo:String = "Acevedo es gay"

fun main() {
    println("Hola Mundo desde kotlin")
    val nombre = "Max"

    //variables numericas
    var edad: Int = 16 // tipo integer
    val ejemploLong:Long = 1033261578 // entero largo
    val ejemploFloat:Float =  30.5f // decimal corto
    val ejemploDouble:Double = 32145687.25411255 // decimal largo

    //Datos de tipo char
    val charEjemplo1:Char = 'e'
    val charEjemplo2:Char = '2'
    val charEjemplo3:Char = '@'

    edad = edad + ejemploFloat.toInt()

    //Datos de tipo string

    val stringEjemplo:String = "Acevedo es gay"

    //Datos tipo booleano

    val boolEjemploT:Boolean = true
    val boolEjemploF:Boolean = false
    mostrar()
}

fun mostrar () {
    println(stringEjemplo)
}