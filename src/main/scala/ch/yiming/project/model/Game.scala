package ch.yiming.project.model

import ch.yiming.project.MainApp
import ch.yiming.project.MainApp.stage
import scalafx.Includes._
import scalafx.animation.AnimationTimer
import scalafx.application.Platform
import scalafx.scene.Scene
import scalafx.scene.control.Alert.AlertType
import scalafx.scene.control.{Alert, ButtonType}
import scalafx.scene.image.{Image, ImageView}
import scalafx.scene.input.{KeyCode, KeyEvent}
import scalafx.scene.text.Text

object Game {

  val WindowWidth = 800
  val WindowHeight = 400
  val GroundY = WindowHeight - 20
  val enemyInterval = 40000000000L  // 4 seconds
  var enemySpeed = 7.0
  var gameLoop: AnimationTimer = _
  var enemies = Seq.empty[Enemy]
  var score = 0

  def createGameScene(selectedCharacter: String): Scene = new Scene(WindowWidth, WindowHeight) {
    val backgroundImage = new Image(getClass.getResourceAsStream("/images/inGameBackground.png"))
    val background = new ImageView(backgroundImage) {
      fitWidth = WindowWidth
      fitHeight = WindowHeight
    }

    val character = new Character(s"/images/$selectedCharacter.png", 50, GroundY - 120)

    val scoreText = new Text {
      x = 10
      y = 30
      text = s"Score: $score"
    }

    content = Seq(background, character.imageView, scoreText)

    onKeyPressed = (event: KeyEvent) => event.code match {
      case KeyCode.Space => character.jump()
      case _ =>
    }

    def spawnEnemy(): Unit = {
      val enemy = new Enemy("/images/goomba.png", WindowWidth, GroundY - 60, enemySpeed)
      enemies = enemies :+ enemy
      content += enemy.imageView
    }

    def moveEnemies(): Unit = {
      enemies.foreach(_.move())
      enemies = enemies.filterNot(_.isOutOfView)
      enemies.foreach { enemy =>
        if (enemy.isOutOfView) {
          content -= enemy.imageView
        }
      }
    }

    def checkCollisions(): Unit = {
      enemies.foreach { enemy =>
        val characterBounds = character.imageView.boundsInParent()
        val enemyBounds = enemy.imageView.boundsInParent()
        if (characterBounds.intersects(enemyBounds)) {
          gameOver()
        }
      }
    }

    def updateScore(): Unit = {
      score += 1
      scoreText.text = s"Score: $score"
    }

    private def gameOver(): Unit = {
      gameLoop.stop()
      Platform.runLater {
        val alert = new Alert(AlertType.Information) {
          initOwner(stage)
          title = "Game Over"
          headerText = "Game Over"
          contentText = s"Your Score: $score"
          buttonTypes = Seq(new ButtonType("Retry"), new ButtonType("Exit"))
        }

        alert.showAndWait().foreach {
          case retryButton if retryButton == alert.buttonTypes.head => MainApp.startGame()
          case _ => MainApp.showMainMenu()
        }
      }
    }

    var lastEnemyTime = 0L
    var timeSinceLastEnemy = 0L
    gameLoop = AnimationTimer { now =>
      val elapsedTime = now - lastEnemyTime
      timeSinceLastEnemy += elapsedTime

      character.update()
      moveEnemies()

      if (timeSinceLastEnemy > enemyInterval) {
        spawnEnemy()
        lastEnemyTime = now
        timeSinceLastEnemy = 0
      }

      checkCollisions()
      updateScore()
    }

    gameLoop.start()
  }

  def startGame(selectedCharacter: String): Unit = {
    score = 0
    enemies = Seq.empty[Enemy]
  }
}
