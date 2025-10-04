package com.example.transitionexample;

// To fadetransitioner der kører en efter en (med Sequentialtransition)

import javafx.animation.FadeTransition;
import javafx.animation.SequentialTransition;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

public class Eksempel2 {
    private Rectangle firkant;
    private Circle cirkel;

    public Eksempel2(Pane sc) {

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

        // Læg dem i en sekvenstransition og start den
        SequentialTransition s = new SequentialTransition(f, c);
        s.play();

        sc.getChildren().addAll(firkant, cirkel);

    }
}
