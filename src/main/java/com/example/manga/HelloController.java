package com.example.manga;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.io.File;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    private MediaPlayer mediaplayer;

    @FXML
    protected void onPress(){
        //IMG_0869.mp3
        System.out.println("Hi");
        Media midE = new Media(new File("src/main/resources/SOUNDS/IMG_0869.mp3").toURI().toString());

        MediaPlayer mid = new MediaPlayer(midE);
        mid.play();

    }




}