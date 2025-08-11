package com.vixhkey.learnkotline.Oops.basic

/*

Encapsulation : Data hiding and protection

Encapsulation is the process of hiding the internal details of an object from the outside world.

1. private : only accessible within the same class
2. public : accessible from anywhere
3. protected : accessible within the same class and subclasses
4. Internal : accessible within the same module

 */

 // private example
class PrivateExample{
    private val accountBalance : String = "2500";

    private  fun checkBalance(){
        println("Account Balance is $accountBalance")
    }

    fun showBalance(){
        checkBalance();
    }
}

// protected example

open class ProtectedExample{
    protected  val accountNumber: String ="8697488888"

    private val accountBalance : String = "2500";

      fun checkBalance(){
        println("Account Balance is $accountBalance")
    }

}

class BankExample : ProtectedExample(){
    fun showAccountNumber(){
        println("Account Number is $accountNumber")
    }
    fun showBalance(){
        checkBalance();
    }

}


fun main(){

//    val privateExample: PrivateExample = PrivateExample();
//    privateExample.showBalance()

//    val pro

}