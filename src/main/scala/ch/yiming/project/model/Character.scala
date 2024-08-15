package ch.yiming.project.model

class Character(val imagePath: String, val startX: Double, val startY: Double) extends GameEntity {

  imageView.fitWidth = 105
  imageView.fitHeight = 120

  var isJumping = false
  var jumpVelocity = 0.0
  val groundY = startY

  def jump(): Unit = {
    if (!isJumping) {
      isJumping = true
      jumpVelocity = -10
    }
  }

  override def move(): Unit = {
    if (isJumping) {
      imageView.y = imageView.y() + jumpVelocity
      jumpVelocity += 0.5
      if (imageView.y() >= groundY) {
        imageView.y = groundY
        isJumping = false
        jumpVelocity = 0.0
      }
    }
  }
}
