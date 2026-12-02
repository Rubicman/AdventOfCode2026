package day01

import solution

fun main() = solution { lines ->
  lines
    .map { it.toLong() }
    .groupBy { it }
    .map { (key, list) -> key to list.size }
    .sortedByDescending { it.second }
    .take(3)
    .fold(1L) {acc, (id, _) -> acc * id }
    .let(::println)
}