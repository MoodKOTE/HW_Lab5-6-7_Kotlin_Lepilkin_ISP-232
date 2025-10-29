package transport
import transport.Transport

fun main(){
    val transports = listOf<Transport>(
        Horse("Шустрик"),
        Dragon("Крылатик"),
        Boat("Черный лебедь"),
        Teleport("Туда сюда")
    )
    for (t in transports){
        t.describe()
        t.move()
        t.specialAbility()
        println()
    }
}
