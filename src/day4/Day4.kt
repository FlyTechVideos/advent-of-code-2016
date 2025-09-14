package day4

class Day4 {

    private val input = InputReader.readInput(4, test = false).map { Room.fromString(it) }

    fun solve1() {
        println(input.filter { it.isReal() }.sumOf { it.sectorId })
    }

    fun solve2() {
        // I obviously could have just decrypted everything and looked for "pole", but where's the fun in that?
        // Instead, I generated all possible Caesar shifts of the word "pole" and looked for those.
        // This is probably more efficient (since fewer conversions), but definitely more convoluted.
        // Though at the same time, we have more comparisons, so it might not be.

        val searchTerm = "pole"
        val potentialMatches = (0..25)
            .map { shift -> searchTerm.map { shiftChar(it, shift) }.joinToString("") }

        val potentialRooms =
            input.filter { it.isReal() && potentialMatches.any { potentialMatch -> it.name.contains(potentialMatch) } }
        println(potentialRooms.map {
            // Oh no, we have to decrypt it now - though it's just to
            // make sure, because there is only one match anyway :)
            val decryptedName =
                it.name.map { char -> if (char == '-') ' ' else shiftChar(char, it.sectorId % 26) }.joinToString("")
            "$decryptedName $it"
        })
    }

    private fun shiftChar(it: Char, shift: Int): Char {
        val new = it + shift
        if (new > 'z') {
            return 'a' + (new - 'z' - 1)
        }
        return new
    }

    data class Room(val name: String, val sectorId: Int, val checksum: String) {
        fun isReal(): Boolean {
            return checksum == calculateChecksum()
        }

        fun calculateChecksum(): String {
            val letterCounts = name.filter { it.isLetter() }
                .groupingBy { it }
                .eachCount()

            return letterCounts.entries
                .sortedWith(compareBy({ -it.value }, { it.key }))
                .take(5)
                .joinToString("") { it.key.toString() }
        }

        companion object {
            fun fromString(input: String): Room {
                val regex = Regex("([a-z-]+)-(\\d+)\\[(\\w+)]")
                val matchResult = regex.find(input) ?: throw IllegalArgumentException("Invalid input format")
                val (name, sectorId, checksum) = matchResult.destructured
                return Room(name, sectorId.toInt(), checksum)
            }
        }
    }
}