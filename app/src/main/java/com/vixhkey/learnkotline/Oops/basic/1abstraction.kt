package com.vixhkey.learnkotline.Oops.basic

/*
Abstraction ( Hiding Implementation Details)

Abstraction is the process of hiding the implementation details and showing only the functionality to the user.

 */


abstract  class Vehicle {

    abstract fun StartCar() // here we hiding implementation details

    fun StopCar () : Unit{
        println("Car Stopped") //
    }

}

class Car : Vehicle(){

    override  fun StartCar(){
        println("Car Start Car") // here we implementation details
    }
}


fun main(){

    val car: Car = Car()
    car.StartCar() // override function
    car.StopCar() // inherited function
}

