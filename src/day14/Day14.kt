package day14

import java.security.MessageDigest

class Day14 {

    private val input = InputReader.readInput(14, test = false)[0]
    private val hashCache = mutableListOf<String>()
    private val hasher = MessageDigest.getInstance("MD5")

    fun solve1() {
        calculate(part2 = false)
    }

    private fun calculate(part2: Boolean) {
        var index = 0
        var foundKeys = 0

        while (foundKeys < 64) {
            val hash = calculateHash(index, part2)
            val tripletChar = findTripletChar(hash)
            if (tripletChar != null) {
                for (i in 1..1000) {
                    val nextHash = calculateHash(index + i, part2)
                    val quintupletChars = hasQuintupletChar(nextHash)
                    if (quintupletChars.contains(tripletChar)) {
                        foundKeys++
                        break
                    }
                }
            }
            index++
        }
        println("Index of 64th key: ${index - 1}")
    }

    fun findTripletChar(hash: String): Char? {
        for (i in 0 until hash.length - 2) {
            if (hash[i] == hash[i + 1] && hash[i] == hash[i + 2]) {
                return hash[i]
            }
        }
        return null
    }

    fun hasQuintupletChar(hash: String): Set<Char> {
        val quintuplets = mutableSetOf<Char>()
        for (i in 0 until hash.length - 4) {
            if (hash[i] == hash[i + 1] && hash[i] == hash[i + 2] && hash[i] == hash[i + 3] && hash[i] == hash[i + 4]) {
                quintuplets.add(hash[i])
            }
        }
        return quintuplets
    }

    @OptIn(ExperimentalStdlibApi::class)
    fun calculateHash(index: Int, part2: Boolean): String {
        if (index < hashCache.size) return hashCache[index]

        var hash = hasher.digest("$input$index".toByteArray()).toHexString()
        if (!part2) {
            hashCache.add(hash)
        } else {
            repeat(2016) {
                hash = hasher.digest(hash.toByteArray()).toHexString()
            }
            hashCache.add(hash)
        }
        return hash
    }

    fun solve2() {
        calculate(part2 = true)
    }
}