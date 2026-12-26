package com.stalemated.customtooltips.core;

//? if fabric && <1.21.2 {
import java.util.ArrayList;
import java.util.List;
import net.minecraft.SharedConstants;
import net.minecraft.network.chat.Component;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ItemLinesTest {
    private static ItemStack bow;

    private final List<Component> lines = new ArrayList<>(List.of(Component.literal("Bow"), Component.literal("Unbreakable")));

    @BeforeAll
    static void bootMinecraft() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
        bow = new ItemStack(Items.BOW);
    }

    @Test
    void aModThatDrawsTheLinesOfAnItemDrawsThatItem() {
        ItemLines.record(bow, this.lines);

        assertSame(bow, ItemLines.stackOf(this.lines));
    }

    @Test
    void aCopyWithMoreLinesIsStillTheTooltipOfTheItem() {
        ItemLines.record(bow, this.lines);
        List<Component> withStock = new ArrayList<>(this.lines);
        withStock.add(Component.literal("Stored: 64"));

        assertSame(bow, ItemLines.stackOf(withStock));
    }

    @Test
    void aTitleChangedByAnotherModStillBelongsToTheItem() {
        ItemLines.record(bow, this.lines);
        this.lines.set(0, Component.literal("Epic Bow"));

        assertSame(bow, ItemLines.stackOf(this.lines));
    }

    @Test
    void anotherTooltipWithTheSameTextIsNotTheItem() {
        ItemLines.record(bow, this.lines);

        assertTrue(ItemLines.stackOf(List.of(Component.literal("Bow"))).isEmpty());
        assertTrue(ItemLines.stackOf(List.of()).isEmpty());
    }

    @Test
    void aModThatDrawsOnlyTheNameDrawsThatItem() {
        Component name = Component.literal("Bow");
        ItemLines.recordName(bow, name);

        assertSame(bow, ItemLines.stackNamed(name));
        assertTrue(ItemLines.stackNamed(Component.literal("Bow")).isEmpty());
    }

    @Test
    void theNameOfAnotherItemDoesNotReplaceTheLinesBeingDrawn() {
        ItemLines.record(bow, this.lines);
        ItemLines.recordName(new ItemStack(Items.STICK), Component.literal("Stick"));

        assertSame(bow, ItemLines.stackOf(this.lines));
    }

    @Test
    void linesMadeOnAnotherThreadDoNotReplaceTheOnesBeingDrawn() throws InterruptedException {
        ItemLines.record(bow, this.lines);

        Thread searchIndex = new Thread(() -> ItemLines.record(new ItemStack(Items.STICK), new ArrayList<>(List.of(Component.literal("Stick")))));
        searchIndex.start();
        searchIndex.join();

        assertSame(bow, ItemLines.stackOf(this.lines));
    }
}
//?}
