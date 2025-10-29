package artifact

class Potion(name: String, power: Int, rarity: String, val effectDuration: Int, val isConsumable: Boolean): MagicItem(name, power, rarity)
{
    override fun describe(){
        println("Name: $name | Power: $power | Rarity: $rarity | Длительность: $effectDuration сек")
    }
    override fun use(){
        if (isConsumable){
            println("$name многоразовое зелье")
        }
        else{
            println("$name одноразовое зелье")
        }

    }

}