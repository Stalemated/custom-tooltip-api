package com.stalemated.customtooltips.core.background;

import com.stalemated.customtooltips.core.frame.FramePiece;
import com.stalemated.customtooltips.core.frame.FramePieceRegion;
import com.stalemated.customtooltips.core.frame.TooltipFrame;
import com.stalemated.lib.util.ResourceIds;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TextureQuadsTest {

    @Test
    void nineSliceFillsTheBackgroundExactly() {
        List<TexturedQuad> quads = TextureQuads.nineSlice(UvRect.FULL, 10, 20, 100, 40, 100);

        int area = quads.stream().mapToInt(quad -> quad.width() * quad.height()).sum();
        assertEquals(100 * 40, area);
        assertTrue(quads.stream().allMatch(quad -> quad.x() >= 10 && quad.right() <= 110 && quad.y() >= 20 && quad.bottom() <= 60));
    }

    @Test
    void framePiecesSitOnTheirCornerOrEdgeCenterPlusTheirOffset() {
        TooltipFrame frame = new TooltipFrame(ResourceIds.parse("prominent:textures/gui/molten_border.png"), 128, 64, Map.of(
                FramePiece.TOP, new FramePieceRegion(9, 1, 46, 7, 0, -2),
                FramePiece.BOTTOM_RIGHT, new FramePieceRegion(57, 1, 5, 7, 1, 0)
        ));

        Map<Integer, TexturedQuad> byWidth = TextureQuads.frame(frame, 10, 20, 100, 40).stream()
                .collect(Collectors.toMap(TexturedQuad::width, quad -> quad));

        TexturedQuad top = byWidth.get(46);
        assertEquals(10 + 27, top.x());
        assertEquals(20 - 2, top.y());
        assertEquals(9 / 128.0f, top.minU(), 1.0e-6f);
        assertEquals(8 / 64.0f, top.maxV(), 1.0e-6f);

        TexturedQuad bottomRight = byWidth.get(5);
        assertEquals(110 - 5 + 1, bottomRight.x());
        assertEquals(60 - 7, bottomRight.y());
    }

    @Test
    void repeatingTilesCutTheLastTileAtTheEdge() {
        List<TexturedQuad> quads = TextureQuads.repeating(UvRect.FULL, 0, 0, 100, 64, 100);

        TexturedQuad last = quads.get(quads.size() - 1);
        assertEquals(2, quads.size());
        assertEquals(64, last.x());
        assertEquals(36, last.width());
        assertEquals(36 / 64.0f, last.maxU(), 1.0e-6f);
    }
}
