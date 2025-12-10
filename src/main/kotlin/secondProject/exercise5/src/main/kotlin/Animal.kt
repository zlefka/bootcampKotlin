abstract class Animal(private val name: String, private val age: Int) {
    fun getName(): String = name
    fun getAge(): Int = age
    abstract fun goToWalk(): Double
}