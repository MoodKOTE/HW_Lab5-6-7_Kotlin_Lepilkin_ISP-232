class Item1(
    val name: String,
    val type: String,
    val value: Int
) {
    // Вторичный конструктор, принимающий только name и type
    constructor(name: String, type: String) : this(name, type, 0)

    fun printInfo() {
        println("Предмет: $name")
        println("Тип: $type")
        println("Стоимость: $value")
    }
}