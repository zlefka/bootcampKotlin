interface BaseIterator<T> {
    fun next(): T
    fun hasNext(): Boolean
    fun reset()
}