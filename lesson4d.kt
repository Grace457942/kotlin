fun main(){
    add(50,50)
    subtraction(50,30)
    multiplication(200,50)
    division(50,5)
    moduls(5,100)


}
fun add(num1:Int,num2:Int){
    val addition=num1+num2
    println("the sum is $addition")
}
fun subtraction(num1:Int,num2:Int){
    val subtraction=num1-num2
    println("the subtraction is $subtraction")
}
fun multiplication(num1:Int,num2:Int){
    val multiplication=num1*num2
    println("the multiplication is $multiplication")
}
fun division(num1:Int,num2:Int){
    val division=num1/num2
    println("the division is $division")
}
fun moduls(num1:Int,num2:Int){
    val moduls=num1%num2
    println("the moduls is $moduls")
}