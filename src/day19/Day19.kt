package day19

import Assert.Companion.assertThat

class Day19 {

    private val input = InputReader.readInput(19, test = false)[0].toInt()

    fun solve1() {
        assertThat(run1(5)).isEqualTo(3)
        assertThat(run1(7)).isEqualTo(7)
        assertThat(run1(9)).isEqualTo(3)
        assertThat(run1(15)).isEqualTo(15)
        println("Test 1 passed. Calculating real input...")
        println(run1(input))
    }

    fun run1(limit: Int): Int {
        var array = (1..limit).toList()
        var wasEven = array.size % 2 == 0
        var kickEvenIndices = false
        while (array.size > 1) {
            array = if (kickEvenIndices) {
                array.filterIndexed { index, _ -> index % 2 != 0 }
            } else {
                array.filterIndexed { index, _ -> index % 2 == 0 }
            }

            if (wasEven && !kickEvenIndices) {
                kickEvenIndices = false
            } else if (wasEven && kickEvenIndices) {
                kickEvenIndices = true
            } else if (!wasEven && kickEvenIndices) {
                kickEvenIndices = false
            } else if (!wasEven && !kickEvenIndices) {
                kickEvenIndices = true
            }

            wasEven = array.size % 2 == 0
        }
        return array[0]
    }

    fun solve2() {
        assertThat(run2(5)).isEqualTo(2)
        assertThat(run2(7)).isEqualTo(5)
        assertThat(run2(8)).isEqualTo(7)
        assertThat(run2(9)).isEqualTo(9)
        println("Test 2 passed. Calculating real input...")
        println(run2(input))
    }

    fun run2(limit: Int): Int {
        val array: MutableList<Int> = (1..limit).toMutableList()
        var currentIndex = 0
        while (array.size > 1) {
            val indexToRemove = currentIndex + array.size / 2
            if (indexToRemove < array.size) {
                array.removeAt(indexToRemove)
            } else {
                array.removeAt(indexToRemove - array.size)
                currentIndex--
            }
            currentIndex++
            if (currentIndex >= array.size) {
                currentIndex = 0
            }
        }
        return array[0]
    }
}