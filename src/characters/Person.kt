package characters
import world.Quest
import world.QuestType

fun main(){
//    val blacksmith=NPC("Кузнец Ульфрик", hasQuest=true)
//    println(blacksmith.qiveQuest())
//    blacksmith.trade()
//    val dragon=Boss ("Алдуин", 500,"Огонь", phaseCount = 4, isFinalBoss = true)
//    dragon.startPhase (phaseNumber = 2)
//    println(dragon.dropLoot())
//    dragon.takeDamage (amount = 150)
//    val enemy:GameCharacter =Enemy("Джин",80,"Магия")
//    val hero:GameCharacter =Hero ("Наруто")
//    val npc:GameCharacter =NPC("Tорговец")
//    (enemy as Enemy).takeDamage(20)
//    enemy.takeDamage(20)
//    println(enemy.name)

//    val trader = Trader("Ральф")
//
//    trader.addQuest(Quest("Собирать травы", 2, 50, "Easy", QuestType.DELIVERY))
//    trader.addQuest(Quest("Убить волков", 3, 100, "Средний", QuestType.ELIMINATION))
//    // задание 1
//    trader.addQuest(Quest("Проводить короля", 5, 150, "Сложно", QuestType.ESCORT))
//    trader.addQuest(Quest("Исследовать особняк Пиллажеров", 4, 175, "Сложно", QuestType.EXPLORE))
//    trader.addQuest(Quest("Убить Короля Слизней", 7, 200, "Сложно", QuestType.BOSSFIGHT))
//
//
//    trader.showAvailableQuests()
//
//    val selectedQuest = trader.giveQuest(1)
//    val selectedQuest1 = trader.giveQuest(2)
//    val selectedQuest2 = trader.giveQuest(3)
//    val selectedQuest3 = trader.giveQuest(4)
//    val selectedQuest4 = trader.giveQuest(5)
//    selectedQuest.describe()
//    selectedQuest.printInfo()
//
//    selectedQuest1.describe()
//    selectedQuest1.printInfo()
//
//    selectedQuest2.describe()
//    selectedQuest2.printInfo()
//
//    selectedQuest3.describe()
//    selectedQuest3.printInfo()
//
//    selectedQuest4.describe()
//    selectedQuest4.printInfo()

    val trader = Trader("Ричард")
    trader.start()

}