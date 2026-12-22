package com.stalemated.customtooltips.core.frame;

import com.google.gson.JsonParser;
import com.stalemated.lib.util.ResourceIds;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FrameDefinitionReaderTest {
    private static final ResourceLocation MOLTEN = ResourceIds.of("prominent", "molten");

    @Test
    void theMoltenFrameReadsItsThreeTopPieces() {
        FrameDefinition molten = read("""
                {
                  // only the top row of the texture has pieces
                  "texture": "prominent:textures/gui/molten_border.png",
                  "top_left": { "u": 2, "v": 1, "width": 5, "height": 7, "x": -1, "y": -2 },
                  "top": { "u": 9, "v": 1, "width": 46, "height": 7 },
                  "top_right": { "u": 57, "v": 1, "width": 5, "height": 7 }
                }
                """);

        assertEquals(ResourceIds.parse("prominent:textures/gui/molten_border.png"), molten.texture());
        assertEquals(Map.of(
                FramePiece.TOP_LEFT, new FramePieceRegion(2, 1, 5, 7, -1, -2),
                FramePiece.TOP, new FramePieceRegion(9, 1, 46, 7, 0, 0),
                FramePiece.TOP_RIGHT, new FramePieceRegion(57, 1, 5, 7, 0, 0)
        ), molten.pieces());
    }

    @Test
    void aFrameWithoutTextureUsesThePngWithItsName() {
        FrameDefinition molten = read("{ \"top\": { \"u\": 0, \"v\": 0, \"width\": 4, \"height\": 4 } }");

        assertEquals(ResourceIds.parse("prominent:textures/gui/tooltip_frames/molten.png"), molten.texture());
    }

    @Test
    void anUnknownKeyIsRejectedWithItsName() {
        IllegalArgumentException typo = assertThrows(IllegalArgumentException.class,
                () -> read("{ \"topleft\": { \"u\": 0, \"v\": 0, \"width\": 4, \"height\": 4 } }"));

        assertEquals("unknown key 'topleft', expected texture or one of [top_left, top, top_right, bottom_left, bottom, bottom_right]", typo.getMessage());
    }

    @Test
    void aFractionalOffsetIsRejectedWithItsValue() {
        IllegalArgumentException fraction = assertThrows(IllegalArgumentException.class,
                () -> read("{ \"top\": { \"u\": 0, \"v\": 0, \"width\": 4, \"height\": 4, \"x\": 1.5 } }"));

        assertEquals("top.x must be a whole number, got 1.5", fraction.getMessage());
    }

    private static FrameDefinition read(String json) {
        return FrameDefinitionReader.read(MOLTEN, JsonParser.parseString(json));
    }
}
