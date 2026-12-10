package com.shpp.p2p.cs.jsergeevna.assignment001;

public class Assignment1Part003 extends SuperKarel {
    @Override
    public void run() throws Exception {
        while (frontIsClear()) {
            doubleBeepers();
            move();
        }
        doubleBeepers();
    }

    public void doubleBeepers () throws Exception {
        if (beepersPresent()) {
            pickBeeper();
            doubleBeepers();
            putBeeper();
            putBeeper();
        }
    }
}
