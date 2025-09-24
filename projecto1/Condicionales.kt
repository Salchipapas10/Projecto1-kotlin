package com.example.projecto1
//hacer una aplicacion que capture el porcentage ( como valor entero) de desempeño de un
// estudiante en una asignatura determinada.Indicando la nota en la escala de valoracion
// nacional u entendiendo un juicio de aprobacion o no de la asignatura
fun main(){
    println("Bienvenido al saga 123 jajaja tralalero tralala")
    println("Ingrese su materia: ")
    val materia:String = readLine().toString()
    println("Ingrese el porcentaje de su nota en $materia: ")
    val percent:Int = readLine()!!.toInt()

    if (percent > 100){
        println("Upps superaste el limite")
        println("Ten tu virus sapaaaaa....")
        var const:Float = 0.0F
        while(const<100000) {
            println("Sos gayyyyy")
            const = const + 0.5F
        }
    }else if (percent < 70){
        println("Desempeño bajo en lengua")
        println("Reprobaste")
    }else if (percent <= 79 && percent >= 70){
        println("Aprobado")
        println("Desempeño Basíco")
    }else if (percent <= 89 && percent >= 80){
        println("Aprobado")
        println("Desempeño Alto")
    }else if (percent >= 90){
        println("Aprobado")
        println("Desempeño Superior")

    }

    //Vamos a hacer lo mismo pero con whemn

    when(percent){
        100 -> println("Perfecto felicidades")
        in 90..99 -> println("El desempeño es superior")
        in 80..89 -> println("El desempeño es alto")
        in 70..79 -> println("El desempeño es basico")
        in 0..69 -> {
            println("El desempeño es bajo")
            println("Debe repetir por sapa")
        }
        else -> println("eroor en el porcentaje")
    }


}
