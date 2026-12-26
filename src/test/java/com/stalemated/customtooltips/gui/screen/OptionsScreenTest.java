package com.stalemated.customtooltips.gui.screen;

import com.google.gson.JsonParser;
import com.stalemated.customtooltips.config.TooltipConfig;
import com.stalemated.customtooltips.core.header.ItemModelMode;
import com.stalemated.lib.compat.yacl.SLibTesting;
import com.stalemated.lib.compat.yacl.builder.YaclScreenBuilder;
import com.stalemated.lib.config.InMemoryConfigManager;
import dev.isxander.yacl3.api.ListOption;
import dev.isxander.yacl3.api.OptionGroup;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OptionsScreenTest {
    @Test
    void theOptionsScreenBuilds() throws Exception {
        SLibTesting.assertScreenBuilds(optionsScreen(true), englishLang());
    }

    @Test
    void everyOptionIsExplained() throws Exception {
        Set<String> translated = englishKeys();
        List<String> unexplained = optionsScreen().buildLib().categories().stream()
                .flatMap(category -> category.groups().stream())
                .flatMap(OptionsScreenTest::optionNames)
                .map(name -> ((TranslatableContents) name.getContents()).getKey() + ".desc")
                .filter(key -> !translated.contains(key))
                .toList();

        assertEquals(List.of(), unexplained);
    }

    @Test
    void everyItemModelModeHasAName() throws Exception {
        Set<String> translated = englishKeys();
        List<String> unnamed = Arrays.stream(ItemModelMode.values())
                .map(mode -> "customtooltips.options_screen.option.item_model.value." + mode.name().toLowerCase(Locale.ROOT))
                .filter(key -> !translated.contains(key))
                .toList();

        assertEquals(List.of(), unnamed);
    }

    @Test
    void theKeybindTipShowsOnlyWhileTheKeyIsNotSet() {
        assertTrue(groupNames(optionsScreen(true)).contains("customtooltips.options_screen.group.keybind"));
        assertFalse(groupNames(optionsScreen(false)).contains("customtooltips.options_screen.group.keybind"));
    }

    private static List<String> groupNames(YaclScreenBuilder screen) {
        return screen.buildLib().categories().stream()
                .flatMap(category -> category.groups().stream())
                .map(group -> group.name().getString())
                .toList();
    }

    private static Stream<Component> optionNames(OptionGroup group) {
        if (group instanceof ListOption<?>) return Stream.of(group.name());
        return group.options().stream().map(option -> option.name());
    }

    private static YaclScreenBuilder optionsScreen() {
        return optionsScreen(false);
    }

    private static YaclScreenBuilder optionsScreen(boolean suggestsKeybind) {
        return OptionsScreen.builder(null, new InMemoryConfigManager<>(new TooltipConfig(), TooltipConfig::new, null), suggestsKeybind);
    }

    private static Set<String> englishKeys() throws Exception {
        return JsonParser.parseString(Files.readString(englishLang())).getAsJsonObject().keySet();
    }

    private static Path englishLang() throws Exception {
        return Path.of(OptionsScreenTest.class.getResource("/assets/custom-tooltip-api/lang/en_us.json").toURI());
    }
}
