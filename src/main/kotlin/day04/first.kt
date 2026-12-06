package day04

import solution
import kotlin.ranges.IntProgression.Companion.fromClosedRange

fun tryInstruction(instruction: String, substring: String): String? {
  check(instruction.length >= substring.length)

  val newInstruction = buildString {
    for (i in substring.indices) {
      if (instruction[i] == '?') {
        append(substring[i])
      } else {
        if (substring[i] != '?' && substring[i] != instruction[i]) return null
        append(instruction[i])
      }
    }
  }

  return "$newInstruction${instruction.substring(newInstruction.length)}"
}

fun main() = solution { lines ->
  var result = 0

  lines.forEach { line ->
    mainLoop@ for (prefixLength in 1..line.length) {
      var instruction = "?".repeat(prefixLength)
      for (i in fromClosedRange(0, line.length - 1, prefixLength)) {
        instruction = tryInstruction(instruction, line.substring(i, minOf(i + prefixLength, line.length))) ?: continue@mainLoop
      }
      result += instruction.length
      break@mainLoop
    }
  }

  println(result)
}