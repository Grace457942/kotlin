fun main(){
var myobject=Square()
myobject.area()
myobject.add()
}
class Square{
    var length=5
    var width=5


    fun area(){
        val area=length*width
        println("the area is $area")
    }

     fun add(){
        var perimeter=2*(length+width)
        println("the perimeter is $perimeter")
    }
}


