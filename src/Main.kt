fun main() {
    println("=== Задача 3: Шифрование текста ===\n")

    try {
        // Русский алфавит
        val alphabet = "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЬЫЪЭЮЯ"

        // Массив чисел для каждой буквы алфавита (33 элемента)
        val numbers = listOf(
            2, 1, 1, 3, 4, 2, 0, 2, 2, 1, 2, 5, 1, 2, 2, 4, 1, 4, 2, 2, 8, 9,
            2, 3, 3, 2, 9, 6, 1, 6, 1, 5, 1
        )

        println("Алфавит и соответствующие числа:")
        for (i in alphabet.indices) {
            print("${alphabet[i]}=${numbers[i]} ")
            if ((i + 1) % 11 == 0) println()
        }
        println("\n")

        print("Введите ключевое слово (русскими буквами): ")
        val keyInput = readLine()?.uppercase() ?: ""
        val key = keyInput.filter { it in alphabet }

        if (key.isEmpty()) {
            throw IllegalArgumentException("Ключевое слово должно содержать русские буквы")
        }

        print("Введите текст для шифрования (русскими буквами): ")
        val textInput = readLine()?.uppercase() ?: ""
        val text = textInput.filter { it in alphabet }

        if (text.isEmpty()) {
            throw IllegalArgumentException("Текст должен содержать русские буквы")
        }

        val encrypted = StringBuilder()

        println("\nПроцесс шифрования:")
        for (i in text.indices) {
            val char = text[i]
            val keyChar = key[i % key.length]

            val charIndex = alphabet.indexOf(char)
            val keyIndex = alphabet.indexOf(keyChar)
            val shift = numbers[keyIndex]

            val newIndex = (charIndex + shift) % alphabet.length
            val encryptedChar = alphabet[newIndex]

            println("${char} (поз. ${charIndex + 1}) + ${keyChar} (сдвиг ${shift}) = ${encryptedChar} (поз. ${newIndex + 1})")
            encrypted.append(encryptedChar)
        }

        println("\n" + "=".repeat(50))
        println("Исходный текст:      $text")
        println("Ключевое слово:      $key")
        println("Зашифрованный текст: $encrypted")
        println("=".repeat(50))

    } catch (e: Exception) {
        println("Ошибка: ${e.message}")
    }
}

