package HW_1

class Student {
    var name: String = ""
    var age: Int = 0

    init {
        println("Создан студент")
    }

    fun introduce() {
        println("Меня зовут $name, мне $age лет")
    }

    fun haveBirthday() {
        age += 1
        println("$name празднует день рождения! Теперь ему $age лет")
    }
}