package com.stalemated.customtooltips.gui.screen;

import com.stalemated.customtooltips.TooltipEntry;
import com.stalemated.lib.compat.yacl.SLibTesting;
import com.stalemated.lib.compat.yacl.builder.YaclScreenBuilder;
import com.stalemated.lib.config.InMemoryConfigManager;
import dev.isxander.yacl3.api.Option;
import net.minecraft.network.chat.Component;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TooltipEditScreenTest {
    @Test
    void theEditScreenBuilds() throws Exception {
        SLibTesting.assertScreenBuilds(screenOf(new TooltipEntry()), englishLang());
    }

    @Test
    void framesOfTheConfigFolderShowOnlyTheirName() {
        assertEquals("molten", shownFrame("custom_tooltip_api:molten"));
        assertEquals("prominent:molten", shownFrame("prominent:molten"));
    }

    @Test
    void anEntryWithoutFrameShowsNone() throws Exception {
        String noneKey = shownFrame("");

        assertEquals("customtooltips.option.frame.value.none", noneKey);
        assertTrue(Files.readString(englishLang()).contains('"' + noneKey + '"'));
    }

    private static String shownFrame(String frameId) {
        TooltipEntry entry = new TooltipEntry();
        entry.frame = frameId;
        return screenOf(entry).buildLib().categories().stream()
                .flatMap(category -> category.groups().stream())
                .flatMap(group -> group.options().stream())
                .filter(option -> option.name().equals(Component.translatable("customtooltips.option.frame")))
                .map(TooltipEditScreenTest::shownValue)
                .findFirst()
                .orElseThrow(() -> new AssertionError("The edit screen has no frame option"));
    }

    private static String shownValue(Option<?> option) {
        return option.controller().formatValue().getString();
    }

    private static YaclScreenBuilder screenOf(TooltipEntry entry) {
        return TooltipEditScreen.builder(null, new InMemoryConfigManager<>(entry, TooltipEntry::new, null), List.of("minecraft:default"), List.of(), List.of(""));
    }

    private static Path englishLang() throws Exception {
        return Path.of(TooltipEditScreenTest.class.getResource("/assets/custom-tooltip-api/lang/en_us.json").toURI());
    }
}
