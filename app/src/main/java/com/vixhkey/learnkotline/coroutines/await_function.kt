package com.vixhkey.learnkotline.coroutines

import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

suspend fun first() : String{
    delay(timeMillis = 4000)
    return ("First is calling")
}

suspend fun second()  : String{
    delay(timeMillis = 1000)
    return ("Second is calling")
}
suspend fun third()  : String{
    delay(timeMillis = 2000)
    return ("Third is calling")
}

//this is like async await
fun main() = runBlocking {
    launch {// this step is skiped and call after 1 second
       delay(timeMillis = 1000L)
       println("Called")
    }

println("Start   ")
    var first = first();
    println(first)


        var second = second();
        println(second)

    var third = third();
    println(third)

}

