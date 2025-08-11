package com.vixhkey.learnkotline.conditions

fun main(){
    val a : Int= 20
    val b : Int = 30

    if(a >b){
//        println(a);
    }else{
//        println(b);
    }

    val c=  if(a>b) a else b;
//    println(c)


    // switch case

    val week = readln().toInt();

    when(week){
        1 -> println("Sunday")
        2 -> println("Monday")
        3 -> println("tuesday")
        4 -> println("wednesday")
        5 -> println("thursday")
        6 -> println("friday")
        7 -> println("Saturday")
        else -> println("Invalid day")
    }



}