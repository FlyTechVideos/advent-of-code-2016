package day21

import Assert.Companion.assertThat

class Day21 {

    private val testInput = InputReader.readInput(21, test = true)
        .map { Operation.parse(it) }
    private val input = InputReader.readInput(21, test = false)
        .map { Operation.parse(it) }

    fun solve1() {
        assertThat(scramble("abcde", testInput)).isEqualTo("decab")
        println("Test 1 passed. Calculating real input...")
        println(scramble("abcdefgh", input))
    }

    private fun scramble(passcode: String, operations: List<Operation>): String {
        return operations.fold(passcode) { acc, op -> op.apply(acc) }
    }

    fun solve2() {
        assertThat(unscramble("decab", testInput)).isEqualTo("abcde")
        assertThat(unscramble("bfheacgd", input)).isEqualTo("abcdefgh")
        println("Test 2 passed. Calculating real input...")
        println(unscramble("fbgdceah", input))
    }

    private fun unscramble(passcode: String, operations: List<Operation>): String {
        return operations.reversed().fold(passcode) { acc, op -> op.applyReverse(acc) }
    }

    sealed class Operation {
        companion object {
            fun parse(line: String): Operation {
                val words = line.split(" ")
                return when (words[0]) {
                    "swap" -> {
                        if (words[1] == "position") {
                            SwapPosition(words[2].toInt(), words[5].toInt())
                        } else {
                            SwapLetter(words[2][0], words[5][0])
                        }
                    }
                    "rotate" -> {
                        if (words[1] == "left") {
                            RotateLeft(words[2].toInt())
                        } else if (words[1] == "right") {
                            RotateRight(words[2].toInt())
                        } else {
                            RotateBasedOnPosition(words[6][0])
                        }
                    }
                    "reverse" -> {
                        ReversePositions(words[2].toInt(), words[4].toInt())
                    }
                    "move" -> {
                        MovePosition(words[2].toInt(), words[5].toInt())
                    }
                    else -> throw IllegalArgumentException("Unknown operation: $line")
                }
            }
        }

        abstract fun apply(passcode: String): String
        abstract fun applyReverse(passcode: String): String

        data class SwapPosition(val x: Int, val y: Int) : Operation() {
            override fun apply(passcode: String): String {
                val chars = passcode.toCharArray()
                val temp = chars[x]
                chars[x] = chars[y]
                chars[y] = temp
                return String(chars)
            }

            override fun applyReverse(passcode: String): String {
                return apply(passcode) // swap works the same forwards and backwards
            }
        }

        data class SwapLetter(val x: Char, val y: Char) : Operation() {
            override fun apply(passcode: String): String {
                return passcode.map {
                    when (it) {
                        x -> y
                        y -> x
                        else -> it
                    }
                }.joinToString("")
            }

            override fun applyReverse(passcode: String): String {
                return apply(passcode) // swap works the same forwards and backwards
            }
        }

        data class RotateLeft(val steps: Int) : Operation() {
            override fun apply(passcode: String): String {
                val n = steps % passcode.length
                return passcode.drop(n) + passcode.take(n)
            }

            override fun applyReverse(passcode: String): String {
                return RotateRight(steps).apply(passcode)
            }
        }

        data class RotateRight(val steps: Int) : Operation() {
            override fun apply(passcode: String): String {
                val n = steps % passcode.length
                return passcode.takeLast(n) + passcode.dropLast(n)
            }

            override fun applyReverse(passcode: String): String {
                return RotateLeft(steps).apply(passcode)
            }
        }

        data class RotateBasedOnPosition(val x: Char) : Operation() {
            override fun apply(passcode: String): String {
                val index = passcode.indexOf(x)
                val steps = 1 + index + if (index >= 4) 1 else 0
                return RotateRight(steps).apply(passcode)
            }

            override fun applyReverse(passcode: String): String {
                // Brute-force search for the original position
                for (i in passcode.indices) {
                    val candidate = RotateLeft(i).apply(passcode)
                    if (apply(candidate) == passcode) {
                        return candidate
                    }
                }
                throw IllegalStateException("No valid reverse found for $passcode")
            }
        }

        data class ReversePositions(val x: Int, val y: Int) : Operation() {
            override fun apply(passcode: String): String {
                val prefix = passcode.take(x)
                val toReverse = passcode.substring(x, y + 1).reversed()
                val suffix = passcode.drop(y + 1)
                return prefix + toReverse + suffix
            }

            override fun applyReverse(passcode: String): String {
                return apply(passcode) // reverse works the same forwards and backwards
            }
        }

        data class MovePosition(val x: Int, val y: Int) : Operation() {
            override fun apply(passcode: String): String {
                val char = passcode[x]
                val withoutChar = passcode.removeRange(x, x + 1)
                return withoutChar.take(y) + char + withoutChar.substring(y)
            }

            override fun applyReverse(passcode: String): String {
                return MovePosition(y, x).apply(passcode)
            }
        }
    }
}