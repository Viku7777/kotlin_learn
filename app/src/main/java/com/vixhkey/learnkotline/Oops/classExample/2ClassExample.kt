package com.vixhkey.learnkotline.Oops.classExample


// 1. Primary constructor
class classExample(val name: String) {
    fun display() {
        println("Hey my name is ==> $name")
    }
}


// 2. Secondary constructor
class class2Example {
    var name: String
    constructor(name: String){
        this.name = name
    }


    fun display() {
        println("Hey my name is ==> $name")
    }
}

// 3. Init class

class class3Example(val name: String) {
  init {
      println("Hey my name is ==> $name")

  }
}



fun main() {
    // 1. Primary constructor
    var firstClass: classExample = classExample(name = "Vikrant")
    firstClass.display()
// 2. Secondary constructor

    var secondClass: class2Example = class2Example(name = "Vikrant Jain")
    secondClass.display()

// 3. Init class

    var thirdClass: class3Example  = class3Example(name = "Vikrant Jain Umra")


}