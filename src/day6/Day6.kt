package day6

class Day6 {

    private val input = InputReader.readInput(6, test = false)

    fun solve1() {
        println((0..<input[0].length).map { i ->
            input.map { it[i] }.groupingBy { it }.eachCount().maxBy { it.value }.key
        }.joinToString(""))
    }

    fun solve2() {
        println((0..<input[0].length).map { i ->
            input.map { it[i] }.groupingBy { it }.eachCount().minBy { it.value }.key
        }.joinToString(""))
    }
}