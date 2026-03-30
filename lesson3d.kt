// array

fun main(){
    var planets=arrayOf("mecury","venus","earth","mars","jupiter","sartun","uranus","neptune")
    println(planets[0])
    println(planets.joinToString())
    for (planets in planets){
        println(planets)
    }
    var cars=arrayOf("mazda","honda","tesla","audi","toyota","v8","lambo")
    println(cars.joinToString())
    for (cars in cars){
        println(cars)

    }
    
}