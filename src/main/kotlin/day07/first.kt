package day07

import solution

sealed interface Position {
  val label: String
}

data class Absolute(override val label: String, val x: Int, val y: Int) : Position
data class Relative(override val label: String, val x: Int, val y: Int, val from: String) : Position
data class Between(override val label: String, val a: String, val b: String) : Position

val ABSOLUTE_REGEX = "(\\w+) is at (\\d+),(\\d+)".toRegex()
val RELATIVE_REGEX = "(\\w+) is ([+-]\\d+),([+-]\\d+) from (\\w+)".toRegex()
val BETWEEN_REGEX = "(\\w+) is between (\\w+) and (\\w+)".toRegex()

fun parsePositions(lines: List<String>): List<Position> =
  buildList {
    lines.forEach { line ->
      val prevSize = size

      ABSOLUTE_REGEX.matchEntire(line)?.let { matchResult ->
        add(
          Absolute(
            matchResult.groupValues[1],
            matchResult.groupValues[2].toInt(),
            matchResult.groupValues[3].toInt()
          )
        )
      }
      RELATIVE_REGEX.matchEntire(line)?.let { matchResult ->
        add(
          Relative(
            matchResult.groupValues[1],
            matchResult.groupValues[2].toInt(),
            matchResult.groupValues[3].toInt(),
            matchResult.groupValues[4]
          )
        )
      }
      BETWEEN_REGEX.matchEntire(line)?.let { matchResult ->
        add(
          Between(matchResult.groupValues[1], matchResult.groupValues[2], matchResult.groupValues[3])
        )
      }

      if (size != prevSize + 1) {
        throw IllegalArgumentException("Could not parse position: $line")
      }
    }
  }

fun calculateCoordinates(positions: List<Position>): Map<String, Pair<Int, Int>> {
  val positions = positions.toMutableSet()
  val coordinates = mutableMapOf<String, Pair<Int, Int>>()

  while (true) {
    val positionsToRemove = mutableSetOf<Position>()
    for (position in positions) {
      when (position) {
        is Absolute -> {
          coordinates[position.label] = position.x to position.y
          positionsToRemove.add(position)
        }

        is Relative -> {
          if (position.from in coordinates) {
            val from = coordinates.getValue(position.from)
            coordinates[position.label] = from.first + position.x to from.second + position.y
            positionsToRemove.add(position)
          }
          if (position.label in coordinates) {
            val to = coordinates.getValue(position.label)
            coordinates[position.from] = to.first - position.x to to.second - position.y
            positionsToRemove.add(position)
          }
        }

        is Between -> {
          if (position.a in coordinates && position.b in coordinates) {
            val a = coordinates.getValue(position.a)
            val b = coordinates.getValue(position.b)
            coordinates[position.label] = (a.first + b.first) / 2 to (a.second + b.second) / 2
            positionsToRemove.add(position)
          }
          if (position.label in coordinates && (position.a in coordinates || position.b in coordinates)) {
            val targetLabel = if (position.a in coordinates) position.b else position.a
            val otherLabel = if (position.a in coordinates) position.a else position.b

            val center = coordinates.getValue(position.label)
            val other = coordinates.getValue(otherLabel)
            val dx = center.first - other.first
            val dy = center.second - other.second
            coordinates[targetLabel] = center.first + dx to center.second + dy
            positionsToRemove.add(position)
          }
        }
      }
    }
    if (positionsToRemove.isEmpty()) break
    positions.removeAll(positionsToRemove)
  }

  return coordinates
}

fun main() = solution { lines ->
  val positions = parsePositions(lines)
  val coordinates = calculateCoordinates(positions)
  println(coordinates["SHOVEL"])
}