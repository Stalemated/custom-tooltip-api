package com.stalemated.customtooltips.core.header;

//? if <1.21.2 {
import com.stalemated.customtooltips.api.TooltipHeader;
import com.stalemated.customtooltips.core.header.ItemTooltipHeader.Below;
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
    private static final ItemModelBox NO_MODEL = null;
    private static final ItemModelBox MODEL = new ItemModelBox(null);

    @Test
    void theHeaderTakesThePlaceOfTheNameAndMakesRoomForTheSeparator() {
        List<ClientTooltipComponent> withHeader = TooltipHeaders.withHeader(List.of(NAME, LORE), NO_MODEL, true);

        TooltipHeader header = assertInstanceOf(TooltipHeader.class, withHeader.get(0));
        assertEquals(List.of(NAME), header.title());
        assertEquals(List.of(LORE), withHeader.subList(1, withHeader.size()));
        assertEquals(14, header.getHeight());
        assertEquals(50, header.getWidth(null));
    }

    @Test
    void withoutModelOrSeparatorTheTooltipStaysTheSame() {
        List<ClientTooltipComponent> components = List.of(NAME, LORE);
        List<ClientTooltipComponent> onlyName = List.of(NAME);

        assertSame(components, TooltipHeaders.withHeader(components, NO_MODEL, false));
        assertSame(onlyName, TooltipHeaders.withHeader(onlyName, NO_MODEL, true));
    }

    @Test
    void theModelBoxPushesTheNameToTheRightAndSetsTheHeight() {
        TooltipHeader header = (TooltipHeader) TooltipHeaders.withHeader(List.of(NAME, LORE), MODEL, true).get(0);

        assertEquals(22, header.modelWidth());
        assertEquals(72, header.getWidth(null));
        assertEquals(24, header.getHeight());
    }

    @Test
    void aTooltipWithOnlyItsNameShowsTheModelWithoutSeparator() {
        TooltipHeader header = (TooltipHeader) TooltipHeaders.withHeader(List.of(NAME), MODEL, true).get(0);

        assertEquals(22, header.getHeight());
    }

    @Test
    void aHeaderWithALongerTitleGrowsPastTheModelBox() {
        TooltipHeader header = new ItemTooltipHeader(List.of(NAME), MODEL, Below.SEPARATOR).withTitle(List.of(new Line(30), new Line(42), new Line(10)));

        assertEquals(34, header.getHeight());
        assertEquals(64, header.getWidth(null));
    }

    @Test
    void aTooltipThatAlreadyHasItsHeaderDoesNotGetAnother() {
        List<ClientTooltipComponent> withHeader = TooltipHeaders.withHeader(List.of(NAME, LORE), MODEL, true);

        assertSame(withHeader, TooltipHeaders.withHeader(withHeader, MODEL, true));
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
