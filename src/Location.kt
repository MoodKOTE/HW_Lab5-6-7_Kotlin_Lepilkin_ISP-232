class Location(
    val name: String ,
    val dangerLevel: String ,
    val requiredLevel: Int
) {
    fun isDangerous(): Boolean {
        return dangerLevel == "Высокий"
    }
}