package day3.part1

import java.io.File

fun main() {
  val map = File("input.txt").readLines().map { it.toList() }

  var totalSquareCount = 0
  for (i in 1 until map.size) {
    var squaresOfSize = findSquareOfSize(i, map)
    println("Found $squaresOfSize squares of size $i")
    totalSquareCount += squaresOfSize
  }

  println(totalSquareCount)
}

fun findSquareOfSize(size: Int, map: List<List<Char>>): Int {
  var squareCount = 0
  for (i in 0 until map.size - size) {
    for (j in 0 until map.first().size - size) {
      if (map[i][j] == '#' &&
                      map[i + size][j] == '#' &&
                      map[i][j + size] == '#' &&
                      map[i + size][j + size] == '#'
      ) {
        squareCount++
      }
    }
  }
  return squareCount
}
