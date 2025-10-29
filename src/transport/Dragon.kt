package transport

class Dragon (name: String): Transport(name = name, speed = 25, capacity = 3){
    override fun describe() {
        println("Name: $name | Speed: $speed | Capacity: $capacity")
    }
    override fun move() {
        println("$name летит высоко над землёй")
    }
    override fun specialAbility() {
        println("$name дышит огнём и перевозит героя по воздуху")
    }
}
