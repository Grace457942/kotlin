// inheritance-is where the child class inherits from the parent class
// child class-subclass,parentclass-supperclass
fun main(){
    val dogObject=Dog()

    dogObject.eat()
    dogObject.bark()
    
}
open class Animal{
    fun eat(){
        println("the animal can eat")
    }
}
class Dog:Animal(){
    fun bark(){
        println("the animal dog can bark")
    }
}