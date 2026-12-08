package day07

import solution
import java.util.Collections.swap

operator fun Pair<Double, Double>.plus(other: Pair<Double, Double>) = first + other.first to second + other.second
operator fun Pair<Double, Double>.minus(other: Pair<Double, Double>) = first - other.first to second - other.second
operator fun Pair<Double, Double>.times(other: Double) = first * other to second * other
operator fun Pair<Double, Double>.div(other: Double) = first / other to second / other

operator fun MutableList<Double>.plus(other: MutableList<Double>): MutableList<Double> =
  mapIndexed { i, value -> value + other[i] }.toMutableList()

operator fun MutableList<Double>.minus(other: MutableList<Double>): MutableList<Double> =
  mapIndexed { i, value -> value - other[i] }.toMutableList()

operator fun MutableList<Double>.times(other: Double): MutableList<Double> =
  map { value -> value * other }.toMutableList()

operator fun MutableList<Double>.div(other: Double): MutableList<Double> =
  map { value -> value / other }.toMutableList()

fun gaus(positions: List<Position>): Map<String, Pair<Double, Double>> {
  val indexToLabel = positions.flatMap { position ->
    when (position) {
      is Absolute -> listOf(position.label)
      is Relative -> listOf(position.label, position.from)
      is Between -> listOf(position.label, position.a, position.b)
    }
  }.distinct()
  val labelToIndex = indexToLabel.withIndex().associate { it.value to it.index }

  val lines = mutableListOf<MutableList<Double>>()
  val results = mutableListOf<Pair<Double, Double>>()

  positions.forEach { position ->
    lines.add(MutableList(indexToLabel.size) { 0.0 })
    when (position) {
      is Absolute -> {
        lines.last()[labelToIndex.getValue(position.label)] = 1.0
        results.add(position.x.toDouble() to position.y.toDouble())
      }

      is Relative -> {
        lines.last()[labelToIndex.getValue(position.label)] = 1.0
        lines.last()[labelToIndex.getValue(position.from)] = -1.0
        results.add(position.x.toDouble() to position.y.toDouble())
      }

      is Between -> {
        lines.last()[labelToIndex.getValue(position.label)] = 1.0
        lines.last()[labelToIndex.getValue(position.a)] = -0.5
        lines.last()[labelToIndex.getValue(position.b)] = -0.5
        results.add(0.0 to 0.0)
      }
    }
  }

  var i = 0
  for (k in indexToLabel.indices) {
    if (lines[i][k] == 0.0) {
      var iToSwap: Int? = null
      for (t in i + 1..<lines.size) {
        if (lines[t][k] != 0.0) {
          iToSwap = t
          break
        }
      }
      if (iToSwap == null) {
        continue
      }
      swap(lines, i, iToSwap)
      swap(results, i, iToSwap)
    }

    results[i] = results[i] / lines[i][k]
    lines[i] = lines[i] / lines[i][k]

    for (t in 0..<lines.size) {
      if (t == i) continue
      results[t] = results[t] - results[i] * lines[t][k]
      lines[t] = lines[t] - lines[i] * lines[t][k]
    }

    i++
  }

  val coordinates = mutableMapOf<String, Pair<Double, Double>>()
  mainLoop@ while (i > 0) {
    i--
    var result = results[i]
    val t = lines[i].withIndex().first { (_, value) -> value != 0.0 }.index
    for (j in t + 1 ..< lines[i].size) {
      if (lines[i][j] != 0.0) {
        result += (coordinates[indexToLabel[j]] ?: continue@mainLoop) * lines[i][j]
      }
    }
    coordinates[indexToLabel[t]] = result / lines[i][t]
  }

  return coordinates
}

fun main() = solution { lines ->
  val positions = parsePositions(lines)
  val coordinates = gaus(positions)

  println(coordinates["X"])
}