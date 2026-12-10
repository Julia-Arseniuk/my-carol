package com.shpp.p2p.cs.jsergeevna.assignment001;

import com.shpp.karel.KarelTheRobot;

public class Assignment1Part001 extends KarelTheRobot {
    @Override
    public void run() throws Exception {
        findExit();
        pickNewspaper();
        goBack();
    }

    /*
    * Move until Wall
    * Turn South
    * Move until find exit left (check after each step)
    * Turn East and move to the beeper
    * */
    public void findExit () throws Exception {
        walkToTheWall();
        turnRight();
        while (leftIsBlocked()) {
            move();
        }
        turnLeft();
        while (noBeepersPresent()) {
            move();
        }
    }

    // Move while the next cell is clear
    public void walkToTheWall () throws Exception {
        if (frontIsClear()) {
            move();
            walkToTheWall();
        }
    }

    // Pick all beepers (if there are a few newspapers)
    public void pickNewspaper () throws Exception {
        if (beepersPresent()) {
            pickBeeper();
            pickNewspaper();
        }
    }

    // everything is clear from the methods names
    public void goBack () throws Exception {
        turnAround();
        walkToTheWall();
        turnRight();
        walkToTheWall();
        turnRight();
    }

    void turnRight() throws Exception {
        turnLeft();
        turnLeft();
        turnLeft();
    }

    void turnAround() throws Exception {
        turnLeft();
        turnLeft();
    }
}
