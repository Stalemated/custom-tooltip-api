package com.stalemated.customtooltips.compat.jei;

//? if jei && fabric {
import com.mojang.datafixers.util.Either;
import com.stalemated.customtooltips.core.CurrentTooltip;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import net.minecraft.SharedConstants;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;

class JeiCompatTest {
    @BeforeAll
    static void bootMinecraft() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void aPinnedTooltipIsDrawnWithItsOwnNameAndNotTheLastOneShown() {
        FormattedText pinned = Component.literal("Golden Axe");
        AtomicReference<FormattedText> nameWhileDrawing = new AtomicReference<>();
        CurrentTooltip.recordName(Component.literal("Stick"));

        JeiCompat.renderTooltip(new ItemStack(Items.GOLDEN_AXE), List.of(Either.left(pinned), Either.left(Component.literal("Mines wood"))), () -> nameWhileDrawing.set(CurrentTooltip.lastName()));

        assertSame(pinned, nameWhileDrawing.get());
    }
}
//?}
