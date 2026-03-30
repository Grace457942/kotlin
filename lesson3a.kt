// for loop-it excecutes a block of code a given number of times
fun main(){
    for (number in 1..10){
        println(number)
    }
    println(".....")
    for (counter in 20..30){
        println("the counter is $counter")
    }
    println(".....")
    // step
    for (number in 1..10 step 2){
        println(number)
    }
    println(".....")
    for(numbers in 50..100 step 5){
        println(numbers)
    }
    println9("...")
    // To print down to up
    for(i in 10 downTo 1){
        println(i)
    }


}