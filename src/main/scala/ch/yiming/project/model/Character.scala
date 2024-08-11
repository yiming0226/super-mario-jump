package ch.yiming.project.model

class Character(val startX: Double, val startY: Double) {
  var x: Double = startX
  var y: Double = startY

  var isJumping = false
  var jumpVelocity = 0.0
  val groundY = startY

  def jump(): Unit = {
    if (!isJumping) {
      isJumping = true
      jumpVelocity = -10
    }
  }

  def update(): Unit = {
    if (isJumping) {
      y += jumpVelocity
      jumpVelocity += 0.5
      if (y >= groundY) {
        y = groundY
        isJumping = false
        jumpVelocity = 0.0
      }
    }
  }
}
