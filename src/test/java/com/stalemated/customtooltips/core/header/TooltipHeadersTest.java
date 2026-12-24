package com.stalemated.customtooltips.core.header;

//? if <1.21.2 {
import com.stalemated.customtooltips.api.TooltipHeader;
//? if fabric {
import com.stalemated.customtooltips.config.TooltipConfig;
import com.stalemated.customtooltips.core.CurrentTooltip;
import com.stalemated.customtooltips.core.TooltipLook;
//?}
import com.stalemated.customtooltips.core.TooltipDecoration;
import com.stalemated.customtooltips.core.TooltipDecorations;
import com.stalemated.customtooltips.core.header.ItemTooltipHeader.Below;
import java.util.List;
//? if fabric {
import net.minecraft.SharedConstants;
//?}
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
//? if fabric {
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
//?}
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertSame;

class TooltipHeadersTest {
    private static final ClientTooltipComponent NAME = new Line(50);
    private static final ClientTooltipComponent LORE = new Line(80);
    private static final ItemModelBox NO_MODEL = null;
    private static final ItemModelBox MODEL = new ItemModelBox(null);

    @AfterEach
    void removeOtherMods() {
        TooltipDecorations.shareWith(List.of(), List.of());
    }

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

    @Test
    void takingTheHeaderAwayGivesTheTooltipItsLinesBack() {
        List<ClientTooltipComponent> components = List.of(NAME, LORE);
        TooltipHeader wrappedName = new ItemTooltipHeader(List.of(NAME, NAME), MODEL, Below.SEPARATOR);

        assertEquals(components, TooltipHeaders.withoutHeader(TooltipHeaders.withHeader(components, MODEL, true)));
        assertEquals(List.of(NAME, NAME, LORE), TooltipHeaders.withoutHeader(List.of(wrappedName, LORE)));
        assertSame(components, TooltipHeaders.withoutHeader(components));
        assertEquals(List.of(), TooltipHeaders.withoutHeader(List.of()));
    }

    //? if fabric {
    @Test
    void theHeaderIsLeftToAModThatDrawsItsOwn() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
        List<ClientTooltipComponent> components = List.of(NAME, LORE);
        TooltipConfig config = new TooltipConfig();
        config.title_separator = true;

        CurrentTooltip.render(TooltipLook.VANILLA, new ItemStack(Items.STICK), () -> {
            TooltipDecorations.shareWith(List.of((decoration, stack) -> decoration == TooltipDecoration.SHADOW), List.of());
            assertInstanceOf(TooltipHeader.class, TooltipHeaders.addTo(components, config).get(0));

            TooltipDecorations.shareWith(List.of((decoration, stack) -> decoration == TooltipDecoration.HEADER), List.of());
            assertSame(components, TooltipHeaders.addTo(components, config));
            assertInstanceOf(TooltipHeader.class, TooltipHeaders.addInTierify(components, config).get(0));
        });
    }
    //?}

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
