package com.stalemated.customtooltips.core.header;

//? if <1.21.2 {
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TurnClockTest {
    private static final String SWORD = "sword";
    private static final String HELMET = "helmet";

    private long now = 5_000;
    private final TurnClock clock = new TurnClock(() -> this.now);

    @Test
    void aModelStartsFacingFront() {
        assertEquals(0, this.clock.elapsedMillis(SWORD));
    }

    @Test
    void aModelKeepsTurningWhileItIsDrawn() {
        this.clock.elapsedMillis(SWORD);
        this.now += 16;
        this.clock.elapsedMillis(SWORD);
        this.now += 16;

        assertEquals(32, this.clock.elapsedMillis(SWORD));
    }

    @Test
    void aFrozenFrameDoesNotRestartTheTurnNorMakeItJump() {
        this.clock.elapsedMillis(SWORD);
        this.now += 40;
        this.clock.elapsedMillis(SWORD);
        this.now += 900;

        assertEquals(140, this.clock.elapsedMillis(SWORD));
    }

    @Test
    void anotherItemDrawnInTheSameFrameDoesNotRestartTheTurn() {
        this.clock.elapsedMillis(SWORD);
        this.clock.elapsedMillis(HELMET);
        this.now += 16;
        this.clock.elapsedMillis(SWORD);
        this.clock.elapsedMillis(HELMET);
        this.now += 16;

        assertEquals(32, this.clock.elapsedMillis(SWORD));
        assertEquals(32, this.clock.elapsedMillis(HELMET));
    }

    @Test
    void aModelNotDrawnForAWhileStartsOver() {
        this.clock.elapsedMillis(SWORD);
        this.now += 50;
        this.clock.elapsedMillis(SWORD);
        this.now += 1_001;

        assertEquals(0, this.clock.elapsedMillis(SWORD));
    }
}
//?}
