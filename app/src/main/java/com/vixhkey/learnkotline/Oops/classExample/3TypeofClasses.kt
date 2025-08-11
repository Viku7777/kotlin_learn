package com.vixhkey.learnkotline.Oops.classExample


// data type example
data class StudentData(val name: String, val age: Int)


// enum example

enum class Weeks {
    SUNDAY, MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY
}


// sealed class example, sealed like enum but when have many more features

sealed class Gender {
    class Male(val weight: Int, val height: Int) : Gender()
    class FeMale(val weight: Int, val height: Int) : Gender()
}

// abstract class example

abstract class Animale {
    abstract fun MakeSound()
}

class Dog: Animale(){
    override fun MakeSound(){
        println("Bhau - Bhau")
    }
}

class Cat : Animale(){
    override fun MakeSound(){
        println("Miyau - Miyau")
    }
}
fun checkISMaleOrFemale(gender: Gender) {
    if (gender is Gender.Male) {
        println("Gender is Male and weight is ${gender.weight} and height is ${gender.height}")

    } else if (gender is Gender.FeMale) {
        println("Gender is Female and weight is ${gender.weight} and height is ${gender.height}")

    } else {
        println("Gender is Unknown")
    }
}


// object or singleton class example
object  Database{
    fun connectWithDB(){
        println("Database Connected")
    }
}

fun main() {
    // data type example

    val st1: StudentData = StudentData("Vikrant", 24)
    val st2: StudentData = StudentData("Rohit", 26)
    val st3: StudentData = st1.copy(age = 25)

//    println(st1.equals(st3 ))

    // enum example

    val todayWeek: Weeks = Weeks.SUNDAY
//    println("Today Week Is ==>$todayWeek")

// sealed class example,

    val data1 = Gender.Male(25, 170)
    val data2 = Gender.FeMale(25, 170)

//    checkISMaleOrFemale(data1)

    // abstract class example


    val dog: Animale= Dog()
    val cat: Animale = Cat()
    dog.MakeSound()
    cat.MakeSound()

    // object or singleton class example

    Database.connectWithDB()
}


