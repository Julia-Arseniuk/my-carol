package com.shpp.p2p.cs.jsergeevna.assignment001;

//import com.shpp.karel.KarelTheRobot;

public class Assignment1Part002 extends SuperKarel {
    @Override
    public void run() throws Exception {
        if (notFacingEast()) turnEast();        // check East orientation and turn East if need it

        while (frontIsClear()) {    // check fill cell on South
            checkAndFixPothole();   // and move South and fix pothole if fill cell was found
        }
    }

    // Check South cell
    public void checkAndFixPothole () throws Exception {
        if (rightIsClear()) {       // if South cell is fill move there and fix
            moveAndFixPothole();    // then check the next cell in South row
        } else {
            if (frontIsClear()) {
                move();
                checkAndFixPothole();
            }
        }
    }

    // move South and fix
    public void moveAndFixPothole () throws Exception {
         turnSouth();
         fixPothole();

         turnEast();        // turn and look at East for checking

         checkNextPothole();    // check the next cell in South row
    }

    // Check the next pothole in South row
    public void checkNextPothole () throws Exception {
        if (frontIsClear()) {       // While fill cells are ahead, move and fix
            fixPothole();

            checkNextPothole();     // Then chack again
        }
        else goNorth();           // or back in the North row

    }


    // Move to full cell and put beeper
    public void fixPothole () throws Exception {
        move();
        putBeeper();
    }

    // Returning to the north line
    public void goNorth () throws Exception {
        turnNorth();
        move();
        turnEast();

        if (frontIsClear()) move();
    }


    // Turn East
    public void turnEast () throws Exception {
        while (notFacingEast()) {
            turnLeft();
        }
    }

    // Turn South
    public void turnSouth () throws Exception {
        while (notFacingSouth()) {
            turnLeft();
        }
    }

    // Turn North
    public void turnNorth () throws Exception {
        while (notFacingNorth()) {
            turnLeft();
        }
    }
}