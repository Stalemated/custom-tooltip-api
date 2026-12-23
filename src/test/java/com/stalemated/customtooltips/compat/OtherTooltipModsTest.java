package com.stalemated.customtooltips.compat;

import com.stalemated.customtooltips.core.CurrentTooltip;
import com.stalemated.customtooltips.core.TooltipDecoration;
import com.stalemated.customtooltips.core.TooltipDecorations;
import com.stalemated.customtooltips.core.TooltipLook;
import com.stalemated.customtooltips.core.TooltipMod;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.world.item.ItemStack;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OtherTooltipModsTest {
    private static final ItemStack NO_STACK = null;

    @AfterEach
    void removeOtherMods() {
        TooltipDecorations.shareWith(List.of(), List.of());
    }

    @Test
    void aVersionWhoseOptionsCannotBeReadKeepsTheWholeTooltip() {
        AtomicInteger reads = new AtomicInteger();
        TooltipMod changed = OtherTooltipMods.reading("legendarytooltips", (decoration, stack) -> {
            reads.incrementAndGet();
            throw new NoSuchFieldError("tooltipShadow");
        });

        assertTrue(changed.draws(TooltipDecoration.SHADOW, NO_STACK));
        assertTrue(changed.draws(TooltipDecoration.HEADER, NO_STACK));
        assertEquals(1, reads.get());
    }

    @Test
    void withoutSmartTooltipScrollNoModReachesTierifyTooltips() {
        OtherTooltipMods.detect(Set.of("legendarytooltips", "tooltipoverhaul", "obscure_tooltips")::contains);

        CurrentTooltip.render(TooltipLook.VANILLA, NO_STACK, () -> assertTrue(TooltipDecorations.isShownInTierify(TooltipDecoration.HEADER)));
    }

    @Test
    void smartTooltipScrollDoesNotTakeObscureTooltipsToTierify() {
        OtherTooltipMods.detect(Set.of("obscure_tooltips", "smart_tooltip_scroll")::contains);

        CurrentTooltip.render(TooltipLook.VANILLA, NO_STACK, () -> assertTrue(TooltipDecorations.isShownInTierify(TooltipDecoration.HEADER)));
    }
}
