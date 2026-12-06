package day05

import solution

fun main() = solution { lines ->
  val instructions = parseInstructions(lines.first())
  val numbers = mutableSetOf<Int>()
  val stack = ArrayDeque(listOf(0))

  while (stack.isNotEmpty()) {
    val value = stack.removeFirst()
    if (value in numbers) continue
    numbers.add(value)

    for (instruction in instructions) {
      val newValue = instruction.apply(value)
      if (newValue < 10_000) stack.add(newValue)
    }
  }

  println(numbers.sum())
}