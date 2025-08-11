

// polymorphism : same function with different behaviour

// kotlin support two type of polymorphism

// 1. compile-time (Method overloading) same function but different parameters

class Calculation{
    fun add(a: Int, b: Int){
        println("Sum is ${a+b}")
    }

    fun add(a: Int, b: Int, c: Int){
        println("Sum is ${a+b+c}")
    }

    fun add(a: Double, b: Double){
        println("Sum is ${a+b}")
    }

}




// 2. run-time (Method overriding) same function but different implementation


open class Animal{
  open  fun makeSound(){
        println("No Sound")
    }
}

 class Dog : Animal(){
   override fun makeSound(){
   println("Bhau - Bhau")
   }
}


class Cat : Animal(){
    override fun makeSound(){
        println("Meowing")
    }
}

fun main(){
    var calculation: Calculation = Calculation()
    println(calculation.add(10,20))
    println(calculation.add(10,20,30))
println(calculation.add(20.5,30.0))

    val dog: Animal = Dog()
    val cat: Animal = Cat()
    dog.makeSound()
    cat.makeSound()


}

