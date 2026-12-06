package day06

import solution

fun buildGrid(lines: List<String>): List<List<String>> {
  val graph = mutableMapOf<String, MutableSet<String>>()

  lines.forEach { line ->
    val (from, tos) = line.split("-")
    tos.split(",").forEach { to ->
      graph.putIfAbsent(from, mutableSetOf())
      graph.putIfAbsent(to, mutableSetOf())

      graph.getValue(from).add(to)
      graph.getValue(to).add(from)
    }
  }

  val corner = graph.entries.first { (_, value) -> value.size == 2 }.key
  val grid = mutableListOf(mutableListOf(corner))

  var next = graph.getValue(corner).first()
  grid[0].add(next)
  while (graph.getValue(next).size > 2) {
    next = graph.getValue(next).filter { it != grid[0][grid[0].size - 2] }.first { graph.getValue(it).size < 4 }
    grid[0].add(next)
  }
  next = graph.getValue(corner).first { it != grid[0][1] }
  grid.add(mutableListOf(next))
  while (graph.getValue(next).size > 2) {
    next = graph.getValue(next).filter { it != grid[grid.size - 2][0] }.first { graph.getValue(it).size < 4 }
    grid.add(mutableListOf(next))
  }

  for (i in 1..<grid.size) {
    for (j in 1..<grid[0].size) {
      val point = graph
        .getValue(grid[i][j - 1])
        .intersect(
          graph
            .getValue(grid[i - 1][j])
        ).first { it != grid[i - 1][j - 1] }
      grid[i].add(point)
    }
  }

  return grid
}

fun main() = solution { lines ->
  val grid = buildGrid(lines)

  println(grid[grid.size / 2][grid[0].size / 2])
}