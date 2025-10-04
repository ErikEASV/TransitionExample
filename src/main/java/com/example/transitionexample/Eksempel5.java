package com.example.transitionexample;

// Start med at holde pause i 2 sek. og fade derefter så figurene

import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.animation.SequentialTransition;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

public class Eksempel5 {
    private Rectangle firkant;
    private Circle cirkel;

    public Eksempel5(Pane sc) {

        // Først tegner vi en blå cirkel og en rød firkant.
        cirkel = new Circle(50, 150, 50);
        cirkel.setFill(Color.BLUE);
        firkant = new Rectangle(100, 100, 100, 100);
        firkant.setFill(Color.RED);

        // Lav en fade transition til hver af figurene
        FadeTransition f = new FadeTransition(Duration.seconds(1), firkant);
        f.setToValue(0);
        FadeTransition c = new FadeTransition(Duration.seconds(1), cirkel);
        c.setToValue(0);

        // Lav en pausetransition
        PauseTransition pause = new PauseTransition(Duration.seconds(2));
        // Når pausen er færdig kører den lavNoget.
        pause.setOnFinished(e -> lavNoget(c, f));
        pause.play();

        sc.getChildren().addAll(firkant, cirkel);

    }

    private void lavNoget(FadeTransition c, FadeTransition f) {
        // Fade samtidigt cirkel og firkant væk
        c.play();
        f.play();
    }

}
