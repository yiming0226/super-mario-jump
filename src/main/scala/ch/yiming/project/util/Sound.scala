package ch.yiming.project.util

import scalafx.scene.media.{Media, MediaPlayer}

object Sound {
  private var mediaPlayer: Option[MediaPlayer] = None

  def playBackgroundMusic(): Unit = {
    val musicFilePath = "/sound/overworldSoundtrack.mp3"
    val musicFile = getClass.getResource(musicFilePath)

    if (musicFile != null) {
      val media = new Media(musicFile.toURI.toString)
      val player = new MediaPlayer(media) {
        volume = 0.5
      }

      player.setOnEndOfMedia(() => player.seek(javafx.util.Duration.ZERO))

      mediaPlayer = Some(player)
      player.play()
    } else {
      println(s"Error: Music file not found at $musicFilePath")
    }
  }

}
