package day17

import Assert.Companion.assertThat
import InputReader
import java.security.MessageDigest

class Day17 {

    private val testInput = InputReader.readInput(17, test = true)[0]
    private val input = InputReader.readInput(17, test = false)[0]

    fun solve1() {
        assertThat(calculatePath(testInput)).isEqualTo("DRURDRUDDLLDLUURRDULRLDUUDDDRR")
        println("Test 1 passed. Calculating real input...")
        println(calculatePath(input))
    }

    private fun calculatePath(passcode: String): String {
        val queue = ArrayDeque(listOf(Position(0, 0, "")))
        while (queue.isNotEmpty()) {
            val next = queue.removeFirst()
            if (next.isFinal()) {
                return next.currentPath
            }
            queue.addAll(next.nextDirections(passcode))
        }
        error("No path found ¯\\_(ツ)_/¯")
    }

    data class Position(val x: Int, val y: Int, val currentPath: String) {
        fun isValid(): Boolean = x in 0..3 && y in 0..3
        fun isFinal(): Boolean = x == 3 && y == 3

        @OptIn(ExperimentalStdlibApi::class)
        fun nextDirections(passcode: String): List<Position> {
            val hash = hasher.digest("$passcode$currentPath".toByteArray()).toHexString()

            return listOf('U', 'D', 'L', 'R').mapIndexedNotNull { index, direction ->
                if (hash[index] in 'b'..'f') {
                    val position = when (direction) {
                        'U' -> Position(x, y - 1, "$currentPath$direction")
                        'D' -> Position(x, y + 1, "$currentPath$direction")
                        'L' -> Position(x - 1, y, "$currentPath$direction")
                        'R' -> Position(x + 1, y, "$currentPath$direction")
                        else -> throw IllegalStateException("Unexpected value: $direction")
                    }
                    if (position.isValid()) position else null
                } else {
                    null
                }
            }
        }

        companion object {
            private val hasher = MessageDigest.getInstance("MD5")
        }
    }

    fun solve2() {
        assertThat(calculateLongestPath(testInput)).isEqualTo(830)
        println("Test 2 passed. Calculating real input...")
        println(calculateLongestPath(input))
    }

    private fun calculateLongestPath(passcode: String): Int {
        val queue = ArrayDeque(listOf(Position(0, 0, "")))
        var currentMaxLength = 0
        while (queue.isNotEmpty()) {
            val next = queue.removeFirst()
            if (next.isFinal()) {
                if (next.currentPath.length > currentMaxLength) {
                    currentMaxLength = next.currentPath.length
                }
            } else {
                queue.addAll(next.nextDirections(passcode))
            }
        }
        return currentMaxLength
    }
}