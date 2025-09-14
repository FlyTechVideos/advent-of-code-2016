package day7

class Day7 {

    private val input = InputReader.readInput(7, test = false)

    fun solve1() {
        val abba = ('a'..'z').flatMap { outer ->
            ('a'..'z').mapNotNull { inner -> if (outer != inner) "$outer$inner$inner$outer" else null }
        }.map {
            Pair(
                "$it\\w*(?!\\w*])".toRegex(),
                "\\[\\w*$it\\w*]".toRegex()
            )
        }

        println(input.count {
            abba.any { (positive, _) -> positive.containsMatchIn(it) } && abba.none { (_, negative) -> negative.containsMatchIn(it) }
        })
    }

    fun solve2() {
        val ababab = ('a'..'z').flatMap { outer ->
            ('a'..'z').mapNotNull { inner -> if (outer != inner) Pair("$outer$inner$outer", "$inner$outer$inner") else null }
        }.map { (aba, bab) ->
            Pair(
                "$aba\\w*(?!\\w*])".toRegex(),
                "\\[\\w*$bab\\w*]".toRegex()
            )
        }

        println(input.count {
            ababab.any { (aba, bab) -> aba.containsMatchIn(it) && bab.containsMatchIn(it) }
        })
    }
}