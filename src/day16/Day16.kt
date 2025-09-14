package day16

class Day16 {

    private val test = false
    private val input = InputReader.readInput(16, test = test)[0]

    private val maxSize1 = if (test) 20 else 272
    private val maxSize2 = 35651584

    fun solve1() {
        calculate(maxSize1)
    }

    private fun calculate(maxSize: Int) {
        var string = input
        while (string.length < maxSize) {
            val a = string
            val b = a.reversed().map { if (it == '0') '1' else '0' }.joinToString("")

            string = "${a}0$b"
        }
        string = string.take(maxSize)
        while (string.length % 2 == 0) {
            string = string.chunked(2).map { if (it[0] == it[1]) '1' else '0' }.joinToString("")
        }
        println(string)
    }

    fun solve2() {
        calculate(maxSize2)
    }
}
