package day25

class Day25 {

    private val input = InputReader.readInput(25, test = false)
        .map { Instruction.parse(it) }

    fun solve1() {
        (0..2147483647).forEach { seed ->
            val memory = mutableMapOf<Register, Int>()
            memory[Register.A] = seed
            var programCounter = 0
            var output = ""
            while (programCounter < input.size && output.length < 20) {
                val next = input[programCounter]
                programCounter += next.execute(memory)
                if (next is Out) {
                    output += memory[Register.OUT]
                }
            }
            if (output == "01010101010101010101") {
                println("Found seed (most probably): $seed")
                return
            }
        }
    }

    fun solve2() {
        println("Merry Christmas! 🎅🎄")
    }

    enum class Register {
        A, B, C, D, OUT
    }
    sealed class Instruction {
        companion object {
            fun parse(line: String): Instruction {
                val parts = line.split(" ")
                return when (parts[0]) {
                    "cpy" -> Cpy(parts[1], Register.valueOf(parts[2].uppercase()))
                    "inc" -> Inc(Register.valueOf(parts[1].uppercase()))
                    "dec" -> Dec(Register.valueOf(parts[1].uppercase()))
                    "jnz" -> Jnz(parts[1], parts[2].toInt())
                    "out" -> Out(parts[1])
                    else -> throw IllegalArgumentException("Unknown instruction: $line")
                }
            }
        }

        abstract fun execute(memory: MutableMap<Register, Int>): Int
    }
    data class Cpy(val value: String, val register: Register) : Instruction() {
        override fun execute(memory: MutableMap<Register, Int>): Int {
            val intValue = value.toIntOrNull() ?: memory.getOrDefault(Register.valueOf(value.uppercase()), 0)
            memory[register] = intValue
            return 1
        }
    }
    data class Inc(val register: Register) : Instruction() {
        override fun execute(memory: MutableMap<Register, Int>): Int {
            memory[register] = memory.getOrDefault(register, 0) + 1
            return 1
        }
    }
    data class Dec(val register: Register) : Instruction() {
        override fun execute(memory: MutableMap<Register, Int>): Int {
            memory[register] = memory.getOrDefault(register, 0) - 1
            return 1
        }
    }
    data class Jnz(val value: String, val offset: Int) : Instruction() {
        override fun execute(memory: MutableMap<Register, Int>): Int {
            val intValue = value.toIntOrNull() ?: memory.getOrDefault(Register.valueOf(value.uppercase()), 0)
            return if (intValue != 0) offset else 1
        }
    }
    data class Out(val value: String) : Instruction() {
        override fun execute(memory: MutableMap<Register, Int>): Int {
            val intValue = value.toIntOrNull() ?: memory.getOrDefault(Register.valueOf(value.uppercase()), 0)
            memory[Register.OUT] = intValue
            return 1
        }
    }
}