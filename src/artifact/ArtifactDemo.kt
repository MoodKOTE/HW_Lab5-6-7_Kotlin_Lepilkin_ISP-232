package artifact

fun main(){
    val magicItems = listOf<MagicItem>(
        Weapon("Bow", 10, "COMMON", "fire", true ),
        Potion("Speed", 5, "RARE", 30, false ),
        Relic("Bear", 15, "EPIC", "Эльфийское", 5 )
    )

    for (th in magicItems){
        th.describe()
        th.use()
        println()
    }
}