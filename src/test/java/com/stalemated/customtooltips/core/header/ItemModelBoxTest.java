package com.stalemated.customtooltips.core.header;

//? if <1.21.2 {
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ItemModelBoxTest {
    @Test
    void theModelTurnsAsManyDegreesPerSecondAsItsSpeedAndStartsOverAfterAFullTurn() {
        assertEquals(90, ItemModelBox.degreesAfter(2_000, 45));
        assertEquals(45, ItemModelBox.degreesAfter(9_000, 45));
        assertEquals(0, ItemModelBox.degreesAfter(9_000, 0));
    }
}
//?}
