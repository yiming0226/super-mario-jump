package ch.yiming.project.view

import ch.yiming.project.MainApp
import scalafxml.core.macros.sfxml
import scalafx.event.ActionEvent
import scalafx.scene.control.Alert
import scalafx.scene.control.Alert.AlertType

@sfxml
class MainMenuController {

  def startGame(event: ActionEvent): Unit = {
    MainApp.startGame()
  }

  def selectCharacter(event: ActionEvent): Unit = {
    MainApp.selectCharacter()
  }

  def showHowToPlay(): Unit = {
    val alert = new Alert(AlertType.Information) {
      title = "How to Play"
      headerText = "How to Play"
      contentText = "1. Use the Space key to jump.\n\n2. Avoid enemy and try to achieve the highest score possible!"
    }
    alert.showAndWait()
  }
}
