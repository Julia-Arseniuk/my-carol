package com.shpp.p2p.cs.julia.assignment01;

/*
File: Assignment1Part2

A program in which Karel finds a center of south row and marks it with beeper

Precondition: Karel is located in the southwest corner of a world, facing east. The world is free of beepers and walls.

Result: The beeper is in the central cell of south row (or one of two central cells, if the number of cells in a row is even).

* */

public class Assignment1Part2 extends SuperKarel {
    @Override
    public void run() throws Exception {
        if (frontIsBlocked()) {
            putBeeper();
        } else {
            fillARowWithBeepers();
            removeBeepersFromTheEdgesTowardTheCenter();
            putCentralBeeper();
        }

    }

    /*
    * Puts beeper in the central cell (or one of two central cells) and returns to the start/
    *
    * Precondition: Karel is standing in an adjacent cell, with his back to the central cell.
    *
    * Result: one beeper is in the central cell, Karel is in the starting cell
    * */
    private void putCentralBeeper() throws Exception {
        turnAround();
        move();
        putBeeper();
        returnToTheStartingPosition();
    }

    private void returnToTheStartingPosition() throws Exception {
        turnAround();
        moveToTheWall();
    }

    /*
     * Remove all beepers in a way that makes it possible to find the central cell (from the edges toward the center)
     *
     * Precondition: Karel is in the end cell, face to East. All cells contain beepers
     *
     * Result: All cells are empty. Karel is standing in an adjacent cell, with his back to the central cell
     * */
    private void removeBeepersFromTheEdgesTowardTheCenter() throws Exception {
        removeBeepersFromTheEndCells();
        removeTheRestBeepers();

    }

    /*
     * The first part: clear the outermost cells of beepers
     *
     * Precondition: Karel is in the end cell, face to East. All cells contain beepers
     *
     * Result: the outermost cells are empty. Karel is standing in the next cell, that contains beeper, face to East
     * */

    private void removeBeepersFromTheEndCells() throws Exception {
        turnAround();
        pickBeeper();
        moveToTheWall();
        turnAround();
        pickBeeper();
        move();
    }

    /*
     * The second part: clear the remaining cells of beepers
     *
     * Precondition: Karel is in the second cell, face to East. All cells contain beepers, except the edges cells
     *
     * Result: all the cells are empty. Karel is in the cell next the central one, with his back turned toward it
     * */
    private void removeTheRestBeepers() throws Exception {
        while (beepersPresent()) {
            moveToTheEmptyCell();
            turnAround();
            move();
            pickBeeper();
            move();
        }
    }

    /*
     * Find the first clear cell as landmark
     *
     * Precondition: Karel is in any position
     *
     * Result: Karel is in the clear cell
     * */
    private void moveToTheEmptyCell() throws Exception {
        while (beepersPresent()) {
            move();
        }
    }

    /*
     * Fill every cell by beepers from the first one to the last one
     *
     * Precondition: Karel is in the southwestern corner, face to East
     *
     * Result: Karel is in the last cell in the row, face to East
     * */
    private void fillARowWithBeepers() throws Exception {
        while (frontIsClear()) {
            putBeeper();
            move();
        }
        putBeeper();
    }
}
