import com.vixhkey.learnkotline.Greeting

//package com.vixhkey.learnkotline.Function
//
//// function is a block of code that performs a specific task. function are reusable
//// and can be called multiple times.
//
//fun main(){
//      greet(name = "Vikrant Jain")
//    greet2() ;
//    greet3(name = "Vikrant Jain")
//    println(addFunction(5,6))
//    println(minus(30,10))
//
//    printData("Hey this is Generic type function")
//    printData(1.2 )
//
//    var lambdaValue: Int = lambdaFunction(30,50);
//    println(lambdaValue);
//
//val highOrderValue : Int =     highOrderFunctionExample({a,b-> a+b});
//
//    println(highOrderValue )
//
//
//}
//
//
//// use define function
//// required parameter
//fun greet( name: String){
//    println(name)
//}
//
//// optional parameter
//fun greet2( name: String = "Vikrant",){
//println(name)
//}
//
//// unit return type , a function that does not return any value is known as unit function means void
//fun greet3(name: String): Unit{
//    println(name)
//}
//
//fun addFunction(a:Int,b:Int): Int{
//    return a+b;
//}
//
//// single Expression function
//fun minus(a:Int, b: Int) = a-b;
//
//// Generic function ( A function that can work with different data types is known as generic function)
//
//fun<T> printData(a:T){
//   println(a);
//
//}
//
//
//// lambda function
//
//val lambdaFunction: (Int, Int) -> Int = {a,b-> a+b};
//
//// high order function
//
//// function ke ander function
//fun highOrderFunctionExample(function: (Int,Int)-> Int) : Int{
//   return function(2,5);
//}


fun main(){
    Greeting()
    Greeting2("VIkrant")
    Greeting3()
    printData("Generic Example")
    val valueLambda = lambdaFunction(20,40)
    println("Lambda Example ==> $valueLambda")
    println("Single Expression ==> ${addSingleExpression(20,40)}")
    println("High order Function ==> ${calculationFunction(20,40,{a,b -> a+b })}")

}
// Simple function

fun Greeting(){
    println("Simple Function --> VIkrant")
}

// required parameter

fun Greeting2(name: String){
    println("Required Parameter --> $name")
}

// optional paramenter

fun Greeting3(name: String="Vikrant"){
    println("Optional Parameter --> $name");
}

// Generic function

fun<T> printData(data:T){
    println("Generic Function ==> $data");
}

val lambdaFunction : (Int,Int)->Int = {a,b -> a+b};

fun addSingleExpression(a:Int,b:Int ) = a+b;
// high order function

fun calculationFunction(a:Int,b:Int, calculationFunction:(Int,Int)->Int    ):Int{
    return  calculationFunction(a,b);

}

