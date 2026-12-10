package com.shpp.p2p.cs.julia.assignment01;

/*
File: Assignment1Part1

A program in which Karel builds up columns using beepers

Precondition: Karel is located in the southwest corner of a world, facing east.

Result: Every four columns — starting from the first and ending with the last — there are entire columns made up of beepers.

* */

public class Assignment1Part1 extends SuperKarel {
    @Override
    public void run() throws Exception {
        while (frontIsClear()) {
            buildColumn();
            goToTheNextColumn();
        }
        buildColumn();
    }

    /*
    * Move the robot to the next column in the world
    *
    * Precondition: Karel is in the southern cell of the completed column, facing East.
    *
    * Result: Karel is in the southern cell of the next column, ready to build up
    * */
    private void goToTheNextColumn() throws Exception {
        if (frontIsClear()) {
            for (int i = 0; i < 4; i++) {
                move();
            }
        }
    }

    /*
    * Turn north and move up
    * Along the route the robot put beepers into empty cell
    * When the robot finds itself facing a wall, it turns around and returns to the first row
    * The robot turns right and is ready to move to the next column
    *
    * Precondition: The robot starts in southwestern cell and is oriented toward the east
    *
    * Result: The column has been built and the robot is in its starting position, ready to move to the next column
    *
    * */
    private void buildColumn() throws Exception {
        turnLeft();

        while (frontIsClear()) {
            stoneLaying();
            move();
        }
        stoneLaying();

        returnToTheStartingPosition();
    }

    /*
     * Checks the beepers in a cell and put one if necessary
     * */
    private void stoneLaying() throws Exception {
        if (noBeepersPresent()) {
            putBeeper();
        }
    }

    private void returnToTheStartingPosition() throws Exception {
        turnAround();
        moveToTheWall();
        turnLeft();
    }
}
