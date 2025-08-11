package com.vixhkey.learnkotline.Oops.Interface

 // Class With Signle Interface
//
//fun main(){
//
//    val cat: Animal = Cat()
//    val dog: Animal = Dog()
//    println(cat.makeSound())
//    println(dog.makeSound())
//}
//
//interface Animal{
//   fun makeSound()
//}
//
//class Cat: Animal{
//    override fun makeSound() {
//        println("Miyao")
//    }
//}
//
//
//class Dog: Animal{
//    override fun makeSound() {
//        println("Bhau - Bhau")
//    }
//}


// class with multiple Interfaces
//
//interface Engine{
//    fun Start(){
//        println("Engine Started")
//    }
//}
//interface  Wheel{
//    fun roll(){
//        println("Wheels are rolling")
//    }
//}
//
//class Car : Engine,Wheel {
//
//}
//
//fun main(){
//    val car: Car = Car ()
//    car.Start()
//    car.roll()
//
//}

// Handle complex Interfaces

interface A{
    fun doSomething(){
        println("A")
    }
}


interface B{
    fun doSomething(){
        println("B")
    }
}


class C: A,B{
    override fun doSomething() {
        super<A>.doSomething()
    }
}

fun main(){

    val c: C = C()
    c.doSomething()

}