package ch.yiming.project.util

import scalafx.scene.media.{Media, MediaPlayer}

object Sound {
  private var mediaPlayer: Option[MediaPlayer] = None

  def playBackgroundMusic(): Unit = {
    // Path to the MP3 file in the resources folder
    val musicFilePath = "/sound/overworldSoundtrack.mp3"
    val musicFile = getClass.getResource(musicFilePath)

    if (musicFile != null) {
      val media = new Media(musicFile.toURI.toString)
      val player = new MediaPlayer(media) {
        volume = 0.5 // Adjust volume as needed
      }

      // Loop the music indefinitely
      player.setOnEndOfMedia(() => player.seek(javafx.util.Duration.ZERO))

      mediaPlayer = Some(player)
      player.play() // Start playing the music
    } else {
      println(s"Error: Music file not found at $musicFilePath")
    }
  }

}
