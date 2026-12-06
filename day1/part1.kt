package day1.part1

import java.io.File

fun main() {
  val lines = File("input.txt").readLines()

  val countOfInventoryItems = lines.groupingBy { it.toString() }.eachCount()

  val inventoryItemsWithMaxCount =
          countOfInventoryItems.entries.sortedByDescending { it.value }.take(3).map {
            it.key.toInt()
          }
  println(inventoryItemsWithMaxCount.fold(1L) { result, number -> result * number })
}
