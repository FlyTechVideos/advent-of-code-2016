package day2

class Day2 {

    private val input = InputReader.readInput(2, test = false)

    fun solve1() {
        var start = SimpleKey.FIVE
        println(input.map {
            val result = it.fold(start, { acc, it -> acc.move(it) })
            start = result
            result.symbol
        }.joinToString(""))
    }

    enum class SimpleKey(val symbol: Char) {
        ONE('1'), TWO('2'), THREE('3'),
        FOUR('4'), FIVE('5'), SIX('6'),
        SEVEN('7'), EIGHT('8'), NINE('9');

        fun move(direction: Char): SimpleKey {
            return when (this) {
                ONE -> when (direction) {
                    'R' -> TWO
                    'D' -> FOUR
                    else -> this
                }
                TWO -> when (direction) {
                    'L' -> ONE
                    'R' -> THREE
                    'D' -> FIVE
                    else -> this
                }
                THREE -> when (direction) {
                    'L' -> TWO
                    'D' -> SIX
                    else -> this
                }
                FOUR -> when (direction) {
                    'U' -> ONE
                    'R' -> FIVE
                    'D' -> SEVEN
                    else -> this
                }
                FIVE -> when (direction) {
                    'U' -> TWO
                    'R' -> SIX
                    'D' -> EIGHT
                    'L' -> FOUR
                    else -> this
                }
                SIX -> when (direction) {
                    'U' -> THREE
                    'D' -> NINE
                    'L' -> FIVE
                    else -> this
                }
                SEVEN -> when (direction) {
                    'U' -> FOUR
                    'R' -> EIGHT
                    else -> this
                }
                EIGHT -> when (direction) {
                    'U' -> FIVE
                    'R' -> NINE
                    'L' -> SEVEN
                    else -> this
                }
                NINE -> when (direction) {
                    'U' -> SIX
                    'L' -> EIGHT
                    else -> this
                }
            }
        }
    }

    fun solve2() {
        var start = ComplexKey.FIVE
        println(input.map {
            val result = it.fold(start, { acc, it -> acc.move(it) })
            start = result
            result.digit
        }.joinToString(""))
    }

    enum class ComplexKey(val digit: Char) {
        ONE('1'),
        TWO('2'), THREE('3'), FOUR('4'),
        FIVE('5'), SIX('6'), SEVEN('7'), EIGHT('8'), NINE('9'),
        A('A'), B('B'), C('C'),
        D('D');

        fun move(direction: Char): ComplexKey {
            return when (this) {
                ONE -> when (direction) {
                    'D' -> THREE
                    else -> this
                }
                TWO -> when (direction) {
                    'R' -> THREE
                    'D' -> SIX
                    else -> this
                }
                THREE -> when (direction) {
                    'U' -> ONE
                    'R' -> FOUR
                    'D' -> SEVEN
                    'L' -> TWO
                    else -> this
                }
                FOUR -> when (direction) {
                    'D' -> EIGHT
                    'L' -> THREE
                    else -> this
                }
                FIVE -> when (direction) {
                    'R' -> SIX
                    else -> this
                }
                SIX -> when (direction) {
                    'U' -> TWO
                    'R' -> SEVEN
                    'D' -> A
                    'L' -> FIVE
                    else -> this
                }
                SEVEN -> when (direction) {
                    'U' -> THREE
                    'R' -> EIGHT
                    'D' -> B
                    'L' -> SIX
                    else -> this
                }
                EIGHT -> when (direction) {
                    'U' -> FOUR
                    'R' -> NINE
                    'D' -> C
                    'L' -> SEVEN
                    else -> this
                }
                NINE -> when (direction) {
                    'L' -> EIGHT
                    else -> this
                }
                A -> when (direction) {
                    'U' -> SIX
                    'R' -> B
                    else -> this
                }
                B -> when (direction) {
                    'U' -> SEVEN
                    'R' -> C
                    'D' -> D
                    'L' -> A
                    else -> this
                }
                C -> when (direction) {
                    'U' -> EIGHT
                    'L' -> B
                    else -> this
                }
                D -> when (direction) {
                    'U' -> B
                    else -> this
                }
            }
        }
    }
}