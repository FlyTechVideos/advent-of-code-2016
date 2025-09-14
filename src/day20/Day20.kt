package day20

import Assert.Companion.assertThat
import kotlin.math.max

class Day20 {

    private val testInput = InputReader.readInput(20, test = true)
    private val input = InputReader.readInput(20, test = false)

    fun solve1() {
        assertThat(findLowestAllowed(testInput)).isEqualTo(3L)
        println("Test 1 passed. Calculating real input...")
        println(findLowestAllowed(input))
    }

    private fun findLowestAllowed(input: List<String>): Long {
        // found the real value by sorting and looking at the input and manually traversing for 3 minutes 😭😭😭
        // ok but still just for fun
        val ranges = parseRanges(input)
        ranges.fold(ranges[0].second) { acc, pair ->
            if (pair.first <= acc + 1) {
                maxOf(acc, pair.second)
            } else {
                return acc + 1
            }
        }
        error("All numbers are covered, no lowest allowed found")
    }

    private fun parseRanges(input: List<String>): List<Pair<Long, Long>> = input.map {
        it.split("-").map { it.toLong() }.let { (a, b) -> Pair(a, b) }
    }.sortedBy { it.first }

    fun solve2() {
        var allowedTotal = 0L
        val ranges = parseRanges(input)
        val max = ranges.fold(ranges[0].second) { acc, pair ->
            if (pair.first <= acc + 1) {
                maxOf(acc, pair.second)
            } else {
                allowedTotal += pair.first - acc - 1
                maxOf(acc, pair.second)
            }
        }
        allowedTotal += 4294967295L - max
        println(allowedTotal)
    }
}
