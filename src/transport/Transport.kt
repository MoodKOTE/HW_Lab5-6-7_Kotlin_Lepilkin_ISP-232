package transport

open class Transport (val name: String, val speed: Int, val capacity: Int)
{
    open fun describe(){
        println("Name: $name | Speed: $speed | Capacity: $capacity")
    }
    open fun move(){
        println("$name передвигается как-то ")
    }
    open fun specialAbility(){
        println("$name может что-то сделать")
    }
}

