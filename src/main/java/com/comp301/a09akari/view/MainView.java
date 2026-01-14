package com.comp301.a09akari.view;

import com.comp301.a09akari.controller.ControllerImpl;
import com.comp301.a09akari.model.Model;
import com.comp301.a09akari.model.ModelObserver;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainView implements FXComponent, ModelObserver {
  private final Model model;
  private final ControllerImpl controller;
  private final Stage stage;

  public MainView(Model model, Stage stage, ControllerImpl controller) {
    this.model = model;
    this.stage = stage;
    this.controller = controller;
    model.addObserver(this);
  }

  @Override
  public Parent render() {
    VBox layout = new VBox();

    ModelView modelView = new ModelView(model, controller);
    ButtonView buttonView = new ButtonView(model, controller);
    MessageView messageView = new MessageView(model, controller);
    // the order in which to lay out the game
    // puzzle library first then game and then buttons
    layout.getChildren().add(messageView.render());
    layout.getChildren().add(modelView.render());
    layout.getChildren().add(buttonView.render());

    return layout;
  }

  @Override
  public void update(Model model) {
    // overall dimensions of game window
    Scene scene = new Scene(render(), 600, 700);
    stage.setScene(scene);
  }
}
