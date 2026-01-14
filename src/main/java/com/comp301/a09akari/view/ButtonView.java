package com.comp301.a09akari.view;

import com.comp301.a09akari.controller.ControllerImpl;
import com.comp301.a09akari.model.Model;
import com.comp301.a09akari.model.Puzzle;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;

public class ButtonView implements FXComponent {
  private final Model model;
  private final ControllerImpl controller;

  public ButtonView(Model model, ControllerImpl controller) {
    this.model = model;
    this.controller = controller;
  }

  @Override
  public Parent render() {
    HBox hBox = new HBox(30);
    hBox.setAlignment(Pos.CENTER);

    hBox.setPadding(new Insets(25, 25, 25, 25));
    hBox.setStyle("-fx-background-color: black");

    hBox.setPrefWidth(500);
    hBox.setPrefHeight(150);

    Button nextPuzzleButton = new Button("Next Puzzle");
    nextPuzzleButton.setWrapText(true);
    nextPuzzleButton.setFont(new Font(14));
    nextPuzzleButton.setPrefWidth(80);
    nextPuzzleButton.setPrefHeight(80);
    nextPuzzleButton.setStyle("-fx-background-color: whitesmoke;");

    Button prevPuzzleButton = new Button("Prev. Puzzle");
    prevPuzzleButton.setWrapText(true);
    prevPuzzleButton.setFont(new Font(14));
    prevPuzzleButton.setPrefWidth(80);
    prevPuzzleButton.setPrefHeight(80);
    prevPuzzleButton.setStyle("-fx-background-color: whitesmoke; ");

    Button randomPuzzleButton = new Button("Random Puzzle");
    randomPuzzleButton.setWrapText(true);
    randomPuzzleButton.setFont(new Font(14));
    randomPuzzleButton.setPrefWidth(80);
    randomPuzzleButton.setPrefHeight(80);
    randomPuzzleButton.setStyle("-fx-background-color: whitesmoke; ");

    Button resetPuzzleButton = new Button("Reset Puzzle");
    resetPuzzleButton.setWrapText(true);
    resetPuzzleButton.setFont(new Font(14));
    resetPuzzleButton.setPrefWidth(80);
    resetPuzzleButton.setPrefHeight(80);
    resetPuzzleButton.setStyle("-fx-background-color: whitesmoke; ");

    nextPuzzleButton.setOnAction(((ActionEvent) -> controller.clickNextPuzzle()));
    prevPuzzleButton.setOnAction(((ActionEvent) -> controller.clickPrevPuzzle()));
    randomPuzzleButton.setOnAction(((ActionEvent) -> controller.clickRandPuzzle()));
    resetPuzzleButton.setOnAction(((ActionEvent) -> controller.clickResetPuzzle()));

    hBox.getChildren()
        .addAll(prevPuzzleButton, nextPuzzleButton, resetPuzzleButton, randomPuzzleButton);

    return hBox;
  }
}
