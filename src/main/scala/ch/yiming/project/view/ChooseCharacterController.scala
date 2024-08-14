package ch.yiming.project.view

import ch.yiming.project.MainApp
import scalafxml.core.macros.sfxml
import scalafx.event.ActionEvent

@sfxml
class ChooseCharacterController {

  def selectMario(event: ActionEvent): Unit = {
    MainApp.selectedCharacter = "mario"
    MainApp.showMainMenu()
  }

  def selectLuigi(event: ActionEvent): Unit = {
    MainApp.selectedCharacter = "luigi"
    MainApp.showMainMenu()
  }

  def selectYoshi(event: ActionEvent): Unit = {
    MainApp.selectedCharacter = "yoshi"
    MainApp.showMainMenu()
  }

  def selectDonkeyKong(event: ActionEvent): Unit = {
    MainApp.selectedCharacter = "donkeyKong"
    MainApp.showMainMenu()
  }
}
