package com.stalemated.customtooltips.compat.ae2;

//? if fabric && ae2 {
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import com.stalemated.customtooltips.core.CurrentTooltip;
import java.util.concurrent.atomic.AtomicReference;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.material.Fluids;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Ae2CompatTest {

    @BeforeAll
    static void bootMinecraft() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void aStoredItemHasTheTooltipOfThatItem() {
        ItemStack usedBow = new ItemStack(Items.BOW);
        usedBow.setDamageValue(7);
        AtomicReference<ItemStack> shown = new AtomicReference<>();

        Ae2Compat.renderTooltip(AEItemKey.of(usedBow), () -> shown.set(CurrentTooltip.stack()));

        assertTrue(ItemStack.matches(usedBow, shown.get()));
        assertFalse(CurrentTooltip.isStyled());
    }

    @Test
    void aStoredFluidHasALookButNoItem() {
        AtomicReference<ItemStack> shown = new AtomicReference<>();

        Ae2Compat.renderTooltip(AEFluidKey.of(Fluids.WATER), () -> {
            assertTrue(CurrentTooltip.isStyled());
            shown.set(CurrentTooltip.stack());
        });

        assertTrue(shown.get().isEmpty());
    }
}
//?}
