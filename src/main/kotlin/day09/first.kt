package day09

import day09.Direction.*
import safeGet
import solution

const val HORIZONTAL_MULTIPLIER = 1_000
const val VERTICAL_MULTIPLIER = 1

enum class Direction {
  TOP, BOTTOM, LEFT, RIGHT
}

interface Trace {
  val directions: Set<Direction>

  operator fun get(direction: Direction) = direction in directions

  val symbol: Char
  val price: Long
}

object Vertical : Trace {
  override val directions = setOf(TOP, BOTTOM)
  override val symbol = '|'
  override val price = 2L
}

object Horizontal : Trace {
  override val directions = setOf(LEFT, RIGHT)
  override val symbol = '-'
  override val price = 3L
}

object BottomRight : Trace {
  override val directions = setOf(BOTTOM, RIGHT)
  override val symbol = 'F'
  override val price = 5L
}

object BottomLeft : Trace {
  override val directions = setOf(BOTTOM, LEFT)
  override val symbol = '7'
  override val price = 7L
}

object TopRight : Trace {
  override val directions = setOf(TOP, RIGHT)
  override val symbol = 'L'
  override val price = 11L
}

object TopLeft : Trace {
  override val directions = setOf(TOP, LEFT)
  override val symbol = 'J'
  override val price = 13L
}

object Block : Trace {
  override val directions = emptySet<Direction>()
  override val symbol = '#'
  override val price = 0L
}

val traceMap = listOf(Vertical, Horizontal, BottomRight, BottomLeft, TopRight, TopLeft, Block).associateBy { it.symbol }

fun List<List<Char>>.safeGet(i: Int, j: Int) = traceMap[safeGet(i)?.safeGet(j) ?: '#']

fun simpleDfs(grid: List<MutableList<Char>>, i: Int, j: Int) {
  if (grid.safeGet(i, j) != null) return

  val possibleTraces = getPossibilities(grid, i, j)

  if (possibleTraces.size > 1) return

  val trace = possibleTraces.first()
  grid[i][j] = trace.symbol

  simpleDfs(grid, i, j - 1)
  simpleDfs(grid, i, j + 1)
  simpleDfs(grid, i - 1, j)
  simpleDfs(grid, i + 1, j)
}

fun getPossibilities(
  grid: List<MutableList<Char>>,
  i: Int,
  j: Int
): List<Trace> {
  grid.safeGet(i, j)?.let { return listOf(it) }

  val restrictions = mutableMapOf<Direction, Boolean>()
  grid.safeGet(i - 1, j)?.let { restrictions[TOP] = it[BOTTOM] }
  grid.safeGet(i + 1, j)?.let { restrictions[BOTTOM] = it[TOP] }
  grid.safeGet(i, j - 1)?.let { restrictions[LEFT] = it[RIGHT] }
  grid.safeGet(i, j + 1)?.let { restrictions[RIGHT] = it[LEFT] }

  val possibleTraces = (traceMap.values - Block)
    .filter { trace -> restrictions.entries.all { (key, value) -> trace[key] == value } }
  return possibleTraces
}

fun simpleDefinition(grid: List<MutableList<Char>>): Long {
  for (i in grid.indices) {
    for (j in grid[i].indices) {
      simpleDfs(grid, i, j)
    }
  }

  return calculatePrice(grid)
}

fun calculatePrice(grid: List<MutableList<Char>>): Long {
  var result = 0L

  for (i in grid.indices) {
    for (j in grid[i].indices) {
      result += (grid.safeGet(i, j)?.price ?: 0) * (i * VERTICAL_MULTIPLIER + j * HORIZONTAL_MULTIPLIER + 1)
    }
  }

  return result
}

fun main() = solution { lines ->
  val grid = lines.map { it.toCharArray().toMutableList() }
  println(simpleDefinition(grid))
}