package day1

class Day1 {

    private val input = InputReader.readInput(1, split = false, test = false)[0]
    private val directions = input.split(", ").map { it[0] to it.substring(1).toInt() }

    fun solve1() {
        var direction = Direction.UP
        var x = 0
        var y = 0

        directions.forEach { (turn, steps) ->
            val (direction2, x2, y2) = direction.turn(turn, x, y, steps)
            direction = direction2
            x = x2
            y = y2
        }

        println("Final position: ($x, $y) - Distance: ${kotlin.math.abs(x) + kotlin.math.abs(y)}")
    }

    fun solve2() {
        var direction = Direction.UP
        var x = 0
        var y = 0

        val visitedPositions = HashSet<Pair<Int, Int>>()
        directions.forEach { (turn, steps) ->
            val (direction2, x2, y2) = direction.turn(turn, x, y, steps)
            direction = direction2
            x = x2
            y = y2

            when (direction) {
                Direction.UP -> {
                    for (i in (y2 - steps + 1)..y2) {
                        if (!visitedPositions.add(Pair(x2, i))) {
                            println("First location visited twice: ($x2, $i) - Distance: ${kotlin.math.abs(x2) + kotlin.math.abs(i)}")
                            return
                        } else {
                            visitedPositions.add(Pair(x2, i))
                        }
                    }
                }
                Direction.DOWN -> {
                    for (i in (y2 + steps - 1) downTo y2) {
                        if (!visitedPositions.add(Pair(x2, i))) {
                            println("First location visited twice: ($x2, $i) - Distance: ${kotlin.math.abs(x2) + kotlin.math.abs(i)}")
                            return
                        } else {
                            visitedPositions.add(Pair(x2, i))
                        }
                    }
                }
                Direction.LEFT -> {
                    for (i in (x2 + steps - 1) downTo x2) {
                        if (!visitedPositions.add(Pair(i, y2))) {
                            println("First location visited twice: ($i, $y2) - Distance: ${kotlin.math.abs(i) + kotlin.math.abs(y2)}")
                            return
                        } else {
                            visitedPositions.add(Pair(i, y2))
                        }
                    }
                }
                Direction.RIGHT -> {
                    for (i in (x2 - steps + 1)..x2) {
                        if (!visitedPositions.add(Pair(i, y2))) {
                            println("First location visited twice: ($i, $y2) - Distance: ${kotlin.math.abs(i) + kotlin.math.abs(y2)}")
                            return
                        } else {
                            visitedPositions.add(Pair(i, y2))
                        }
                    }
                }
            }
        }
        println("¯\\_(ツ)_/¯")
    }

    enum class Direction {
        UP, DOWN, LEFT, RIGHT;

        fun turn(turn: Char, currentX: Int, currentY: Int, steps: Int): Triple<Direction, Int, Int> {
            val newDirection = when (this) {
                UP -> if (turn == 'L') LEFT else RIGHT
                DOWN -> if (turn == 'L') RIGHT else LEFT
                LEFT -> if (turn == 'L') DOWN else UP
                RIGHT -> if (turn == 'L') UP else DOWN
            }

            return when (newDirection) {
                UP -> Triple(newDirection, currentX, currentY + steps)
                DOWN -> Triple(newDirection, currentX, currentY - steps)
                LEFT -> Triple(newDirection, currentX - steps, currentY)
                RIGHT -> Triple(newDirection, currentX + steps, currentY)
            }
        }
    }
}