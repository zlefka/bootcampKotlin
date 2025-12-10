package task1

abstract class Animal(private val name: String, private val age: Int) {
    protected fun getName(): String = name
    protected fun getAge(): Int = age
}