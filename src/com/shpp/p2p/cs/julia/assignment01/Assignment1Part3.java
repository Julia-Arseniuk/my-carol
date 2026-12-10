package com.shpp.p2p.cs.julia.assignment01;
/*
File: Assignment1Part3

A program in which Karel creates a chessboard in an empty rectangular world, using beepers

Precondition: Karel is located in the southwest corner of a rectangular world, facing east. The world is free of beepers and walls.

Result: Karel traversed the entire world, leaving one beeper in each cell in a checkerboard pattern.

* */
public class Assignment1Part3 extends SuperKarel {
    @Override
    public void run() throws Exception {
        putBeeper();
        while (frontIsClear()) {
            moveAndPutBeeper();
        }
    }

    /*
    * It goes through every cell in every row and puts a beeper in every second cell
    *
    * Precondition: Karel is located in the southwest corner of a rectangular world, facing east, placed the beeper in the cell.
    *
    * Result: Karel traversed the entire world, leaving one beeper in each cell in a checkerboard pattern.
    * */
    private void moveAndPutBeeper() throws Exception {
        if (frontIsClear()) {
            move();
        } else moveToTheNextRow();
        if (frontIsClear()) {
            move();
            putBeeper();
            moveAndPutBeeper();
        } else {
            moveToTheNextRow();
            putBeeper();
        }
    }

    /*
     * Moves Karel to the next row.
     *
     * Precondition: Karel is in the last cell in the row, facing wall.
     *
     * Result: Karel is in the next row, with his back to the wall
     * */
    private void moveToTheNextRow() throws Exception {
        // If Karel is at the right end of the row
        if (facingEast()) {
            turnLeft();
            if (frontIsClear()) {
                move();
                turnLeft();
            }

        // If Karel is at the left end of the row
        } else if (facingWest()) {
            turnRight();
            if (frontIsClear()) {
                move();
                turnRight();
            }
        }
    }
}
