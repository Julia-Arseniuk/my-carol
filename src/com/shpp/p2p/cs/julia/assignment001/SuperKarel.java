package com.shpp.p2p.cs.jsergeevna.assignment001;

import com.shpp.karel.KarelTheRobot;

public class SuperKarel extends KarelTheRobot {
    void turnRight() throws Exception {
        for (int i = 0; i < 3; i++) {
            turnLeft();
        }
    }

    void turnAround() throws Exception {
        turnLeft();
        turnLeft();
    }


}
