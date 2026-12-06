package day05

import solution

sealed interface Instruction {
  fun apply(value: Int): Int
}

data class Append(val a: Int) : Instruction {
  override fun apply(value: Int) = value * 10 + a
}

data class Multiply(val a: Int) : Instruction {
  override fun apply(value: Int): Int = value * a
}

data class Divide(val a: Int) : Instruction {
  override fun apply(value: Int): Int = value / a
}

data class Replace(val a: Char, val b: Char) : Instruction {
  override fun apply(value: Int): Int = "$value".replace(a, b).toInt()
}

object Octal : Instruction {
  override fun apply(value: Int): Int = value.toString(8).toInt()
}

object Backspace : Instruction {
  override fun apply(value: Int): Int = value / 10
}

object Empty : Instruction {
  override fun apply(value: Int): Int = value
}

fun parseInstructions(line: String): List<Instruction> = line
  .split(" ")
  .map {
    when {
      it.contains("oct") -> Octal
      it.contains("bksp") -> Backspace
      it.contains("->") -> Replace(it[1], it[4])
      it.contains("*") -> Multiply(it[2].digitToInt())
      it.contains("/") -> Divide(it[2].digitToInt())
      else -> Append(it[1].digitToInt())
    }
  }

fun main() = solution { lines ->
  val instructions = parseInstructions(lines.first()) + Empty
  val numbers = mutableSetOf<Int>()

  for (instruction1 in instructions)
    for (instruction2 in instructions)
      for (instruction3 in instructions) {
        numbers.add(instruction3.apply(instruction2.apply(instruction1.apply(0))))
      }

  println(numbers.sum())
}