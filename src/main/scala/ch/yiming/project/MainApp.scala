package ch.yiming.project

import ch.yiming.project.model.Game
import ch.yiming.project.util.Sound
import scalafx.application.JFXApp
import scalafx.application.JFXApp.PrimaryStage
import scalafx.scene.Scene
import scalafx.Includes._
import scalafxml.core.{FXMLLoader, NoDependencyResolver}
import javafx.{scene => jfxs}
import scalafx.scene.image.Image

object MainApp extends JFXApp {

  var selectedCharacter: String = "mario" // Default character

  val rootResource = getClass.getResource("view/RootLayout.fxml")
  val loader = new FXMLLoader(rootResource, NoDependencyResolver)
  loader.load()
  val roots = loader.getRoot[jfxs.layout.BorderPane]

  stage = new PrimaryStage {
    title = "Super Mario Jump"
    icons += new Image(getClass.getResourceAsStream("/images/gameIcon.png"))
    scene = new Scene {
      root = roots
    }
  }

  def showMainMenu(): Unit = {
    val resource = getClass.getResource("view/MainMenu.fxml")
    val loader = new FXMLLoader(resource, NoDependencyResolver)
    loader.load()
    val root = loader.getRoot[jfxs.layout.AnchorPane]
    val scene = new Scene(root)
    stage.setScene(scene)
    stage.show()
  }

  def startGame(): Unit = {
    Game.startGame(selectedCharacter)
    stage.scene = Game.createGameScene(selectedCharacter)
  }

  def selectCharacter(): Unit = {
    val resource = getClass.getResource("view/ChooseCharacter.fxml")
    val loader = new FXMLLoader(resource, NoDependencyResolver)
    loader.load()
    val root = loader.getRoot[jfxs.layout.AnchorPane]
    stage.scene = new Scene(root)
  }

  showMainMenu()
    Sound.playBackgroundMusic()
}
