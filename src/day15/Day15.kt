package day15

class Day15 {

    private val input = InputReader.readInput(15, test = false)
        .map {
            val parts = it.dropLast(1).split(" ")
            Disc(parts[3].toInt(), parts[11].toInt())
        }.toMutableList()

    fun solve1() {
        run()
    }

    private fun run() {
        var time = 0
        while (true) {
            val isMatch = (1..input.size).all { input[it - 1].positionAt(time + it) == 0 }
            if (isMatch) {
                println(time)
                break
            }
            time++
        }
    }

    fun solve2() {
        input.add(Disc(11, 0))
        run()
    }

    data class Disc(val positions: Int, val start: Int) {
        fun positionAt(time: Int): Int {
            return (start + time) % positions
        }
    }
}