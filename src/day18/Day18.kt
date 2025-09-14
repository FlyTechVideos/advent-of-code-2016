package day18

import Assert.Companion.assertThat

class Day18 {

    private val testInput = InputReader.readInput(18, test = true)[0]
    private val input = InputReader.readInput(18, test = false)[0]

    fun solve1() {
        assertThat(calculateTiles(testInput, 10)).isEqualTo(38)
        println("Test 1 passed. Calculating real input...")
        println(calculateTiles(input, 40))
    }

    private fun calculateTiles(input: String, limit: Int): Int {
        val outputRows = mutableListOf(input)
        (1..<limit).forEach { _ ->
            val previousRow = outputRows.last()
            val newRow = buildString {
                (0 until previousRow.length).forEach { index ->
                    val left = if (index - 1 < 0) '.' else previousRow[index - 1]
                    val center = previousRow[index]
                    val right = if (index + 1 >= previousRow.length) '.' else previousRow[index + 1]

                    val newTile = when {
                        left == '^' && center == '^' && right == '.' -> '^'
                        left == '.' && center == '^' && right == '^' -> '^'
                        left == '^' && center == '.' && right == '.' -> '^'
                        left == '.' && center == '.' && right == '^' -> '^'
                        else -> '.'
                    }
                    append(newTile)
                }
            }
            outputRows.add(newRow)
        }
        return outputRows.sumOf { row -> row.count { it == '.' } }
    }

    fun solve2() {
        println(calculateTiles(input, 400000))
    }
}