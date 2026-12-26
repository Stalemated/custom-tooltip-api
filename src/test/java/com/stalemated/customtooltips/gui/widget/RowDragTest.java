package com.stalemated.customtooltips.gui.widget;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RowDragTest {
    @Test
    void theRowGoesToTheClosestGap() {
        assertEquals(0, RowDrag.gapAt(12, 25, 4));
        assertEquals(1, RowDrag.gapAt(13, 25, 4));
        assertEquals(3, RowDrag.gapAt(75, 25, 4));
    }

    @Test
    void theRowGoesToAnEndWhenTheMouseLeavesTheList() {
        assertEquals(0, RowDrag.gapAt(-300, 25, 4));
        assertEquals(4, RowDrag.gapAt(900, 25, 4));
    }

    @Test
    void theListScrollsFasterCloserToItsEdge() {
        assertEquals(0, RowDrag.scrollStep(200, 55, 448));
        assertEquals(-2, RowDrag.scrollStep(70, 55, 448));
        assertEquals(7, RowDrag.scrollStep(443, 55, 448));
        assertEquals(-12, RowDrag.scrollStep(0, 55, 448));
    }
}
