package com.example.transitionexample;

// To fadetransitioner der kører efter hinanden, hvor der ændres på et objekt indimellem

import javafx.animation.FadeTransition;
import javafx.animation.SequentialTransition;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

public class Eksempel3 {
    private Rectangle firkant;
    private Circle cirkel;

    public Eksempel3(Pane sc) {

        // Først tegner vi en blå cirkel og en rød firkant.
        cirkel = new Circle(50, 150, 50);
        cirkel.setFill(Color.BLUE);
        firkant = new Rectangle(100, 100, 100, 100);
        firkant.setFill(Color.RED);

        // Lav fad transition til hver af figurerne
        FadeTransition f = new FadeTransition(Duration.seconds(1), firkant);
        f.setToValue(0);
        FadeTransition c = new FadeTransition(Duration.seconds(1), cirkel);
        c.setToValue(0);
        // Når c er færdig startes lavNoget
        c.setOnFinished(e -> lavNoget(f));

        // Start c - den vil når den er færdig starte lavNoget
        c.play();

        sc.getChildren().addAll(cirkel, firkant);
    }

    private void lavNoget(FadeTransition f) {
        // Skift farve på firkanten
        firkant.setFill(Color.BLACK);
        // Start transitionen der fade firkanten væk
        f.play();
    }
}
