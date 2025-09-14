package day9

import Assert.Companion.assertThat

class Day9 {
    private val testInput = InputReader.readInput(9, test = true)[0]
    private val expectedTest1Result = 60L
    private val expectedTest2Result = 59L

    private val input = InputReader.readInput(9, test = false)[0]

    fun solve1() {
        assertThat(calculateLength1(testInput)).isEqualTo(expectedTest1Result)
        println(calculateLength1(input))
    }

    private fun calculateLength1(compressed: String): Long {
        var sum = 0L
        var i = 0
        while (i < compressed.length) {
            if (compressed[i] == '(') {
                val endOfMarker = compressed.indexOf(')', i)
                val markerContent = compressed.substring(i + 1, endOfMarker)
                val (charCount, repeatCount) = markerContent.split('x').map { it.toInt() }

                sum += charCount * repeatCount
                i += charCount + markerContent.length + 2
            } else {
                i++
                sum++
            }
        }
        return sum
    }

    fun solve2() {
        assertThat(calculateLength2(testInput)).isEqualTo(expectedTest2Result)
        println(calculateLength2(input))
    }

    private fun calculateLength2(compressed: String): Long {
        var sum = 0L
        var i = 0
        while (i < compressed.length) {
            if (compressed[i] == '(') {
                val endOfMarker = compressed.indexOf(')', i)
                val markerContent = compressed.substring(i + 1, endOfMarker)
                val (charCount, repeatCount) = markerContent.split('x').map { it.toInt() }

                val segment = compressed.substring(endOfMarker + 1, endOfMarker + 1 + charCount)
                sum += calculateLength2(segment) * repeatCount
                i += charCount + markerContent.length + 2
            } else {
                i++
                sum++
            }
        }
        return sum
    }
}