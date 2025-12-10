fun main() {
    startProgram()
}

fun startProgram() {
    val users = mutableListOf<User>()
    val amountOfUsers = inputAmount()

    repeat(amountOfUsers) {
        val name = readln()
        val age = readAge()

        if (age <= 0) {
            println("Incorrect input. Age <= 0")
        }
        val user = User(name, age)
        users.add(user)
    }


    val userSequence = users.asSequence()
    val adultUsers = userSequence.filter { it.age >= 18 }.map { it.name }.toList()
    println(adultUsers.joinToString(", "))
}

fun inputAmount(): Int {
    while (true) {
        try {
            return readln().toInt()
        } catch (e: NumberFormatException) {
            println("Couldn't parse a number. Please, try again")
        }
    }
}

fun readAge(): Int {
    while (true) {
        try {
            return readln().toInt()
        } catch (e: NumberFormatException) {
            println("Couldn't parse a number. Please, try again")
        }
    }
}