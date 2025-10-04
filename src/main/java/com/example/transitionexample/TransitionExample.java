package com.example.transitionexample;

/*************
 * Eksempel på hvorledes transitioner kan kombineres, så de
 * kører samtidigt eller efter hinanden i kombination med pauser.
 *
 * Eksamplerne skal køres hver for sig!
 */

import javafx.animation.FadeTransition;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;

public class TransitionExample extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        Pane scenegraf = new Pane();

        // Nedenstående eksempler er beregnet til at køre én af gangen...

        // To fadetransitioner der kører samtidigt
        new Eksempel1(scenegraf);

        // To fadetransitioner der kører en efter en (med Sequentialtransition)
        //new Eksempel2(scenegraf);

        // To fadetransitioner der kører efter hinanden, hvor der ændres på et objekt indimellem
        //new Eksempel3(scenegraf);

        // To fadetransitioner der kører efter hinanden med pause indimellem
        //new Eksempel4(scenegraf);

        // Start med at holde pause i 2 sek. og fade derefter så figurene
        //new Eksempel5(scenegraf);

        Scene scene = new Scene(scenegraf, 320, 240);
        stage.setTitle("TransitionsEksempel");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}