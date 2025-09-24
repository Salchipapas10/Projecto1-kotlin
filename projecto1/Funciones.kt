package com.example.projecto1

var saldoActual:Double = 500.0
var whl = 1
public fun main () {
    println("----- BIENVENIDO AL CAJERO ARNALDISTA -----")
    println("Ingrese su nombre: ")
    val nombre:String = readLine().toString()
    while (whl == 1){


        println("Bienvenido $nombre")

        menu()
        val opcion:Int = readLine()!!.toInt()
        if (opcion == 1){
            depositarDinero()
        }else if (opcion == 2){
            retirarDinero()
        }else if (opcion == 3){
            consultarSaldo()
        }else if (opcion == 4){
            salir()
        }
        println("------------------------")
    }

}

fun menu() {
    println("seleccione la operacion que desea hacer: ")
    println("1.Depositar Dinero")
    println("2.Retirar dinero")
    println("3.Consultar saldo")
    println("4.Salir")
    println("Numero de operacion: ")

}

fun depositarDinero() {
    println("Se ha ingresado a depositar, cuanto desea depositar: ")
    var valorD:Double = readLine()!!.toDouble()
    saldoActual = saldoActual + valorD
    println("Se han depositado: $valorD")
    println("Su nuevo saldo es: $saldoActual")
}

fun retirarDinero(){
    println("Se ha ingresado a retirar, cuanto desea retirar: ")
    val valorR:Double = readLine()!!.toDouble()
    saldoActual = saldoActual - valorR
    println("Se han retirado: $valorR")
    println("Su nuevo saldo es: $saldoActual")
}

fun consultarSaldo (){
    println("Su saldo actual es: $saldoActual")
}

fun salir(){
    println("Saliendo del sistema...")
    whl = 0
}