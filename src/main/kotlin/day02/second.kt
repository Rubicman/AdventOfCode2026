package day02

import solution

val BEST_ORDER = "rvbgyo"

fun main() = solution { lines ->
  var distance = 0
  var currentIndex = 0

  lines.first()
    .toCharArray()
    .sortedBy { BEST_ORDER.indexOf(it) }
    .forEach { nextPoint ->
      val nextIndex = POINT_ORDER.indexOf(nextPoint)
      if (currentIndex >= nextIndex) distance += POINT_ORDER.length
      distance += nextIndex - currentIndex
      currentIndex = nextIndex
    }

  println(distance)
//  val existingPoints = mutableSetOf(POINT_ORDER.first())
//  var distance = 0
//
//  lines.first().forEach { nextPoint ->
//    if (nextPoint in existingPoints) {
//      distance += POINT_ORDER.length
//    } else {
//      existingPoints.add(nextPoint)
//    }
//  }
//
//  distance += (POINT_ORDER.length - 1) * 5 - (POINT_ORDER.length - existingPoints.size) * 6
//
//  println(distance)
}