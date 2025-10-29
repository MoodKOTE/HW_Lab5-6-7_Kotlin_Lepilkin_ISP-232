package transport

class Boat (name: String): Transport(name = name, speed = 15, capacity = 4){
    override fun describe() {
        println("Name: $name | Speed: $speed | Capacity: $capacity")
    }
    override fun move() {
        println("$name плывёт по воде")
    }
    override fun specialAbility() {
        println("$name может перевозить группу по рекам и озёрам")
    }
}