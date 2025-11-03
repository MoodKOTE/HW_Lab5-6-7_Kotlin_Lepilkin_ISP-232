package characters
import world.Quest
import world.QuestType

class Trader (
    val name: String,
    private val quests: MutableList<Quest> = mutableListOf()
) {
    fun showAvailableQuests() {
        println("Доступные квесты от $name:")
        quests.forEachIndexed { index, quest ->
            println("${index + 1}. ${quest.title} (${quest.questType.description}) - Награда: ${quest.reward} золота")
        }
    }

    fun giveQuest(index: Int): Quest {
        return quests[index - 1]
    }

    fun addQuest(quest: Quest) {
        quests.add(quest)
        println("Квест '${quest.title}' добавлен в список $name.")
    }

    fun removeQuest(index: Int) {
        if (index in 1..quests.size) {
            val removed = quests.removeAt(index - 1)
            println("Квест '${removed.title}' удален.")
        } else {
            println("Неверный номер квеста.")
        }
    }


    fun start() {
        while (true) {
            println("\nВыберите действие:")
            println("1 - Добавить квест")
            println("2 - Показать все квесты")
            println("3 - Взять квест (удалить из списка)")
            println("0 - Выйти")
            print("Ваш выбор: ")

            when (readln().toIntOrNull()) {
                1 -> addQuestFromInput()
                2 -> showAvailableQuests()
                3 -> takeQuest()
                0 -> {
                    println("Выход из программы.")
                    return
                }

                else -> println("Неверный ввод, попробуйте снова.")
            }
        }
    }

    private fun addQuestFromInput() {
        print("Введите название квеста: ")
        val title = readln()

        print("Введите длительность (часы): ")
        val duration = readln().toIntOrNull() ?: 0

        print("Введите награду (золото): ")
        val reward = readln().toIntOrNull() ?: 0

        print("Введите сложность: ")
        val difficulty = readln() // Оставляем как строку

        print("Введите тип квеста (DELIVERY, ELIMINATION, ESCORT, EXPLORE, BOSSFIGHT): ")
        val type = try {
            QuestType.valueOf(readln().uppercase())
        } catch (e: IllegalArgumentException) {
            println("Неверный тип, установлен значение по умолчанию: EXPLORE")
            QuestType.EXPLORE
        }

        val quest = Quest(title, duration, reward, difficulty, type)
        addQuest(quest)
    }

    private fun takeQuest() {
        if (quests.isEmpty()) {
            println("Нет доступных квестов для удаления.")
            return
        }

        print("Введите номер квеста для удаления: ")
        val index = readln().toIntOrNull()
        if (index != null) {
            removeQuest(index)
        } else {
            println("Неверный номер квеста.")
        }
    }

}