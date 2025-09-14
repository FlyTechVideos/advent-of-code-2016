package day13

import java.util.PriorityQueue

class Day13 {

    private val test = false
    private val input = InputReader.readInput(13, test = test)[0].toInt()

    private val start = Position(1, 1)
    private val target = if (test) Position(7,4) else Position(31,39)

    fun solve1() {
        val visited = HashSet<Position>()
        val queue = PriorityQueue(compareBy<Pair<Int, Position>> { it.first })
        queue.add(Pair(0, start))
        while (queue.isNotEmpty()) {
            val next = queue.remove()
            if (next.second == target) {
                println(next.first)
                return
            }
            if (visited.contains(next.second)) {
                continue
            }
            visited.add(next.second)

            queue.addAll(
                next.second.generateNext()
                    .filter { it.isValid() && !it.isWall(input) }
                    .map { Pair(next.first + 1, it) }
            )
        }
    }

    fun solve2() {
        val visited = HashSet<Position>()
        val queue = PriorityQueue(compareBy<Pair<Int, Position>> { it.first })
        queue.add(Pair(0, start))
        while (queue.isNotEmpty()) {
            val next = queue.remove()
            if (next.first > 50) {
                println(visited.size)
                return
            }
            if (visited.contains(next.second)) {
                continue
            }
            visited.add(next.second)

            queue.addAll(
                next.second.generateNext()
                    .filter { it.isValid() && !it.isWall(input) }
                    .map { Pair(next.first + 1, it) }
            )
        }
    }

    data class Position(val x: Int, val y: Int) {
        fun isValid(): Boolean {
            return x >= 0 && y >= 0
        }

        fun isWall(input: Int): Boolean {
            val sum = x*x + 3*x + 2*x*y + y + y*y + input
            return sum.toString(2).count { c -> c == '1' } % 2 == 1
        }

        fun generateNext(): List<Position> {
            return listOf(
                Position(x - 1, y),
                Position(x + 1, y),
                Position(x, y - 1),
                Position(x, y + 1),
            )
        }
    }
}