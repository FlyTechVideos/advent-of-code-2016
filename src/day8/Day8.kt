package day8

class Day8 {

    private val input = InputReader.readInput(8, test = false)
    private val matcher = "([acerot]{4,6}) (row|column)?( y=| x=)?(\\d+)(x| by )(\\d+)".toRegex()
    private val commands = input.map {
        val match = matcher.find(it)!!.groupValues
        Command(
            if (match[1] == "rect") {
                Instruction.RECT
            } else when (match[2]) {
                "row" -> Instruction.ROTATE_ROW
                "column" -> Instruction.ROTATE_COLUMN
                else -> error("Unknown instruction: ${match[1]}")
            },
            match[4].toInt(),
            match[6].toInt()
        )
    }

    fun solve1() {
        val screen = Screen()
        commands.forEach {
            screen.execute(it)
        }
        println("Part 1: ${screen.countLitPixels()} pixels are lit")
    }

    fun solve2() {
        val screen = Screen()
        commands.forEach {
            screen.execute(it)
        }
        screen.printScreen()
        println("Part 2: Just look at the text above bro and read the code :)")
    }

    class Screen {
        private val width = 50
        private val height = 6
        private val matrix = Array(height) { Array(width) { false } }

        fun execute(command: Command) {
            when (command.instruction) {
                Instruction.ROTATE_ROW -> {
                    matrix[command.a] = matrix[command.a].let {
                        it.takeLast(command.b) + it.dropLast(command.b)
                    }.toTypedArray()
                }
                Instruction.ROTATE_COLUMN -> {
                    val column = Array(height) { y -> matrix[y][command.a] }
                    val rotatedColumn = column.let {
                        it.takeLast(command.b) + it.dropLast(command.b)
                    }
                    for (y in 0 until height) {
                        matrix[y][command.a] = rotatedColumn[y]
                    }
                }
                Instruction.RECT -> {
                    for (y in 0 until command.b) {
                        for (x in 0 until command.a) {
                            matrix[y][x] = true
                        }
                    }
                }
            }
        }

        fun countLitPixels(): Int {
            return matrix.sumOf { row -> row.count { it } }
        }

        fun printScreen() {
            for (y in 0 until height) {
                for (x in 0 until width) {
                    print(if (matrix[y][x]) "##" else "  ")
                }
                println()
            }
        }
    }

    enum class Instruction {
        RECT, ROTATE_ROW, ROTATE_COLUMN
    }

    data class Command(val instruction: Instruction, val a: Int, val b: Int)
}