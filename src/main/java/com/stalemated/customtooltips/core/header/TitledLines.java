package com.stalemated.customtooltips.core.header;

//? if <1.21.2 {
import com.stalemated.customtooltips.core.CurrentTooltip;
import com.stalemated.lib.util.style.TooltipStyleUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.FormattedText;

record TitledLines(List<ClientTooltipComponent> title, List<ClientTooltipComponent> body) {

    static TitledLines of(List<ClientTooltipComponent> components) {
        return of(components, CurrentTooltip.lastName(), TooltipStyleUtils::getComponentString);
    }

    static TitledLines of(List<ClientTooltipComponent> components, FormattedText name, Function<ClientTooltipComponent, String> textOf) {
        int[] nameLetters = letters(plainText(name));
        List<ClientTooltipComponent> title = new ArrayList<>();
        List<ClientTooltipComponent> body = new ArrayList<>();
        StringBuilder titleText = new StringBuilder();
        for (ClientTooltipComponent component : components) {
            String text = textOf.apply(component);
            if (text.isEmpty() || letters(titleText).length >= nameLetters.length) {
                body.add(component);
                continue;
            }
            title.add(component);
            titleText.append(text);
        }

        boolean startsWithName = !title.isEmpty() && title.get(0) == components.get(0) && Arrays.equals(letters(titleText), nameLetters);
        return startsWithName ? new TitledLines(title, body) : new TitledLines(List.of(components.get(0)), components.subList(1, components.size()));
    }

    private static int[] letters(CharSequence text) {
        return text.codePoints().filter(codePoint -> !Character.isWhitespace(codePoint)).sorted().toArray();
    }

    private static CharSequence plainText(FormattedText text) {
        return TooltipStyleUtils.convertOrderedTextToMutable(Language.getInstance().getVisualOrder(text)).getString();
    }
}
//?}
