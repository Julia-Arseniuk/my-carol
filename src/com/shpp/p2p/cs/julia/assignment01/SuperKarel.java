package com.shpp.p2p.cs.julia.assignment01;

import com.shpp.karel.KarelTheRobot;

/*
File: SuperCarel

Superclass for assignments, containing own universal methods

* */
public class SuperKarel extends KarelTheRobot {

    void turnRight() throws Exception {
        turnLeft();
        turnLeft();
        turnLeft();
    }

    void turnAround() throws Exception {
        turnLeft();
        turnLeft();
    }

    /*
     * Find the edge cell by searching for a wall
     *
     * Precondition: Karel is in any position
     *
     * Result: Karel is in the edge cell
     * */
    void moveToTheWall() throws Exception {
        while (frontIsClear()) {
            move();
        }
    }
}
