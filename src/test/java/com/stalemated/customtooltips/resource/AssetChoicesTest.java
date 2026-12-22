package com.stalemated.customtooltips.resource;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AssetChoicesTest {
    @Test
    void theFirstFrameChoiceRemovesTheFrame() {
        assertEquals(List.of(""), AssetChoices.frames());
    }
}
