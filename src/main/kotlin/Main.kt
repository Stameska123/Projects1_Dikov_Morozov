fun main() {
    while (true) {
        println()
        println("0 - Выход")
        println("1 - Задача 1")
        println("2 - Задача 2")
        println("3 - Задача 3")
        println("4 - Задача 4")
        println("5 - Задача 5")
        println("6 - Задача 6")
        print("Выберите задачу: ")

        when (readln()) {
            "0" -> return
            "1" -> task1()
            "2" -> task2()
            "3" -> task3()
            "4" -> task4()
            "5" -> task5()
            "6" -> task6()
            else -> println("Такой задачи нет!")
        }
    }
}

// Задача 1
fun task1() {
    println("Введите строку:")
    val str = readln()
    var i = 0
    while (i < str.length) {
        var count = 1
        while (i + count < str.length && str[i] == str[i + count]) {
            count++
        }
        print(str[i])
        if (count > 1) print(count)
        i += count
    }
    println()
}

// Задача 2
fun task2() {
    println("Введите строку:")
    val str = readln().uppercase()
    for (ch in str.toSet().sorted()) {
        val count = str.count { it == ch }
        println("$ch - $count")
    }
}

// Задача 3
fun task3() {
    println("Введите число:")
    val num = readln().toInt()
    val binary = Integer.toBinaryString(num)
    println("В двоичной системе: $binary")
}

// Задача 4
fun task4() {
    println("Введите: число1 число2 операция")
    val parts = readln().split(" ")
    val a = parts[0].toDouble()
    val b = parts[1].toDouble()
    val op = parts[2]

    val result = when (op) {
        "+" -> a + b
        "-" -> a - b
        "*" -> a * b
        "/" -> a / b
        else -> 0.0
    }

    println("Результат: $result")
}

// Задача 5
fun task5() {
    println("Введите n и x через пробел:")
    val parts = readln().split(" ")
    val n = parts[0].toInt()
    val x = parts[1].toInt()

    var value = 1
    var y = 0

    while (value < n) {
        value *= x
        y++
    }

    if (value == n) {
        println("Показатель степени: $y")
    } else {
        println("Целочисленный показатель не существует")
    }
}

// Задача 6
fun task6() {
    println("Введите первую цифру:")
    val a = readln().toInt()
    println("Введите вторую цифру:")
    val b = readln().toInt()

    val num1 = a * 10 + b
    val num2 = b * 10 + a

    val numbers = mutableListOf<Int>()
    if (num1 % 2 == 1) numbers.add(num1)
    if (num2 % 2 == 1) numbers.add(num2)
    if (numbers.isNotEmpty()){
        print("Нечётные числа: ")
        print(numbers.joinToString(", "))
    } else {
        print("Создать нечётное чилсо невозможно")
    }
}



