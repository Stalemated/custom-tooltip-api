package com.stalemated.customtooltips.core.header;

//? if <1.21.2 {
import com.stalemated.lib.util.style.TooltipStyleUtils;
import java.util.List;
import java.util.stream.Stream;
import net.minecraft.client.StringSplitter;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.Style;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TitledLinesTest {
    private static final Component LONG_NAME = Component.literal("\u00a76Golden Axe\u00a7r of the ").append(Component.literal("very long name that does not fit in one line").withStyle(style -> style.withBold(true)));
    private static final ClientTooltipComponent LORE = new Line("Mines wood");
    private static final ClientTooltipComponent IMAGE = new Line("");

    @Test
    void aNameSplitInSeveralLinesKeepsThemAllInTheTitle() {
        List<ClientTooltipComponent> name = split(LONG_NAME);

        assertEquals(3, name.size());
        assertEquals(new TitledLines(name, List.of(LORE, LORE)), titled(LONG_NAME, Stream.concat(name.stream(), Stream.of(LORE, LORE)).toList()));
        assertEquals(new TitledLines(name, List.of()), titled(LONG_NAME, name));
    }

    @Test
    void aBodyLineThatRepeatsTheNameStaysInTheBody() {
        ClientTooltipComponent name = new Line("Golden Axe");

        assertEquals(new TitledLines(List.of(name), List.of(name, LORE)), titled(Component.literal("Golden Axe"), List.of(name, name, LORE)));
    }

    @Test
    void anImagePutBetweenTheLinesOfTheNameGoesToTheBody() {
        List<ClientTooltipComponent> name = split(LONG_NAME);

        assertEquals(new TitledLines(name, List.of(IMAGE, LORE)), titled(LONG_NAME, List.of(name.get(0), IMAGE, name.get(1), name.get(2), LORE)));
    }

    @Test
    void aRightToLeftNameIsRecognizedEvenWhenEachLineIsReversedOnItsOwn() {
        List<ClientTooltipComponent> name = List.of(new Line("tfel ot thgir"), new Line("eman"));

        assertEquals(new TitledLines(name, List.of(LORE)), titled(Component.literal("right to left name"), List.of(name.get(0), name.get(1), LORE)));
    }

    @Test
    void whenTheLinesAreNotTheRecordedNameOnlyTheFirstOneIsTheTitle() {
        ClientTooltipComponent otherName = new Line("Stick");

        assertEquals(new TitledLines(List.of(otherName), List.of(LORE)), titled(LONG_NAME, List.of(otherName, LORE)));
        assertEquals(new TitledLines(List.of(otherName), List.of(LORE)), titled(FormattedText.EMPTY, List.of(otherName, LORE)));
        assertEquals(new TitledLines(List.of(IMAGE), List.of(otherName, LORE)), titled(Component.literal("Stick"), List.of(IMAGE, otherName, LORE)));
    }

    private static TitledLines titled(FormattedText name, List<ClientTooltipComponent> components) {
        return TitledLines.of(components, name, component -> ((Line) component).text());
    }

    private static List<ClientTooltipComponent> split(Component name) {
        return new StringSplitter((codePoint, style) -> 1).splitLines(name, 24, Style.EMPTY).stream()
                .map(line -> TooltipStyleUtils.convertOrderedTextToMutable(Language.getInstance().getVisualOrder(line)).getString())
                .<ClientTooltipComponent>map(Line::new)
                .toList();
    }

    private record Line(String text) implements ClientTooltipComponent {
        @Override
        public int getHeight() {
            return 10;
        }

        @Override
        public int getWidth(Font font) {
            return this.text.length();
        }
    }
}
//?}
