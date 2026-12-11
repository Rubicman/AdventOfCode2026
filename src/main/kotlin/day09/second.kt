package day09

import day09.Direction.*
import solution

fun neighbours(i: Int, j: Int): List<Pair<Int, Int>> = listOf(i - 1 to j, i + 1 to j, i to j - 1, i to j + 1)
fun List<MutableList<Char>>.getStart() =
  indices.flatMap { i -> this[i].indices.map { j -> i to j } }.first { (i, j) -> this[i][j] != '#' }

fun reachableCount(grid: List<MutableList<Char>>): Int {
  val start = grid.getStart()

  val visited = mutableSetOf<Pair<Int, Int>>()
  fun dfs(i: Int, j: Int) {
    if (i to j in visited) return
    if (i !in grid.indices || j !in grid[i].indices) return
    visited.add(i to j)

    val cell = grid.safeGet(i, j)
    if (cell?.get(TOP) != false && grid.safeGet(i - 1, j)?.get(BOTTOM) != false) dfs(i - 1, j)
    if (cell?.get(BOTTOM) != false && grid.safeGet(i + 1, j)?.get(TOP) != false) dfs(i + 1, j)
    if (cell?.get(LEFT) != false && grid.safeGet(i, j - 1)?.get(RIGHT) != false) dfs(i, j - 1)
    if (cell?.get(RIGHT) != false && grid.safeGet(i, j + 1)?.get(LEFT) != false) dfs(i, j + 1)
  }

  dfs(start.first, start.second)
  return visited.size
}

fun main() = solution { lines ->
  val grid = lines.map { it.toCharArray().toMutableList() }
  simpleDefinition(grid)

  val start = grid.getStart()
  val visited = mutableSetOf<Pair<Int, Int>>()
  val cellToVisit = grid.flatten().count { it != '#' }

  fun dfs(i: Int, j: Int) {
    if (i to j in visited) return
    visited.add(i to j)
    if (visited.size == cellToVisit) return

    val current = grid[i][j]
    val possibilities = getPossibilities(grid, i, j)
    for (possibility in possibilities) {
      grid[i][j] = possibility.symbol
      if (
        neighbours(i, j).any { getPossibilities(grid, it.first, it.second).isEmpty() }
        || (possibilities.size > 1 && reachableCount(grid) < cellToVisit)
      ) {
        continue
      }

      if (possibility[TOP]) dfs(i - 1, j)
      if (possibility[BOTTOM]) dfs(i + 1, j)
      if (possibility[LEFT]) dfs(i, j - 1)
      if (possibility[RIGHT]) dfs(i, j + 1)

      if (visited.size == cellToVisit) return
    }

    visited.remove(i to j)
    grid[i][j] = current
  }

  dfs(start.first, start.second)
  println(calculatePrice(grid))
}