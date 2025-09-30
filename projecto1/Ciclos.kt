package com.example.projecto1

//Ejercicios con ciclos for y while
fun main () {
    println("Mensajito contando del 1 al 5")
    for (i in 1..5){
        println("Numero: $i")
    }

    println("Contando del 5 al 1")
    for (i in 5 downTo 1){
        println("Numero: $i")
    }

    println("\nNumeros pares del 2 al 10:")
    for (i in 2..10 step 2){
        println("Numero par: $i")
    }

    val estudiantes = listOf("Olivares","Jhonny Sins","Chico PENEEE","Jp","Gargajpo Cronico")
    println("\nLista de estudiantes: ")
    for (estudiante in estudiantes){
        println("Nombre: $estudiante")
    }

    println("\nEstudiantes con numero")
    for((indice, estudiante) in estudiantes.withIndex()){
        println("${indice + 1}. $estudiante")
    }

    //Ciclo while y do while

    var contador = 0
    println("\nBucle while: ")
    while (contador < 3){
        println("Iteracion: ${contador + 1}")
        contador++
    }

    var numero = 0
    println("\nBucle do while: ")
    do {
        println("\nNúmero Actual = $numero")
        numero++
    } while (numero < 3)

}