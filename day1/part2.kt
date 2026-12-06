package day1.part2

import java.io.File

fun main() {
  val lines = File("input.txt").readLines()

  val countOfInventoryItems = lines.groupingBy { it.toString() }.eachCount()

  val inventoryItemsWithMinCount =
          countOfInventoryItems.entries.sortedBy { it.value }.take(3).map { it.key.toInt() }
  println(inventoryItemsWithMinCount.fold(1L) { result, number -> result * number })
}
