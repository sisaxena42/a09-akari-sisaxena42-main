package com.comp301.a09akari.view;

import com.comp301.a09akari.controller.ControllerImpl;
import com.comp301.a09akari.model.Model;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class MessageView implements FXComponent {
  private final ControllerImpl controller;
  private final Model model;

  public MessageView(Model model, ControllerImpl controller) {
    this.controller = controller;
    this.model = model;
  }

  @Override
  public Parent render() {
    // create main hbox
    VBox vbox = new VBox(20);
    vbox.setAlignment(Pos.CENTER);
    HBox hbox1 = new HBox(20);
    HBox hbox2 = new HBox(20);
    HBox hbox3 = new HBox(20);
    // for the header, puzzle and message
    vbox.setStyle("-fx-background-color: gray;");

    vbox.setPrefWidth(300);
    vbox.setPrefHeight(150);

    Label header = new Label("~~~Play Akari!~~~");
    header.setAlignment(Pos.TOP_CENTER);
    header.setPrefHeight(200);
    header.setPrefWidth(300);
    header.setFont(new Font("Arial", 30));
    header.setId("header");
    header.setTextFill(Color.GREEN);
    header.setCenterShape(true);
    header.setFont(new Font("Arial", 20));
    header.setPadding(new Insets(20, 20, 20, 20));
    header.setWrapText(true);

    hbox1.getChildren().add(header);
    vbox.getChildren().add(hbox1);

    Label puzzleIndex =
        new Label(
            "Puzzle "
                + (model.getActivePuzzleIndex() + 1)
                + " out of "
                + model.getPuzzleLibrarySize());

    puzzleIndex.setPrefWidth(190);
    puzzleIndex.setPrefHeight(100);
    puzzleIndex.setFont(new Font(20));
    puzzleIndex.setPadding(new Insets(20, 20, 20, 20));
    puzzleIndex.setWrapText(true);
    puzzleIndex.setAlignment(Pos.CENTER);

    hbox2.getChildren().add(puzzleIndex);
    vbox.getChildren().add(hbox2);

    Label successLabel = new Label("Success!");
    successLabel.setTextFill(Color.GREEN);
    successLabel.setPrefHeight(100);
    successLabel.setPrefWidth(180);
    successLabel.setCenterShape(true);
    successLabel.setFont(new Font("Arial", 20));
    successLabel.setPadding(new Insets(20, 20, 20, 20));
    // checks whether to display success message or not
    if (model.isSolved()) {
      hbox3.getChildren().add(successLabel);
      vbox.getChildren().add(hbox3);
    }

    return vbox;
  }
}
