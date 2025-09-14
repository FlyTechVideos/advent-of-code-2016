package day24

import Assert.Companion.assertThat

class Day24 {

    private val testInput = InputReader.readInput(24, test = true)
    private val input = InputReader.readInput(24, test = false)

    fun solve1() {
        assertThat(run(testInput, withReturn = false)).isEqualTo(14)
        println("Test 1 passed. Calculating real input...")
        println(run(input, withReturn = false))
    }

    private fun run(input: List<String>, withReturn: Boolean): Int {
        val map = input.drop(1).dropLast(1).map { it.split("").drop(2).dropLast(2) }

        val availableDigits = mutableMapOf<Char, Pair<Int, Int>>()
        map.forEachIndexed { y, row ->
            row.forEachIndexed { x, cell ->
                if (cell != "." && cell != "#") {
                    availableDigits[cell[0]] = Pair(x, y)
                }
            }
        }

        val distances = mutableMapOf<Pair<Char, Char>, Int>()
        for (i in availableDigits.keys) {
            for (j in availableDigits.keys) {
                if (i != j && !distances.containsKey(Pair(i, j)) && !distances.containsKey(Pair(j, i))) {
                    val distance = distanceFrom(availableDigits[i]!!, availableDigits[j]!!, map)
                    distances[Pair(i, j)] = distance
                    distances[Pair(j, i)] = distance
                }
            }
        }

        return permutations(availableDigits.keys.filter { it != '0' })
            .minOf {
                val lengthFromZero = distances[Pair('0', it[0])]!!
                val sumOfDistances = it.windowed(2).sumOf {
                    distances[Pair(it[0], it[1])] ?: error("distance not found???")
                }
                val lengthToZero = if (withReturn) distances[Pair(it.last(), '0')]!! else 0

                lengthFromZero + sumOfDistances + lengthToZero
            }
    }

    private fun permutations(chars: List<Char>): List<List<Char>> {
        if (chars.isEmpty()) return listOf(emptyList())
        val result = mutableListOf<List<Char>>()
        for (i in chars.indices) {
            val current = chars[i]
            val remaining = chars.take(i) + chars.drop(i + 1)
            for (perm in permutations(remaining)) {
                result.add(listOf(current) + perm)
            }
        }
        return result
    }

    fun distanceFrom(from: Pair<Int, Int>, to: Pair<Int, Int>, map: List<List<String>>): Int {
        val visited = mutableSetOf<Pair<Int, Int>>()
        val queue = ArrayDeque<Triple<Int, Int, Int>>()
        queue.add(Triple(from.first, from.second, 0))

        while (queue.isNotEmpty()) {
            val next = queue.removeFirst()
            if (visited.contains(Pair(next.first, next.second))) {
                continue
            }
            visited.add(Pair(next.first, next.second))

            if (next.first == to.first && next.second == to.second) {
                return next.third
            }

            val directions = listOf(
                Pair(0, -1),
                Pair(0, 1),
                Pair(-1, 0),
                Pair(1, 0)
            )
            directions.forEach { dir ->
                val newX = next.first + dir.first
                val newY = next.second + dir.second
                if (newY in map.indices && newX in map[newY].indices && map[newY][newX] != "#" && !visited.contains(Pair(newX, newY))) {
                    queue.add(Triple(newX, newY, next.third + 1))
                }
            }
        }
        return Int.MAX_VALUE
    }

    fun solve2() {
        println("Part 2 (with return to 0):")
        println(run(input, withReturn = true))
    }
}