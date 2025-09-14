package day3

class Day3 {

    private val input = InputReader.readInput(3, test = false)
        .map { it.trim().split("\\s+".toRegex()).map { it.toInt() }}

    fun solve1() {
        println(input.count { it[0] + it[1] > it[2] && it[1] + it[2] > it[0] && it[0] + it[2] > it[1] })
    }

    fun solve2() {
        val transformedInput = input.chunked(3).flatMap {
            listOf(
                listOf(it[0][0], it[1][0], it[2][0]),
                listOf(it[0][1], it[1][1], it[2][1]),
                listOf(it[0][2], it[1][2], it[2][2])
            )
        }
        println(transformedInput.count { it[0] + it[1] > it[2] && it[1] + it[2] > it[0] && it[0] + it[2] > it[1] })
    }
}