package task2

abstract class Animal(private val name: String, private val age: Int, private val weight: Double) {
    abstract fun getFeedInfoKg(): Double
    protected fun getName(): String = name
    protected fun getAge(): Int = age
    protected fun getWeight(): Double = weight
}