package day08

import solution

fun main() = solution { lines ->
  val seed = lines[0].split(": ")[1]
  val offset = lines[1].split(": ")[1].toInt() - 1
  val length = lines[2].split(": ")[1].toInt()

  var password = seed
  var n = 0
  while (password.length < offset + length) {
    n++
    password += password.substring(n - 1, 2 * n - 1).reversed()
  }

  println(password.substring(offset, offset + length))
}