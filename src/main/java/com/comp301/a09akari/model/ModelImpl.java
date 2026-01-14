package com.comp301.a09akari.model;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ModelImpl implements Model {
  private PuzzleLibrary puzzleLibrary;
  private int activePuzzle;
  private final List<Point> lamps;
  private final List<ModelObserver> observers;

  public ModelImpl(PuzzleLibrary library) {
    // Your constructor code here
    if (library == null) {
      throw new IllegalArgumentException();
    }
    this.puzzleLibrary = library;
    this.activePuzzle = 0;
    this.lamps = new ArrayList<>();
    this.observers = new ArrayList<>();
  }

  private void notifyObservers() {
    for (ModelObserver o : observers) {
      o.update(this);
    }
  }

  @Override
  public void addLamp(int r, int c) {
    if (r >= puzzleLibrary.getPuzzle(activePuzzle).getHeight()
        || c >= puzzleLibrary.getPuzzle(activePuzzle).getWidth()
        || r < 0
        || c < 0) {
      throw new IndexOutOfBoundsException();
    }
    if (puzzleLibrary.getPuzzle(activePuzzle).getCellType(r, c) != CellType.CORRIDOR) {
      throw new IllegalArgumentException();
    }
    Point location = new Point(c, r);
    if (!lamps.contains(location)) {
      lamps.add(location);
    }
    notifyObservers();
  }

  @Override
  public void removeLamp(int r, int c) {
    if (r >= puzzleLibrary.getPuzzle(activePuzzle).getHeight()
        || c >= puzzleLibrary.getPuzzle(activePuzzle).getWidth()
        || r < 0
        || c < 0) {
      throw new IndexOutOfBoundsException();
    }
    if (puzzleLibrary.getPuzzle(activePuzzle).getCellType(r, c) != CellType.CORRIDOR) {
      throw new IllegalArgumentException();
    }
    Point location = new Point(c, r);
    lamps.remove(location);
    notifyObservers();
  }

  @Override
  public boolean isLit(int r, int c) {
    if (r >= puzzleLibrary.getPuzzle(activePuzzle).getHeight()
        || c >= puzzleLibrary.getPuzzle(activePuzzle).getWidth()
        || r < 0
        || c < 0) {
      throw new IndexOutOfBoundsException();
    }

    if (puzzleLibrary.getPuzzle(activePuzzle).getCellType(r, c) != CellType.CORRIDOR) {
      throw new IllegalArgumentException();
    }

    Point location = new Point(c, r);
    if (lamps.contains(location)) {
      return true;
    }
    boolean hit =
        false; // to check if any direction from the location has a clue or wall or the bounds
    // checks every direction of the current location
    // look up
    while (hit == false) {
      if (location.y - 1 >= 0) {
        location.move(location.x, location.y - 1); // move to the new location to check
        if (lamps.contains(location)) {
          return true;
        }
        CellType current =
            puzzleLibrary.getPuzzle(activePuzzle).getCellType(location.y, location.x);
        if (current == CellType.CLUE || current == CellType.WALL) {
          hit = true;
        }
      } else {
        hit = true; // if it's not a wall or corridor then it's a bounds.
      }
    }
    // reset for next check
    location.move(c, r);
    hit = false;
    // look down
    while (hit == false) {
      if (location.y + 1 < puzzleLibrary.getPuzzle(activePuzzle).getHeight()) {
        location.move(location.x, location.y + 1);
        if (lamps.contains(location)) {
          return true;
        }
        CellType current =
            puzzleLibrary.getPuzzle(activePuzzle).getCellType(location.y, location.x);
        if (current == CellType.CLUE || current == CellType.WALL) {
          hit = true;
        }
      } else {
        hit = true;
      }
    }
    // reset for next check
    location.move(c, r);
    hit = false;
    // look left
    while (hit == false) {
      if (location.x - 1 >= 0) {
        location.move(location.x - 1, location.y);
        if (lamps.contains(location)) {
          return true;
        }
        CellType current =
            puzzleLibrary.getPuzzle(activePuzzle).getCellType(location.y, location.x);
        if (current == CellType.CLUE || current == CellType.WALL) {
          hit = true;
        }
      } else {
        hit = true;
      }
    }
    // reset for next check
    location.move(c, r);
    hit = false;
    // look right
    while (hit == false) {
      if (location.x + 1 < puzzleLibrary.getPuzzle(activePuzzle).getWidth()) {
        location.move(location.x + 1, location.y);
        if (lamps.contains(location)) {
          return true;
        }
        CellType current =
            puzzleLibrary.getPuzzle(activePuzzle).getCellType(location.y, location.x);
        if (current == CellType.CLUE || current == CellType.WALL) {
          hit = true;
        }
      } else {
        hit = true;
      }
    }
    return false;
  }

  @Override
  public boolean isLamp(int r, int c) {
    if (r >= puzzleLibrary.getPuzzle(activePuzzle).getHeight()
        || c >= puzzleLibrary.getPuzzle(activePuzzle).getWidth()
        || r < 0
        || c < 0) {
      throw new IndexOutOfBoundsException();
    }
    if (puzzleLibrary.getPuzzle(activePuzzle).getCellType(r, c) != CellType.CORRIDOR) {
      throw new IllegalArgumentException();
    }
    Point location = new Point(c, r);
    if (lamps.contains(location)) {
      return true;
    }
    return false;
  }

  @Override
  public boolean isLampIllegal(int r, int c) {
    if (r >= puzzleLibrary.getPuzzle(activePuzzle).getHeight()
        || c >= puzzleLibrary.getPuzzle(activePuzzle).getWidth()
        || r < 0
        || c < 0) {
      throw new IndexOutOfBoundsException();
    }
    if (puzzleLibrary.getPuzzle(activePuzzle).getCellType(r, c) != CellType.CORRIDOR) {
      throw new IllegalArgumentException();
    }
    // need to use same logic from isLit to determine if lap is placed on the same row or column as
    // another lamp.
    Point location = new Point(c, r);
    if (!lamps.contains(location)) {
      throw new IllegalArgumentException();
    }
    boolean hit = false;
    // looking down
    while (hit == false) {
      if (location.y + 1 < puzzleLibrary.getPuzzle(activePuzzle).getHeight()) {
        location.move(location.x, location.y + 1);
        if (lamps.contains(location)) {
          return true;
        }
        CellType current =
            puzzleLibrary.getPuzzle(activePuzzle).getCellType(location.y, location.x);
        if (current == CellType.CLUE || current == CellType.WALL) {
          hit = true;
        }
      } else {
        hit = true; // if it's not a wall or corridor then it's a bounds.
      }
    }
    // reset for next check
    location.move(c, r);
    hit = false;
    // looking up
    while (hit == false) {
      if (location.y > 0) {
        location.move(location.x, location.y - 1);
        if (lamps.contains(location)) {
          return true;
        }
        CellType current =
            puzzleLibrary.getPuzzle(activePuzzle).getCellType(location.y, location.x);
        if (current == CellType.CLUE || current == CellType.WALL) {
          hit = true;
        }
      } else {
        hit = true; // if it's not a wall or corridor then it's a bounds.
      }
    }
    // reset for next check
    location.move(c, r);
    hit = false;
    // looking left
    while (hit == false) {
      if (location.x > 0) {
        location.move(location.x - 1, location.y);
        if (lamps.contains(location)) {
          return true;
        }
        CellType current =
            puzzleLibrary.getPuzzle(activePuzzle).getCellType(location.y, location.x);
        if (current == CellType.CLUE || current == CellType.WALL) {
          hit = true;
        }
      } else {
        hit = true; // if it's not a wall or corridor then it's a bounds.
      }
    }
    // reset for next check
    location.move(c, r);
    hit = false;
    // looking right
    while (hit == false) {
      if (location.x + 1 < puzzleLibrary.getPuzzle(activePuzzle).getWidth()) {
        location.move(location.x + 1, location.y);
        if (lamps.contains(location)) {
          return true;
        }
        CellType current =
            puzzleLibrary.getPuzzle(activePuzzle).getCellType(location.y, location.x);
        if (current == CellType.CLUE || current == CellType.WALL) {
          hit = true;
        }
      } else {
        hit = true; // if it's not a wall or corridor then it's a bounds.
      }
    }
    return false;
  }

  @Override
  public Puzzle getActivePuzzle() {
    return puzzleLibrary.getPuzzle(activePuzzle);
  }

  @Override
  public int getActivePuzzleIndex() {
    return activePuzzle;
  }

  @Override
  public void setActivePuzzleIndex(int index) {
    if (index < 0 || index >= getPuzzleLibrarySize()) {
      throw new IndexOutOfBoundsException();
    }
    lamps.clear();
    activePuzzle = index;
    resetPuzzle();
  }

  @Override
  public int getPuzzleLibrarySize() {
    return puzzleLibrary.size();
  }

  @Override
  public void resetPuzzle() {
    lamps.clear();
    notifyObservers();
  }

  @Override
  public boolean isSolved() {
    // checks for legal lamps first
    for (Point p : lamps) {
      if (isLampIllegal((int) p.getY(), (int) p.getX())) {
        return false;
      }
    }
    // next checks if each of the clues are satisfied
    for (int i = 0; i < puzzleLibrary.getPuzzle(activePuzzle).getHeight(); i++) {
      for (int j = 0; j < puzzleLibrary.getPuzzle(activePuzzle).getWidth(); j++) {
        if (puzzleLibrary.getPuzzle(activePuzzle).getCellType(i, j) == CellType.CLUE) {
          if (!isClueSatisfied(i, j)) {
            return false;
          }
        }
      }
    }
    // lastly checks for if every corridor is lit 🤪
    for (int i = 0; i < puzzleLibrary.getPuzzle(activePuzzle).getHeight(); i++) {
      for (int j = 0; j < puzzleLibrary.getPuzzle(activePuzzle).getWidth(); j++) {
        if (puzzleLibrary.getPuzzle(activePuzzle).getCellType(i, j) == CellType.CORRIDOR) {
          if (!isLit(i, j)) {
            return false;
          }
        }
      }
    }

    return true;
  }

  @Override
  public boolean isClueSatisfied(int r, int c) {
    if (r >= puzzleLibrary.getPuzzle(activePuzzle).getHeight()
        || c >= puzzleLibrary.getPuzzle(activePuzzle).getWidth()
        || r < 0
        || c < 0) {
      throw new IndexOutOfBoundsException();
    }
    if (puzzleLibrary.getPuzzle(activePuzzle).getCellType(r, c) != CellType.CLUE) {
      throw new IllegalArgumentException();
    }

    int req = puzzleLibrary.getPuzzle(activePuzzle).getClue(r, c);
    int lampCount = 0;

    Point location = new Point(c, r);
    // look down
    if (location.y + 1 < puzzleLibrary.getPuzzle(activePuzzle).getHeight()) {
      location.move(location.x, location.y + 1);
      if (lamps.contains(location)) {
        lampCount += 1;
      }
    }

    location.move(c, r);
    // look up
    if (location.y - 1 >= 0) {
      location.move(location.x, location.y - 1);
      if (lamps.contains(location)) {
        lampCount += 1;
      }
    }

    location.move(c, r);
    // look left
    if (location.x - 1 >= 0) {
      location.move(location.x - 1, location.y);
      if (lamps.contains(location)) {
        lampCount += 1;
      }
    }

    location.move(c, r);
    // look right
    if (location.x + 1 < puzzleLibrary.getPuzzle(activePuzzle).getWidth()) {
      location.move(location.x + 1, location.y);
      if (lamps.contains(location)) {
        lampCount += 1;
      }
    }

    return (lampCount == req);
  }

  @Override
  public void addObserver(ModelObserver observer) {
    if (observer == null) {
      throw new IllegalArgumentException();
    }
    observers.add(observer);
  }

  @Override
  public void removeObserver(ModelObserver observer) {
    if (observer == null) {
      throw new IllegalArgumentException();
    }
    observers.remove(observer);
  }
}
