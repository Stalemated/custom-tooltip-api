package com.stalemated.customtooltips.core;

//? if <1.21.2 && fabric {
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class RarityBorderTest {
    @BeforeAll
    static void bootMinecraft() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void theBorderTakesTheColorOfTheRarity() {
        assertEquals(new BorderColors(0xFFFF55FF, 0xFF7F2A7F), RarityBorder.of(new ItemStack(Items.COMMAND_BLOCK)));
    }

    @Test
    void commonItemsAndTooltipsWithoutItemKeepTheirBorder() {
        assertNull(RarityBorder.of(new ItemStack(Items.STICK)));
        assertNull(RarityBorder.of(ItemStack.EMPTY));
    }
}
//?}
