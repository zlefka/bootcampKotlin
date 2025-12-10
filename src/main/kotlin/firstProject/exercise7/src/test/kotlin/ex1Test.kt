import kotlin.test.Test
import kotlin.test.assertEquals

class TriangleTest {

    @Test
    fun `test valid triangle perimeter`() {
        // Arrange
        val x1 = 0.0; val y1 = 0.0
        val x2 = 3.0; val y2 = 0.0
        val x3 = 0.0; val y3 = 4.0

        // Act
        val result = countPerimeter(x1, y1, x2, y2, x3, y3)

        // Assert
        assertEquals("12.000", result)
    }

    @Test
    fun `test equilateral triangle perimeter`() {
        val result = countPerimeter(0.0, 0.0, 2.0, 0.0, 1.0, 1.732)
        assertEquals("6.000", result) // Примерно 6.000
    }

    @Test
    fun `test checkIsTriangle with valid triangle`() {
        val result = checkIsTriangle(0.0, 0.0, 3.0, 0.0, 0.0, 4.0)
        assertEquals(true, result)
    }

    @Test
    fun `test checkIsTriangle with collinear points`() {
        // Точки на одной прямой: (0,0), (1,1), (2,2)
        val result = checkIsTriangle(0.0, 0.0, 1.0, 1.0, 2.0, 2.0)
        assertEquals(false, result)
    }

    @Test
    fun `test checkIsTriangle with duplicate points`() {
        // Две одинаковые точки
        val result = checkIsTriangle(0.0, 0.0, 0.0, 0.0, 1.0, 1.0)
        assertEquals(false, result)
    }

    @Test
    fun `test checkIsTriangle with all same points`() {
        // Все точки одинаковые
        val result = checkIsTriangle(1.0, 1.0, 1.0, 1.0, 1.0, 1.0)
        assertEquals(false, result)
    }
}