package com.shpp.p2p.cs.julia.assignment01;

/*
File: Assignment1Part4

An additional assignment.
A program in which Karel cleans a nuclear reactor by removing remnants of spent fuel elements.

Precondition: Karel is located in the center of a row, near the left edge, and is facing toward the corridor.

Result: In all columns, except for those that have beepers in the center, there are no beepers at the top or bottom.

* */
public class Assignment1Part4 extends SuperKarel{
    @Override
    public void run() throws Exception {
        cleanElement();
        while (frontIsClear()) {
            takeTwoSteps();
            cleanElement();
        }
    }

    // Obviously
    private void takeTwoSteps() throws Exception {
        if (frontIsClear()) {
            move();
            move();
        }
    }

    /*
    * Method checks whether the element has been processed and removes any remnants, if necessary.
    *
    * Precondition: Karel is in the center of an element (column), facing East. Beepers can be in any cell.
    *
    * Result: Karel is in the starting position, ready to move on.
    * An element is full of beepers if there is a beeper in the center cell, or empty if there is not.
    * */
    private void cleanElement() throws Exception {
        if (beepersPresent()) {
            takeTwoSteps();
        } else {
            // Move into the top cell
            turnLeft();
            move();

            cleanCellAndTurnAround();

            // Move into the bottom cell
            takeTwoSteps();

            cleanCellAndTurnAround();

            // Move into the central cell
            move();
            turnRight();

        }
    }

    /*
    * Method clean cell if it contains any beepers, and turns around, to be ready for the next step
    *
    * Precondition: Karel is in the top cell or in the bottom cell, with his back to the central cell.
    *
    * Result: no beepers in the cell. Karel is facing the central cell.
    * */
    private void cleanCellAndTurnAround() throws Exception{
        while (beepersPresent()) {
            pickBeeper();
        }
        turnAround();
    }
}
