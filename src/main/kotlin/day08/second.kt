package day08

import solution

const val OFFSET_BASE = 100_000_000_000_000
const val MAX_STEP = 20_000_000L

fun getStep(seed: String, end: Long): Long {
  var l = 0L
  var r = MAX_STEP
  while (r - l > 1) {
    val m = (r + l) / 2
    val passwordLength = seed.length + m * (m + 1) / 2
    if (end > passwordLength) l = m else r = m
  }
  return r
}

fun getPassword(seed: String, begin: Long, end: Long): String {
  if (end <= seed.length) return seed.substring(begin.toInt(), end.toInt())

  val step = getStep(seed, end)

  val prevPassword = getPassword(seed, step - 1, 2 * step - 1).reversed()
  val prevPasswordEnd = seed.length + step * (step + 1) / 2
  val prevPasswordBegin = prevPasswordEnd - prevPassword.length

  return if (prevPasswordBegin <= begin) {
    prevPassword.drop((begin - prevPasswordBegin).toInt()).dropLast((prevPasswordEnd - end).toInt())
  } else {
    getPassword(seed, begin, prevPasswordBegin) + prevPassword.dropLast((prevPasswordEnd - end).toInt())
  }
}

fun main() = solution { lines ->
  val seed = lines[0].split(": ")[1]
  val offset = lines[1].split(": ")[1].toInt() - 1 + OFFSET_BASE
  val length = lines[2].split(": ")[1].toInt()


  println(getPassword(seed, offset, offset + length))
}