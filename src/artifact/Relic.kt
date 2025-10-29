package artifact

class Relic(name: String, power: Int, rarity: String, val origin: String, val charges: Int): MagicItem(name, power, rarity)
{
    override fun describe(){
        println("Name: $name | Power: $power | Rarity: $rarity | Rarity: $rarity | Origin: $origin")
    }
    override fun use(){
        println("$name использован. Оставшиеся использования: ${charges - 1} ")
    }

}