import java.util.concurrent.TimeUnit

class Dog(name: String, age: Int) : Animal(name, age) {
    override fun toString(): String {
        return "Dog name = ${getName()}, age = ${getAge()}"
    }

    override fun goToWalk(): Double {
        val walkTime = getAge() * 500.0
        TimeUnit.MILLISECONDS.sleep(walkTime.toLong())
        return walkTime
    }
}