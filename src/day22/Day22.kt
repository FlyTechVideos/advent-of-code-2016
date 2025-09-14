package day22

class Day22 {

    private val testInput = InputReader.readInput(22, test = true)
        .drop(2).map { Node.parse(it) }
    private val input = InputReader.readInput(22, test = false)
        .drop(2).map { Node.parse(it) }

    fun solve1() {
        val aNodes = input.filter { it.used > 0 }.sortedBy { it.used }
        val bNodes = input.sortedByDescending { it.avail }

        println(aNodes.sumOf { a ->
            bNodes.takeWhile { b -> a != b && a.used <= b.avail }.count()
        })
    }

    fun solve2() {
        val grid = Grid(input)
        println("Part 2: You must LOOK at the grid:")

        /*
        Ok so basically we could solve this programmatically, or we could just manually look
        at the grid and figure out the answer. How to approach the game:
            1. Move the empty node (the one with 0 used, shown as _) to the top right corner.
            This will take X steps (write the number down).
            Important:
                - You must approach the corner from the left side (bottom would be extra steps)
                - You must avoid the walls (nodes with used > 100, shown as #)
            2. Now you have the empty node in the top right corner, and the goal data is right next to it.
               In order to move the goal data 1 step to the left, you need to move the empty node 5 steps around it:
                - 1 step down
                - 1 step left
                - 1 step up
                - 1 step right
                - 1 step left (now the goal data has moved 1 step to the left)
            3. Repeat step 2 until the goal data is in the top left corner. You will repeat this process
               a total of Y times (= the width of the grid - 1). Write this number down.
            4. The total number of steps is X + 5 * Y. Bob's your uncle.
        */
        println(grid)
    }

    class Grid(input: List<Node>) {
        private val nodes: List<List<Node>>
        private val height: Int
        private val width: Int

        init {
            val maxX = input.maxOf { it.name.substringAfter("-x").substringBefore("-y").toInt() }
            val maxY = input.maxOf { it.name.substringAfter("-y").toInt() }
            width = maxX + 1
            height = maxY + 1
            nodes = List(height) { y ->
                List(width) { x ->
                    input.find { it.x == x && it.y == y }!!
                }
            }
        }

        override fun toString(): String {
            return nodes.joinToString("\n") { row ->
                row.joinToString(" ") { node ->
                    when {
                        node.used == 0 -> " _ "
                        node.used > 100 -> " # "
                        else -> String.format("%2d ", node.used)
                    }
                }
            }
        }
    }

    data class Node(val name: String, val size: Int, val used: Int) {
        val avail = size - used
        val x = name.substringAfter("-x").substringBefore("-y").toInt()
        val y = name.substringAfter("-y").toInt()

        companion object {
            fun parse(line: String): Node {
                val parts = line.split(Regex("\\s+"))
                return Node(
                    name = parts[0],
                    size = parts[1].removeSuffix("T").toInt(),
                    used = parts[2].removeSuffix("T").toInt(),
                )
            }
        }
    }
}