package ch.yiming.project.model

class Enemy(val imagePath: String, val startX: Double, val startY: Double, val speed: Double) extends GameEntity {

  imageView.fitWidth = 60
  imageView.fitHeight = 60

  override def move(): Unit = {
    imageView.x = imageView.x() - speed
  }

  def isOutOfView: Boolean = imageView.x() < -50
}
