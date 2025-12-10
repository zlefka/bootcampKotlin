package task2

class Cat(name: String, age: Int, weight: Double) : Animal(name, age, weight) {
    override fun getFeedInfoKg(): Double {
        return getWeight() * 0.1
    }

    override fun toString(): String {
        return "Cat name = ${getName()}, age = ${getAge()}, mass = " +
                "${"%.2f".format(getWeight()).replace(',', '.')}, " +
                "feed = ${"%.2f".format(getFeedInfoKg()).replace(',', '.')}"
    }
}