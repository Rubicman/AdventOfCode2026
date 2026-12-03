package day03

import solution

fun main() = solution { lines ->
  var result = 0

  for (i1 in lines.indices) {
    for (j1 in lines[i1].indices) {
      if (lines[i1][j1] != '#') continue

      for (i2 in 0..i1) {
        for (j2 in 0..<j1) {
          val di = i1 - i2
          val dj = j1 - j2

          val points = listOf(i2 to j2, i2 + dj to j2 - di, i1 + dj to j1 - di)
          if (points.all { (i, j) -> i in lines.indices && j in lines[i].indices && lines[i][j] == '#' }) result++
        }
      }
    }
  }

  println(result)
}