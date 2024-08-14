package ch.yiming.project.model

import scalafx.scene.image.{Image, ImageView}

class Character(imagePath: String, val startX: Double, val startY: Double) {
  val image: Image = new Image(getClass.getResourceAsStream(imagePath))
  val imageView: ImageView = new ImageView(image) {
    fitWidth = 105
    fitHeight = 120
    x = startX
    y = startY
  }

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