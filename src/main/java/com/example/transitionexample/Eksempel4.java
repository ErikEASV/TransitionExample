package com.example.transitionexample;

// To fadetransitioner der kører efter hinanden med pause indimellem

import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.animation.SequentialTransition;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

public class Eksempel4 {
    private Rectangle firkant;
    private Circle cirkel;

    public Eksempel4(Pane sc) {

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

        // Læg dem i en sekvenstransition og start den
        SequentialTransition s = new SequentialTransition(f, pause, c);
        s.play();

        sc.getChildren().addAll(firkant, cirkel);

    }
}
