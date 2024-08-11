package ch.yiming.project.model

class Enemy(var x: Double, val y: Double, val speed: Double) {

  def move(): Unit = {
    x -= speed
  }

  def isOutOfView: Boolean = x < -50
}
