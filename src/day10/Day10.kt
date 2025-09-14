package day10

class Day10 {

    private val test = false
    private val input = InputReader.readInput(10, test = test)
    private val targetLow = if (test) 2 else 17
    private val targetHigh = if (test) 5 else 61

    private val bots = mutableMapOf<Int, Bot>().withDefault { Bot(it) }
    private val outputs = mutableMapOf<Int, Int>()

    private val allBotsThatEverHeldHigh = mutableSetOf<Int>()
    private val allBotsThatEverHeldLow = mutableSetOf<Int>()

    fun solve1() {
        run()
        println(allBotsThatEverHeldLow.intersect(allBotsThatEverHeldHigh))
    }

    private fun run() {
        val instructionQueue = ArrayDeque(input)
        while (instructionQueue.isNotEmpty()) {
            val line = instructionQueue.removeFirst()

            val parts = line.split(" ")
            if (parts[0] == "value") {
                val chip = parts[1].toInt()
                val botId = parts[5].toInt()
                bots[botId] = bots.getValue(botId).receiveChip(chip)

                if (chip == targetLow) {
                    allBotsThatEverHeldLow.add(botId)
                }
                if (chip == targetHigh) {
                    allBotsThatEverHeldHigh.add(botId)
                }

            } else if (parts[0] == "bot") {
                val botId = parts[1].toInt()
                val lowTargetType = parts[5]
                val lowTargetId = parts[6].toInt()
                val highTargetType = parts[10]
                val highTargetId = parts[11].toInt()

                val bot = bots.getValue(botId)
                if (bot.higherChip != null && bot.lowerChip != null) {
                    if (lowTargetType == "bot") {
                        bots[lowTargetId] = bots.getValue(lowTargetId).receiveChip(bot.lowerChip)
                        if (bot.lowerChip == targetLow) {
                            allBotsThatEverHeldLow.add(lowTargetId)
                        }
                        if (bot.lowerChip == targetHigh) {
                            allBotsThatEverHeldHigh.add(lowTargetId)
                        }
                    } else {
                        outputs[lowTargetId] = bot.lowerChip
                    }
                    if (highTargetType == "bot") {
                        bots[highTargetId] = bots.getValue(highTargetId).receiveChip(bot.higherChip)
                        if (bot.higherChip == targetLow) {
                            allBotsThatEverHeldLow.add(highTargetId)
                        }
                        if (bot.higherChip == targetHigh) {
                            allBotsThatEverHeldHigh.add(highTargetId)
                        }
                    } else {
                        outputs[highTargetId] = bot.higherChip
                    }
                    bots[botId] = Bot(botId)
                } else {
                    instructionQueue.addLast(line)
                }
            }
        }
    }

    fun solve2() {
        run()
        println(outputs[0]!! * outputs[1]!! * outputs[2]!!)
    }

    data class Bot(val id: Int, val higherChip: Int? = null, val lowerChip: Int? = null) {
        fun receiveChip(chip: Int): Bot {
            return if (higherChip == null) {
                this.copy(higherChip = chip)
            } else if (lowerChip == null) {
                if (chip > higherChip) {
                    this.copy(lowerChip = higherChip, higherChip = chip)
                } else {
                    this.copy(lowerChip = chip)
                }
            } else {
                throw IllegalStateException("Bot $id already has two chips: $higherChip and $lowerChip")
            }
        }
    }
}