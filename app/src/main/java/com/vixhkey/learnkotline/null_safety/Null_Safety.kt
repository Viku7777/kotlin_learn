package com.vixhkey.learnkotline.null_safety

fun main(){
    var name: String? ="Vikrant";

    var name2: String?= null;

    println(name)
    println(name2?.length ?: "not found");   /// ?? is in kotlin is ?:
//    println(name!!.length);// focus is not on null pointer exception in dart ! in kotlin 11

    val  stringnumber : String ="300";
    val intNumber : Int? =  stringnumber as? Int;
    println(stringnumber)

    name2?.let {
        println("name 2 is => $it")
    }

}