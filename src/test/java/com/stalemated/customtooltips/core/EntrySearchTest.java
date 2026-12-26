package com.stalemated.customtooltips.core;

import com.stalemated.customtooltips.TooltipEntry;
import net.minecraft.SharedConstants;
//? if >=26.1 {
/*import net.minecraft.core.component.DataComponentInitializers;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.registries.VanillaRegistries;
*///?}
import net.minecraft.server.Bootstrap;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EntrySearchTest {
    //? if fabric {
    @BeforeAll
    static void bootMinecraft() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
        //? if >=26.3 {
        /*BuiltInRegistries.DATA_COMPONENT_INITIALIZERS.build(VanillaRegistries.createWorldLookup()).forEach(DataComponentInitializers.PendingComponents::apply);
        *///?} elif >=26.1 {
        /*BuiltInRegistries.DATA_COMPONENT_INITIALIZERS.build(VanillaRegistries.createLookup()).forEach(DataComponentInitializers.PendingComponents::apply);
        *///?}
    }

    @Test
    void aTextSearchLooksAtTheTargetAndTheText() {
        TooltipEntry entry = entryFor("regex:mcda:.*fox_armor_.*");
        entry.text.add("Fox Pounce");

        assertTrue(EntrySearch.of("FOX_ARMOR").matches(entry));
        assertTrue(EntrySearch.of("pounce").matches(entry));
        assertFalse(EntrySearch.of("wolf").matches(entry));
    }

    @Test
    void anItemIdFindsOnlyTheEntriesThatApplyToThatItem() {
        List<String> targets = List.of("minecraft:diamond_sword", "regex:minecraft:.*_sword", "minecraft:*", "*", "!minecraft:apple", "!minecraft:diamond_sword", "minecraft:apple");

        EntrySearch search = EntrySearch.of("minecraft:diamond_sword");
        List<String> found = targets.stream().filter(target -> search.matches(entryFor(target))).toList();

        assertEquals(List.of("minecraft:diamond_sword", "regex:minecraft:.*_sword", "minecraft:*", "*", "!minecraft:apple"), found);
    }

    @Test
    void anUnfinishedItemIdSearchesTheText() {
        EntrySearch search = EntrySearch.of("minecraft:diamond_s");

        assertFalse(search.isForItem());
        assertTrue(search.matches(entryFor("minecraft:diamond_sword")));
        assertFalse(search.matches(entryFor("*")));
    }

    private static TooltipEntry entryFor(String target) {
        TooltipEntry entry = new TooltipEntry();
        entry.target = target;
        return entry;
    }
    //?}
}
