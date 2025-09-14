package day11

import java.util.PriorityQueue

class Day11 {

    private val test = false
    private val parsedState = parse()

    fun solve1() {
        val initialState = parsedState
        calculate(initialState)
    }

    fun parse(): State {
        val generators: List<MutableList<Generator>> = listOf(
            mutableListOf(), mutableListOf(), mutableListOf(), mutableListOf()
        )
        val microchips: List<MutableList<Microchip>> = listOf(
            mutableListOf(), mutableListOf(), mutableListOf(), mutableListOf()
        )

        InputReader.readInput(11, test = test).dropLast(1).mapIndexed { i, str ->
            val rawListing = str.split(" contains a ")[1].dropLast(1)
            rawListing.split(", (and )?a ".toRegex()).forEach { item ->
                when {
                    item.contains("generator") -> generators[i].add(Generator(item.dropLast(10)))
                    item.contains("microchip") -> microchips[i].add(Microchip(item.dropLast(21)))
                }
            }
        }

        return State(generators, microchips, elevatorFloor = 0, cost = 0)
    }

    private fun calculate(initialState: State) {
        val visited = mutableSetOf<String>()
        val queue = PriorityQueue(compareBy<State> { it.cost })
        queue.add(initialState)

        while (queue.isNotEmpty()) {
            val currentState = queue.remove()

            if (currentState.isFinal()) {
                println("Cost: ${currentState.cost}")
                return
            }

            val checksum = currentState.checksum()
            if (checksum in visited) continue
            visited.add(checksum)

            val nextStates = currentState.goUp() + currentState.goDown()
            nextStates.forEach { queue.add(it) }
        }

        println("¯\\_(ツ)_/¯")
    }

    fun solve2() {
        val initialState = parsedState.copy(
            generators = listOf(
                parsedState.generators[0] + listOf(Generator("elerium"), Generator("dilithium")),
                parsedState.generators[1].toMutableList(),
                parsedState.generators[2].toMutableList(),
                parsedState.generators[3].toMutableList()
            ),
            microchips = listOf(
                parsedState.microchips[0] + listOf(Microchip("elerium"), Microchip("dilithium")),
                parsedState.microchips[1].toMutableList(),
                parsedState.microchips[2].toMutableList(),
                parsedState.microchips[3].toMutableList()
            )
        )
        calculate(initialState)
    }

    data class Generator(val name: String) {
        override fun toString() = "$name-G"
    }

    data class Microchip(val compatibleWith: String) {
        override fun toString() = "$compatibleWith-M"
    }

    data class State(
        val generators: List<List<Generator>>,
        val microchips: List<List<Microchip>>,
        val elevatorFloor: Int,
        val cost: Int,
    ) {
        fun isFinal() =
            generators[0].isEmpty() && microchips[0].isEmpty() && generators[1].isEmpty() &&
                    microchips[1].isEmpty() && generators[2].isEmpty() && microchips[2].isEmpty() &&
                    elevatorFloor == 3

        fun isValid(): Boolean {
            (0..3).forEach { i ->
                val generatorsOnFloor = generators[i]
                val microchipsOnFloor = microchips[i]

                if (generatorsOnFloor.isNotEmpty()) {
                    microchipsOnFloor.forEach { chip ->
                        if (generatorsOnFloor.none { it.name == chip.compatibleWith }) {
                            return false
                        }
                    }
                }
            }

            return true
        }

        fun goUp(): List<State> {
            if (elevatorFloor == 3) return emptyList()

            val nextFloor = elevatorFloor + 1
            val newStates = calculateNewStates(nextFloor)

            return newStates.filter { it.isValid() }
        }

        fun goDown(): List<State> {
            if (elevatorFloor == 0) return emptyList()

            val nextFloor = elevatorFloor - 1
            val newStates = calculateNewStates(nextFloor)

            return newStates.filter { it.isValid() }
        }

        private fun calculateNewStates(nextFloor: Int): List<State> {
            val newStates = mutableListOf<State>()

            newStates.addAll(moveSingleItem(nextFloor))
            newStates.addAll(moveTwoItems(nextFloor))

            return newStates
        }

        private fun moveSingleItem(nextFloor: Int): Collection<State> {
            val newStates = mutableListOf<State>()
            val currentGenerators = generators[elevatorFloor]
            val currentMicrochips = microchips[elevatorFloor]

            currentGenerators.forEach { generator ->
                val newGenerators = generators.map { it.toMutableList() }
                val newMicrochips = microchips.map { it.toMutableList() }

                newGenerators[elevatorFloor].remove(generator)
                newGenerators[nextFloor].add(generator)

                val newState = State(
                    generators = newGenerators,
                    microchips = newMicrochips,
                    elevatorFloor = nextFloor,
                    cost = cost + 1
                )
                newStates.add(newState)
            }

            currentMicrochips.forEach { microchip ->
                val newGenerators = generators.map { it.toMutableList() }
                val newMicrochips = microchips.map { it.toMutableList() }

                newMicrochips[elevatorFloor].remove(microchip)
                newMicrochips[nextFloor].add(microchip)

                val newState = State(
                    generators = newGenerators,
                    microchips = newMicrochips,
                    elevatorFloor = nextFloor,
                    cost = cost + 1
                )
                newStates.add(newState)
            }

            return newStates
        }

        private fun moveTwoItems(nextFloor: Int): Collection<State> {
            val newStates = mutableListOf<State>()
            val currentGenerators = generators[elevatorFloor]
            val currentMicrochips = microchips[elevatorFloor]

            // Move two generators
            for (i in currentGenerators.indices) {
                for (j in i + 1 until currentGenerators.size) {
                    val gen1 = currentGenerators[i]
                    val gen2 = currentGenerators[j]

                    val newGenerators = generators.map { it.toMutableList() }
                    val newMicrochips = microchips.map { it.toMutableList() }

                    newGenerators[elevatorFloor].remove(gen1)
                    newGenerators[elevatorFloor].remove(gen2)
                    newGenerators[nextFloor].add(gen1)
                    newGenerators[nextFloor].add(gen2)

                    val newState = State(
                        generators = newGenerators,
                        microchips = newMicrochips,
                        elevatorFloor = nextFloor,
                        cost = cost + 1
                    )
                    newStates.add(newState)
                }
            }

            // Move two microchips
            for (i in currentMicrochips.indices) {
                for (j in i + 1 until currentMicrochips.size) {
                    val chip1 = currentMicrochips[i]
                    val chip2 = currentMicrochips[j]

                    val newGenerators = generators.map { it.toMutableList() }
                    val newMicrochips = microchips.map { it.toMutableList() }

                    newMicrochips[elevatorFloor].remove(chip1)
                    newMicrochips[elevatorFloor].remove(chip2)
                    newMicrochips[nextFloor].add(chip1)
                    newMicrochips[nextFloor].add(chip2)

                    val newState = State(
                        generators = newGenerators,
                        microchips = newMicrochips,
                        elevatorFloor = nextFloor,
                        cost = cost + 1
                    )
                    newStates.add(newState)
                }
            }

            // Move one generator and one microchip
            currentGenerators.forEach { generator ->
                currentMicrochips.forEach { microchip ->
                    val newGenerators = generators.map { it.toMutableList() }
                    val newMicrochips = microchips.map { it.toMutableList() }
                    newGenerators[elevatorFloor].remove(generator)
                    newMicrochips[elevatorFloor].remove(microchip)
                    newGenerators[nextFloor].add(generator)
                    newMicrochips[nextFloor].add(microchip)
                    val newState = State(
                        generators = newGenerators,
                        microchips = newMicrochips,
                        elevatorFloor = nextFloor,
                        cost = cost + 1
                    )
                    newStates.add(newState)
                }
            }

            return newStates
        }

        fun checksum() = compactChecksum() /*
        originally:
        generators.joinToString("#") { it.sortedBy { it.name }.joinToString("+") } + "|" +
                microchips.joinToString("#") { it.sortedBy { it.compatibleWith }.joinToString("+") } + "|" + elevatorFloor
        */

        fun compactChecksum(): String {
            val pairs = mutableListOf<Pair<Int, Int>>()
            val allNames = (generators.flatten().map { it.name } + microchips.flatten().map { it.compatibleWith }).toSet()
            allNames.forEach { name ->
                val genFloor = generators.indexOfFirst { it.any { g -> g.name == name } }
                val chipFloor = microchips.indexOfFirst { it.any { m -> m.compatibleWith == name } }
                pairs.add(genFloor to chipFloor)
            }
            pairs.sortWith(compareBy({ it.first }, { it.second }))
            return pairs.joinToString(",") + "|$elevatorFloor"
        }
    }
}