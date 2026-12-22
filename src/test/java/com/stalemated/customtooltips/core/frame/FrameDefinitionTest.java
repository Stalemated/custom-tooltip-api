package com.stalemated.customtooltips.core.frame;

import com.stalemated.lib.util.ResourceIds;
import java.util.Map;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FrameDefinitionTest {

    @Test
    void aPiecePastTheTextureEdgeIsRejectedWithTheNumbers() {
        FrameDefinition tooWide = new FrameDefinition(ResourceIds.parse("prominent:textures/gui/molten_border.png"),
                Map.of(FramePiece.TOP_RIGHT, new FramePieceRegion(57, 1, 10, 7, 0, 0)));

        IllegalArgumentException outside = assertThrows(IllegalArgumentException.class, () -> tooWide.withTextureSize(64, 64));

        assertEquals("top_right reaches x 67 (u 57 + width 10), but prominent:textures/gui/molten_border.png is 64 px wide", outside.getMessage());
        assertEquals(128, tooWide.withTextureSize(128, 128).textureWidth());
    }
}
