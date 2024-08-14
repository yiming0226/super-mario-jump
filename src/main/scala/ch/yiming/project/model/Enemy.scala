package ch.yiming.project.model

import scalafx.scene.image.{Image, ImageView}

class Enemy(imagePath: String, startX: Double, startY: Double, val speed: Double) {
  val image: Image = new Image(getClass.getResourceAsStream(imagePath))
  val imageView: ImageView = new ImageView(image) {
    fitWidth = 60
    fitHeight = 60
    x = startX
    y = startY
  }

  def move(): Unit = {
    imageView.x = imageView.x() - speed
  }

  def isOutOfView: Boolean = imageView.x() < -50
}
