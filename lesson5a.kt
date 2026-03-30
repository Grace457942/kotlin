fun main(){

    val myobject=Person()
    myobject.eat()
    myobject.speak()
    myobject.yawn()

    // oop-object oriented programming.
    // oop-it allows us to structutre our code using classes and objects for better reusability

    
}
class Person{
    // state of class person
    var name="Gigi"
    var age=20

    // methods or functions to class person

    fun speak(){
        println("the person $name can speak")
    }
    fun eat(){
        println("the person $name can eat and is $age years old")
    }
    fun yawn(){
        println("the person $name can yawn")
    }


}