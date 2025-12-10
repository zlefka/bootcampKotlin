import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main() {
    startProgram()
}

fun startProgram() {
    val pets = mutableListOf<Animal>()
    while (true) {
        try {
            val amount = readln().toInt()
            repeat(amount) {
                val type = readln()
                if (type != "cat" && type != "dog") {
                    println("Incorrect input. Unsupported pet type")
                    return@repeat
                }
                val name = readln()
                val age = readln().toInt()
                if (age <= 0) {
                    println("Incorrect input. Age <= 0")
                    return@repeat
                }
                val pet = if (type == "cat") Cat(name, age) else Dog(name, age)
                pets.add(pet)
            }
            walk(pets)

            break
        } catch (e: NumberFormatException) {
            println("Couldn't parse a number. Please, try again")
        }
    }
}

fun walk(pets: MutableList<Animal>) {
    val startTime = System.currentTimeMillis()
    runBlocking {
        val jobs = mutableListOf<Job>()
        for (pet in pets) {
            val job = launch(Dispatchers.Default) {
                val walkStarted = System.currentTimeMillis()
                val countWalkTime = pet.goToWalk()
                val walkFinished = System.currentTimeMillis()

                val startInSeconds = (walkStarted - startTime) / 1000.0
                val finishInSeconds = (walkFinished - startTime) / 1000.0

                println(
                    "$pet, start time = ${"%.2f".format(startInSeconds)}, end time = " +
                            "%.2f".format(finishInSeconds)
                )
            }
            jobs.add(job)
        }
        jobs.joinAll()
    }
}
