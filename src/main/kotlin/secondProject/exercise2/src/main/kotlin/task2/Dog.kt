package task2

class Dog(name: String, age: Int, weight: Double) : Animal(name, age, weight) {
    override fun getFeedInfoKg(): Double {
        return getWeight() * 0.3
    }

    override fun toString(): String {
        return "Dog name = ${getName()}, age = ${getAge()}, mass = " +
                "${"%.2f".format(getWeight()).replace(',', '.')}, " +
                "feed = ${"%.2f".format(getFeedInfoKg()).replace(',', '.')}"
    }
}