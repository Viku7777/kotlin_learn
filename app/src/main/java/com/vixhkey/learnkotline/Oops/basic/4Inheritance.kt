package com.vixhkey.learnkotline.Oops.basic


   // Inheritance : Reusing properties and behaviours

open class GrandFather {
    val Balance: String = "50000";
}
open class Father : GrandFather(){
    val Salary: String = "25000";
    val totalBalance = Balance.toInt() + Salary.toInt()

}

class Son: Father(){
    val myBalance: String = "45000";

    val GrandFatherBalance= Balance
    val FatherBalance = Salary
    val total = totalBalance + myBalance.toInt()
}


fun main(){

    val son: Son = Son()
    println(son.total)
    println(son.GrandFatherBalance)
    println(son.FatherBalance)
    println(son.Balance)

}