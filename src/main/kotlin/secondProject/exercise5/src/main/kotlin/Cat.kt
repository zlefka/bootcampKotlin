import java.util.concurrent.TimeUnit

class Cat(name: String, age: Int) : Animal(name, age) {
    override fun toString(): String {
        return "Cat name = ${getName()}, age = ${getAge()}"
    }

    override fun goToWalk(): Double {
        val walkTime = getAge() * 250.0
        TimeUnit.MILLISECONDS.sleep(walkTime.toLong())
        return walkTime
    }
}