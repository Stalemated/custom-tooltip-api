package com.stalemated.customtooltips.core.header;

//? if <1.21.2 && fabric {
import java.util.List;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.stalemated.customtooltips.api.enums.ItemModelDisplay.DEFAULT;
import static com.stalemated.customtooltips.api.enums.ItemModelDisplay.HIDE;
import static com.stalemated.customtooltips.api.enums.ItemModelDisplay.SHOW;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ItemModelRuleTest {
    @BeforeAll
    static void bootMinecraft() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void equipmentIsArmorElytraShieldsWeaponsAndTools() {
        ItemModelRule equipment = ItemModelRule.of(ItemModelMode.EQUIPMENT, List.of());
        List<Item> expected = List.of(Items.LEATHER_BOOTS, Items.ELYTRA, Items.SHIELD, Items.IRON_SWORD, Items.IRON_PICKAXE, Items.BOW, Items.CROSSBOW, Items.TRIDENT);
        List<Item> others = List.of(Items.GOLDEN_APPLE, Items.STICK, Items.STONE);

        assertEquals(expected, expected.stream().filter(item -> equipment.shows(new ItemStack(item), DEFAULT)).toList());
        assertEquals(List.of(), others.stream().filter(item -> equipment.shows(new ItemStack(item), DEFAULT)).toList());
    }

    //? if >=1.20.5 {
    /*@Test
    void aMaceIsEquipment() {
        assertTrue(ItemModelRule.of(ItemModelMode.EQUIPMENT, List.of()).shows(new ItemStack(Items.MACE), DEFAULT));
    }
    *///?}

    @Test
    void theTargetListWinsOverTheModeAndItsLastMatchOverTheOthers() {
        ItemModelRule rule = ItemModelRule.of(ItemModelMode.EQUIPMENT, List.of("minecraft:stick", "!minecraft:*", "minecraft:golden_apple", "not a target"));

        assertTrue(rule.shows(new ItemStack(Items.GOLDEN_APPLE), DEFAULT));
        assertFalse(rule.shows(new ItemStack(Items.STICK), DEFAULT));
        assertFalse(rule.shows(new ItemStack(Items.IRON_SWORD), DEFAULT));
    }

    @Test
    void anEntryWinsOverTheTargetListAndTheMode() {
        ItemModelRule rule = ItemModelRule.of(ItemModelMode.ALL, List.of("!minecraft:stick"));

        assertTrue(rule.shows(new ItemStack(Items.STICK), SHOW));
        assertFalse(rule.shows(new ItemStack(Items.IRON_SWORD), HIDE));
    }

    @Test
    void aTooltipWithoutItemHasNoModel() {
        assertFalse(ItemModelRule.of(ItemModelMode.ALL, List.of()).shows(ItemStack.EMPTY, SHOW));
    }
}
//?}
