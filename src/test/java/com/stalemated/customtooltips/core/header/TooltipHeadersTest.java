package com.stalemated.customtooltips.core.header;

//? if <1.21.2 {
import com.stalemated.customtooltips.api.TooltipHeader;
import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertSame;

class TooltipHeadersTest {
    private static final ClientTooltipComponent NAME = new Line(50);
    private static final ClientTooltipComponent LORE = new Line(80);

    @Test
    void theHeaderTakesThePlaceOfTheNameAndMakesRoomForTheSeparator() {
        List<ClientTooltipComponent> withHeader = TooltipHeaders.withHeader(List.of(NAME, LORE));

        TooltipHeader header = assertInstanceOf(TooltipHeader.class, withHeader.get(0));
        assertEquals(List.of(NAME), header.title());
        assertEquals(List.of(LORE), withHeader.subList(1, withHeader.size()));
        assertEquals(14, header.getHeight());
        assertEquals(50, header.getWidth(null));
    }

    @Test
    void aTooltipWithOnlyItsNameHasNothingToSeparate() {
        List<ClientTooltipComponent> onlyName = List.of(NAME);

        assertSame(onlyName, TooltipHeaders.withHeader(onlyName));
    }

    @Test
    void aHeaderWithATitleInTwoLinesIsAsTallAsBothAndAsWideAsTheLongest() {
        TooltipHeader header = new ItemTooltipHeader(List.of(NAME)).withTitle(List.of(new Line(30), new Line(42)));

        assertEquals(24, header.getHeight());
        assertEquals(42, header.getWidth(null));
    }

    private record Line(int width) implements ClientTooltipComponent {
        @Override
        public int getHeight() {
            return 10;
        }

        @Override
        public int getWidth(Font font) {
            return this.width;
        }
    }
}
//?}
