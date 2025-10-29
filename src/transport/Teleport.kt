package transport

class Teleport (name: String): Transport(name = name, speed = 50, capacity = 1){
    override fun describe() {
        println("Name: $name | Speed: $speed | Capacity: $capacity")
    }
    override fun move() {
        println("$name мгновенно перемещается в другое место")
    }
    override fun specialAbility() {
        println("$name нужна мана для активации, мгновенное перемещение")
    }
}