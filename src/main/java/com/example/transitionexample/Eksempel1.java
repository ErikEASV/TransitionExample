package com.example.transitionexample;

// To fadetransitioner der kører samtidigt

import javafx.animation.FadeTransition;
import javafx.animation.SequentialTransition;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

public class Eksempel1 {
    private Rectangle firkant;
    private Circle cirkel;

    public Eksempel1(Pane sc) {

        // Først tegner vi en blå cirkel og en rød firkant.
        cirkel = new Circle(50, 150, 50);
        cirkel.setFill(Color.BLUE);
        firkant = new Rectangle(100, 100, 100, 100);
        firkant.setFill(Color.RED);

        // Lav fad transition til hver af figurerne
        // De vil kører samtidigt
        FadeTransition f = new FadeTransition(Duration.seconds(1), firkant);
        f.setToValue(0);
        f.play();
        FadeTransition c = new FadeTransition(Duration.seconds(1), cirkel);
        c.setToValue(0);
        c.play();

        sc.getChildren().addAll(firkant, cirkel);

    }
}
