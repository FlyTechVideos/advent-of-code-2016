package day5

import java.security.MessageDigest

class Day5 {

    private val input = InputReader.readInput(5, test = false)[0]
    private val hasher = MessageDigest.getInstance("MD5")

    @OptIn(ExperimentalStdlibApi::class)
    fun solve1() {
        var id = 0
        var password = ""
        while (true) {
            val hash = hasher.digest("$input$id".toByteArray()).toHexString()
            if (hash.startsWith("00000")) {
                password += hash[5]
                if (password.length == 8) break
            }
            id++
        }
        println(password)
    }

    @OptIn(ExperimentalStdlibApi::class)
    fun solve2() {
        var id = 0
        val password = "________".toCharArray()
        while (true) {
            val hash = hasher.digest("$input$id".toByteArray()).toHexString()
            if (hash.startsWith("00000")) {
                if (hash[5] in '0'..'7' && password[hash[5].digitToInt()] == '_') {
                    password[hash[5].digitToInt()] = hash[6]
                    if (!password.contains('_')) break
                }
            }
            id++
        }
        println(password.joinToString(""))
    }
}