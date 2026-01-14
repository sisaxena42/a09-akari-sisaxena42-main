package com.comp301.a09akari.view;

import com.comp301.a09akari.controller.ControllerImpl;
import com.comp301.a09akari.model.CellType;
import com.comp301.a09akari.model.Model;
import com.comp301.a09akari.model.Puzzle;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;

public class ModelView implements FXComponent {
  private final ControllerImpl controller;
  private final Model model;

  public ModelView(Model model, ControllerImpl controller) {
    this.model = model;
    this.controller = controller;
  }

  @Override
  public Parent render() {
    GridPane grid = new GridPane();
    grid.setAlignment(Pos.CENTER);
    Puzzle puzzle = model.getActivePuzzle();

    grid.setPadding(new Insets(20, 20, 20, 20));
    // generates puzzle

    for (int r = 0; r < puzzle.getHeight(); r++) {
      for (int c = 0; c < puzzle.getWidth(); c++) {
        if (puzzle.getCellType(r, c) == CellType.CORRIDOR) {
          int Row = r;
          int Column = c;

          StackPane stackPane = new StackPane();
          stackPane.setMaxWidth(40);
          stackPane.setMaxHeight(40);
          stackPane.setPrefWidth(40);
          stackPane.setPrefHeight(40);
          // each grid is a button
          Button button = new Button();
          button.setPrefHeight(40);
          button.setPrefWidth(40);
          button.setMinHeight(40);
          button.setMinWidth(40);

          button.setOnAction(((ActionEvent) -> controller.clickCell(Row, Column)));
          stackPane.getChildren().add(button);
          // checks the game logic
          if (model.isLamp(r, c)) {
            if (model.isLampIllegal(r, c)) {
              // if the lamp is illegal but placed
              Image image = new Image("lebron-bad.jpeg");
              ImageView imageView = new ImageView(image);
              imageView.setFitHeight(35);
              imageView.setFitWidth(35);
              imageView.setPreserveRatio(true);
              button.setGraphic(imageView);
            } else {
              // if the lamp is good to go
              Image image = new Image("lebron-good.png");
              ImageView imageView = new ImageView(image);
              imageView.setFitHeight(35);
              imageView.setFitWidth(35);
              imageView.setPreserveRatio(true);
              button.setGraphic(imageView);
            }
          } else if (model.isLit(r, c)) {
            button.setStyle("-fx-background-color: #FF94A4;");
          }
          // add the puzzle to the stackpane
          grid.add(stackPane, c, r);
        } else if (puzzle.getCellType(r, c) == CellType.CLUE) {
          // setting the proper clue boxes
          StackPane stackPane = new StackPane();
          Label label = new Label(((Integer) puzzle.getClue(r, c)).toString());
          if (model.isClueSatisfied(r, c)) {
            label.setTextFill(Color.GREEN);
          } else {
            label.setTextFill(Color.WHITE);
          }
          label.setFont(new Font("ComicSans", 20));
          stackPane.getChildren().addAll(new Rectangle(40, 40, Color.BROWN), label);
          grid.add(stackPane, c, r);
        } else {
          // if its a wall
          Color color = Color.BLACK;
          grid.add(new Rectangle(40, 40, color), c, r);
        }
      }
    }
    grid.setStyle("-fx-background-color: black; -fx-grid-lines-visible: true");

    return grid;
  }
}
