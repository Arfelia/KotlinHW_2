import kotlin.random.Random

fun main() {
    println("Игра Угадай число")

    do {
        val difficulty = chooseDifficulty()
        val (rangeEnd, maxAttempts) = getGameSettings(difficulty)

        val secretNumber = Random.nextInt(0, rangeEnd + 1)
        var attemptsLeft = maxAttempts
        var guessedCorrectly = false

        println("Загаданное число от 0 до $rangeEnd. У вас $maxAttempts попыток.")

        while (attemptsLeft > 0) {
            print("Попробуте угадать: ")
            val guess = readln().toIntOrNull()

            if (guess == null || guess < 0 || guess > rangeEnd) {
                println("Введите число от 0 до $rangeEnd.")
                continue
            }

            if (guess == secretNumber) {
                println("Поздравляю! Вы угадали число.")
                guessedCorrectly = true
                break
            } else {
                val hint = if (guess < secretNumber) "больше" else "меньше"
                println("Неправильно. Загаданное число $hint.")
                attemptsLeft--
                println("Осталось попыток: $attemptsLeft")
            }
        }

        if (!guessedCorrectly) {
            println("Вы проиграли. Загаданное число было: $secretNumber")
        }

        println("Повторить игру еще раз? 1 - да / 0 - нет")
    } while (readln() == "1")

    println("Спасибо за игру!")
}

fun chooseDifficulty(): Int {
    println("Выберите уровень сложности:")
    println("1 - Легкий (0-10, 3 попытки)")
    println("2 - Средний (0-100, 5 попыток)")
    println("3 - Сложный (0-100, 7 попыток)")
    println("4 - Свой уровень")

    while (true) {
        print("Ваш выбор: ")
        when (val input = readln()) {
            "1", "2", "3", "4" -> return input.toInt()
            else -> println("Введите число от 1 до 4.")
        }
    }
}

fun getGameSettings(difficulty: Int): Pair<Int, Int> {
    return when (difficulty) {
        1 -> Pair(10, 3)
        2 -> Pair(100, 5)
        3 -> Pair(100, 7)
        4 -> {
            print("Введите максимальное число: ")
            val max = readln().toIntOrNull() ?: 100
            print("Введите количество попыток: ")
            val attempts = readln().toIntOrNull() ?: 5
            Pair(max, attempts)
        }
        else -> Pair(10, 3)
    }
}
