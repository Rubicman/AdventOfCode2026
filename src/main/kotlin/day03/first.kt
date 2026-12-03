package day03

import solution

fun main() = solution { lines ->
  var result = 0

  for (i in lines.indices) {
    for (j in lines[i].indices) {
      if (lines[i][j] != '#') continue

      for (k in 1..minOf(i, j)) {
        val points = listOf(lines[i][j - k], lines[i - k][j], lines[i - k][j - k])
        if (points.all { it == '#' }) result++
      }
    }
  }

  println(result)
}