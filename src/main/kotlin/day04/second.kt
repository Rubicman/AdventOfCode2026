package day04

import solution
import kotlin.ranges.IntProgression.Companion.fromClosedRange

fun main() = solution { lines ->
  val line = lines.joinToString("")
  mainLoop@ for (prefixLength in 1..line.length) {
    var instruction = "?".repeat(prefixLength)
    for (i in fromClosedRange(0, line.length - 1, prefixLength)) {
      instruction = tryInstruction(instruction, line.substring(i, minOf(i + prefixLength, line.length))) ?: continue@mainLoop
    }
    println(instruction.length)
    break@mainLoop
  }
}