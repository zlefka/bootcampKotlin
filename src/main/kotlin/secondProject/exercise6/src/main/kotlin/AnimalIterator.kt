class AnimalIterator(private val listOfAnimals: List<Animal>) : BaseIterator<Animal> {
    private var currentElement: Int = 0

    override fun next(): Animal {
        val animal = listOfAnimals[currentElement]
        currentElement++
        return animal
    }

    override fun hasNext(): Boolean {
        return if (currentElement < listOfAnimals.size) true else false
    }

    override fun reset() {
        currentElement = 0
    }
}