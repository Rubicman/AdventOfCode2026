package day02

import solution

const val POINT_ORDER = "roygbv"

fun main() = solution { lines ->
  var distance = 0
  var currentIndex = 0

  lines.first().forEach { nextPoint ->
    val nextIndex = POINT_ORDER.indexOf(nextPoint)
    if (currentIndex >= nextIndex) distance += POINT_ORDER.length
    distance += nextIndex - currentIndex
    currentIndex = nextIndex
  }

  println(distance)
}