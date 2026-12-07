package day21.part2

import java.io.File

fun main() {
  val program = File("input.txt").readLines().get(0)
  val optimizedOrder = arrayOf('r', 'v', 'b', 'g', 'y', 'o')

  val optimizedProgram = program.toList().sortedBy { optimizedOrder.indexOf(it) }.joinToString("")
  println(optimizedProgram)
  println(countRoboterDistanceTravelled(optimizedProgram))
}

fun countRoboterDistanceTravelled(program: String): Int {
  val waypoints = "roygbv"
  var distanceTravelled = 0
  var currentPosition = 0

  for (goal in program) {
    val index = waypoints.indexOf(goal)
    println(
            "Distance traveled $distanceTravelled. Currently at $currentPosition, next goal $goal at $index"
    )
    if (index <= currentPosition) {
      val remainingDistanceToEnd = waypoints.length - currentPosition
      distanceTravelled += remainingDistanceToEnd + index
      currentPosition = index
    } else {
      distanceTravelled += index - currentPosition
      currentPosition = index
    }
  }

  return distanceTravelled
}
