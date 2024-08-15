package ch.yiming.project.model

import scalafx.scene.image.{Image, ImageView}

trait GameEntity {
  val imagePath: String
  val startX: Double
  val startY: Double
  val image: Image = new Image(getClass.getResourceAsStream(imagePath))
  val imageView: ImageView = new ImageView(image) {
    x = startX
    y = startY
  }

  def move(): Unit
}