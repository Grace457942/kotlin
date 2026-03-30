fun main(){
    val points=10000

    if (points>0 && points<=100){
        println("you do not qualify")
    }
    else if (points>101 && points<=400){
        println("you win a smart phone")
    }
    else if (points>401 && points<=1000){
        println("you win a laptop")
    }
    else if (points>=1000){
        println("you win a trip to canada")
    }
    else{
        println("the point input is negative")
    }

}