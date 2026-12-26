package com.stalemated.customtooltips.core.header;

//? if fabric && <1.21.2 {
import java.util.List;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WornArmorTest {

    @BeforeAll
    static void bootMinecraft() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void onlyThePiecesAPlayerWearsAreArmor() {
        List<Item> armor = List.of(Items.TURTLE_HELMET, Items.IRON_CHESTPLATE, Items.CHAINMAIL_LEGGINGS, Items.LEATHER_BOOTS);
        List<Item> others = List.of(Items.DIAMOND_HORSE_ARMOR, Items.ELYTRA, Items.SHIELD, Items.CARVED_PUMPKIN, Items.IRON_SWORD);

        assertEquals(armor, armor.stream().filter(item -> WornArmor.isArmor(new ItemStack(item))).toList());
        assertEquals(List.of(), others.stream().filter(item -> WornArmor.isArmor(new ItemStack(item))).toList());
    }
}
//?}
