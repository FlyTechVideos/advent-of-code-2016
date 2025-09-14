package day23

import Assert.Companion.assertThat
import kotlin.text.uppercase

class Day23 {

    private val testInput = InputReader.readInput(23, test = true)
        .map { Instruction.parse(it) }
        .toMutableList()
    private val input = InputReader.readInput(23, test = false)
        .map { Instruction.parse(it) }
        .toMutableList()

    fun solve1() {
        assertThat(run(testInput)).isEqualTo(3)
        println("Test 1 passed. Calculating real input...")
        println(run(input, mutableMapOf(Register.A to 7)))
    }

    private fun run(input: MutableList<Instruction>, memory: MutableMap<Register, Int> = mutableMapOf()): Int? {
        var counter = 0
        while (counter < input.size) {
            val next = input[counter]
            val ctx = Context(memory, counter, input)
            counter += next.execute(ctx)
        }
        return memory[Register.A]
    }

    fun solve2() {
        println("Part 2. Warning: SLOW! (Will take several minutes)")
        println(run(input, mutableMapOf(Register.A to 12)))
    }

    enum class Register {
        A, B, C, D;

        companion object {
            fun valueOfOrNull(name: String): Register? {
                return try {
                    valueOf(name.uppercase())
                } catch (e: IllegalArgumentException) {
                    null
                }
            }
        }
    }
    sealed class Instruction {
        companion object {
            fun parse(line: String): Instruction {
                val parts = line.split(" ")
                return when (parts[0]) {
                    "cpy" -> Cpy(parts[1], parts[2].uppercase())
                    "inc" -> Inc(parts[1].uppercase())
                    "dec" -> Dec(parts[1].uppercase())
                    "jnz" -> Jnz(parts[1], parts[2])
                    "tgl" -> Tgl(parts[1])
                    else -> throw IllegalArgumentException("Unknown instruction: $line")
                }
            }
        }

        abstract fun execute(ctx: Context): Int
        fun resolve(ctx: Context, value: String): Int? {
            val literal = value.toIntOrNull()
            if (literal != null) return literal

            val register = Register.valueOfOrNull(value)
            if (register != null) return ctx.memory.getOrDefault(register, 0)

            return null
        }
    }
    data class Cpy(val value: String, val register: String) : Instruction() {
        override fun execute(ctx: Context): Int {
            val parsedRegister = Register.valueOfOrNull(register) ?: return 1
            ctx.memory[parsedRegister] = resolve(ctx, value) ?: return 1
            return 1
        }
    }
    data class Inc(val register: String) : Instruction() {
        override fun execute(ctx: Context): Int {
            val parsedRegister = Register.valueOfOrNull(register) ?: return 1
            ctx.memory[parsedRegister] = ctx.memory.getOrDefault(parsedRegister, 0) + 1
            return 1
        }
    }
    data class Dec(val register: String) : Instruction() {
        override fun execute(ctx: Context): Int {
            val parsedRegister = Register.valueOfOrNull(register) ?: return 1
            ctx.memory[parsedRegister] = ctx.memory.getOrDefault(parsedRegister, 0) - 1
            return 1
        }
    }
    data class Jnz(val value: String, val offset: String) : Instruction() {
        override fun execute(ctx: Context): Int {
            val resolvedValue = resolve(ctx, value) ?: return 1
            val resolvedOffset = resolve(ctx, offset) ?: return 1

            return if (resolvedValue != 0) resolvedOffset else 1
        }
    }
    data class Tgl(val value: String) : Instruction() {
        override fun execute(ctx: Context): Int {
            val intValue = resolve(ctx, value) ?: return 1
            if (intValue == 0) return 1

            val newIndex = ctx.counter + intValue
            if (newIndex >= ctx.input.size) return 1

            val target = ctx.input[newIndex]
            val newInstruction = when (target) {
                is Inc -> Dec(target.register)
                is Dec -> Inc(target.register)
                is Tgl -> Inc(target.value)
                is Jnz -> Cpy(target.value, target.offset)
                is Cpy -> Jnz(target.value, target.register)
            }
            ctx.input[newIndex] = newInstruction
            return 1
        }
    }
    data class Context(val memory: MutableMap<Register, Int>, val counter: Int, val input: MutableList<Instruction>)
}