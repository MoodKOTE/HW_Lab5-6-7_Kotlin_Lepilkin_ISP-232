import characters.Enemy
import characters.Hero
import items.Item
import magic.Spell
import world.Contract
import world.Quest

fun main() {
//    val sword = Item(name = "Меч", price = 45000)
//    val potion = Item(name = "Зелье маны", price = 350)
//
//    sword.displayInfo()
//    potion.displayInfo()
//
//    val quest = Quest(title = "Охота на гоблинов", duration = 2, reward = 3400, difficulty = "легкий")
//    quest.printInfo()
//    println("Квест сложный? ${quest.isHard()}")
//    println("Золото в час: ${quest.goldPerHour()}")
//
//    val naruto = Hero(name = "Наруто", gender = "мужской", role = "Шиноби", level = 5, element = "Ветер", hp = 150, mp = 200)
//    val kakashi = Hero(name = "Какаши", gender = "мужской", role = "Шиноби", level = 15, element = "Молния", hp = 250, mp = 300)
//    val orochimaru = Enemy(name = "Орочимару", hp = 350, element = "Ветер")
//
//    naruto.showStats()
//    kakashi.showStats()
//    naruto.castSpellOn(enemy = orochimaru, spellName = "Расенган", damage = 30)
//
//    val fireWall = Spell(name = "Огненная Стена", width = 5, height = 3, symbol = "🔥")
//    fireWall.cast()
//    println("Площадь заклинания: ${fireWall.area()}")
//
//    val iceSheet = Spell(name = "Ледяной щит", size = 4, symbol = "❄️")
//    iceSheet.cast()
//
//    val contract = Contract(
//        clientName = "Торговец Грам",
//        taskDescription = "Сопровождение караванаa",
//        reward = 1500,
//        isUrgent = true
//    )
//    contract.printContractInfo()
//
//    val contract2 = Contract(clientName = "Безымянный", taskDescription = "Уничтожить крыс в подвале", reward = 100)
//    contract2.printContractInfo()

     //задание 1
//    val sword1 = HW_1.Weapon()
//    sword1.name = "Экскалибур"
//    sword1.showInfo()
//    sword1.use()
//    sword1.upgrade(5)
//    sword1.showInfo()

     //задание 2-3
//    val student1 = HW_1.Student()
//    student1.name = "Иван"
//    student1.age = 19
//
//    val student2 = HW_1.Student()
//    student2.name = "Денис"
//    student2.age = 20
//
//    val group = HW_1.Group()
//    group.groupName = "ИСП-232"
//    group.addStudent(student1)
//    group.addStudent(student2)
//
//    group.listStudents()
//    group.celebrateBirthdays()
//    group.listStudents()

     //задание 4
//    val calculator = HW_1.GeometryCalculator()
//
//    println("ПРЯМОУГОЛЬНИКИ ==")
//    calculator.rectangleInfo(4, 5)
//    calculator.rectangleInfo(3, 6)
//
//    println("== ОКРУЖНОСТИ ==")
//    calculator.circleInfo(5)
//    calculator.circleInfo(10)
//
//    println("== ТРЕУГОЛЬНИКИ ==")
//    calculator.triangleInfo(3, 4, 5)
//    calculator.triangleInfo(5, 5, 5)
//    calculator.triangleInfo(2, 3, 4)

     //задание 1.1
//    val item1 = Item1("Sword", "weapon", 100)
//    val item2 = Item1("Iron Helmet", "Armor")
//    item1.printInfo()
//    item2.printInfo()

    // задание 2.1
//    val safeZone = Location("Стартовая зона", "Низкий", 1)
//    val dungeon = Location("Подземелье дракона", "Высокий", 15)
//    println("${dungeon.name} опасная: ${dungeon.isDangerous()}")
//    println("${safeZone.name} опасная: ${safeZone.isDangerous()}")

    // задание 3.1
//    val hero = Hero("Мерлин", "мужской", "Маг", 3, "Огонь", 100, 50)
//
//    val smallSpell = Spell("Огненный шар", 3, 3, "🔥")
//    val bigSpell = Spell("Мощное заклинание ледяного стена", 6, 6, "❄️")
//
//    println("Может ли герой применить ${smallSpell.name}: ${hero.canCast(smallSpell)}")
//    println("Может ли герой применить ${bigSpell.name}: ${hero.canCast(bigSpell)}")
//
//    println("Проверка условий для ${smallSpell.name}:")
//    println("Длина имени (${smallSpell.name.length}) <= уровень героя × 2 (${hero.level * 2}): ${smallSpell.name.length <= hero.level * 2}")
//    println("Ширина (${smallSpell.width}) <= 5: ${smallSpell.width <= 5}")
//    println("Высота (${smallSpell.height}) <= 5: ${smallSpell.height <= 5}")

    // задание 4.1
//    val weakEnemy = Enemy("Гоблин", 30, "Земля", 1)
//    println("Сила ${weakEnemy.name}: ${weakEnemy.calculatePower()}")
//    println("${weakEnemy.name}: здоровье (${weakEnemy.hp}) × агрессия (${weakEnemy.aggressionLevel}) = ${weakEnemy.calculatePower()}")
}
