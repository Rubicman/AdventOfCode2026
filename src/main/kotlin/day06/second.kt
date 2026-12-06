package day06

import solution

val coordinates = mapOf(
  "1" to (47 to 30),
  "2" to (29 to 59),
  "3" to (56 to 35),
)
val targetId = "2026"

fun getCoordinates(target: String, positions: Map<String, Pair<Int, Int>>, swap: Boolean = false): Pair<Int, Int> {
  var di = positions.getValue(target).first - positions.getValue("1").first
  var dj = positions.getValue(target).second - positions.getValue("1").second

  if (swap) {
    di = dj.also { dj = di }
  }

  return coordinates.getValue("1").first + di to coordinates.getValue("1").second + dj
}

fun main() = solution { lines ->
  val grid = buildGrid(lines)
  var positions = mutableMapOf<String, Pair<Int, Int>>()

  for (i in grid.indices) {
    for (j in grid[i].indices) {
      if (grid[i][j] == targetId || grid[i][j] in coordinates) {
        positions[grid[i][j]] = i to j
      }
    }
  }

  if ((positions.getValue("1").first > positions.getValue("2").first
      && coordinates.getValue("1").first < coordinates.getValue("2").first) ||
    (positions.getValue("1").first < positions.getValue("2").first
      && coordinates.getValue("1").first > coordinates.getValue("2").first)
  ) {
    positions = positions.mapValues { (_, point) -> (grid.size - point.first - 1) to point.second }.toMutableMap()
  }

  if ((positions.getValue("1").second > positions.getValue("2").second
      && coordinates.getValue("1").second < coordinates.getValue("2").second) ||
    (positions.getValue("1").second < positions.getValue("2").second
      && coordinates.getValue("1").second > coordinates.getValue("2").second)
  ) {
    positions = positions.mapValues { (_, point) -> point.first to (grid[0].size - 1 - point.second) }.toMutableMap()
  }

  val swap = getCoordinates("3", positions) != coordinates.getValue("3")
  val (x, y) = getCoordinates(targetId, positions, swap)

  println("$x,$y")
}