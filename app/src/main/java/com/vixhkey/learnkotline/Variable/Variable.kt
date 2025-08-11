package com.vixhkey.learnkotline.Variable

fun main(){

    // val or var
    val name : String = "Vikrant"; // immutable
    var age : Int = 23; // mutable
    val address ="Hisar"
    age = 25;
//    println("my name is $name and age is $age and from $address");

    // late

    lateinit var phoneNumber: String;


    // numeric data type

    val intvalue:Int = 20; // for store short values //32 bit
    val longVale:Long = 2000L; // for store long values // 64 bit

    val float : Float = 2.56345f; // 32 bit
    val doubleValue : Double = 2.5; // 64 bit

    // character type

    val charval : Char = 'A'; // only store a single value
    val stringValue : String = "ABC"; // long value

    // bool value

    val bool: Boolean = false;
    val isIamGood : Boolean = true;

  // Array

    val names: Array<Int> = arrayOf(1,2,3,4); // only accept integer value
    var data = arrayOf(1,"S",1.2f) // store any type of data

//    var firstvalue: String = "Enter First Value ${readln()}";
//    var secondValue: String = readln();

//    val num1= firstvalue.toInt();
//    val num2= secondValue.toInt();
//    println(num1+num2);

    // collection

    val fruits = mutableListOf<String>("Apple","Banana");
    fruits.add("Mango");
    fruits.remove("Apple");
    println(fruits);


    val mapExample = mutableMapOf("name" to "Vikrant","age" to 24 , "Phone Number" to "1234567890");
    mapExample.remove("age")
    println(mapExample.getValue("name "));




}

