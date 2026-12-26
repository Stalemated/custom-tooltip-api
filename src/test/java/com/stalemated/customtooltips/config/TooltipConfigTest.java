package com.stalemated.customtooltips.config;

import com.stalemated.customtooltips.core.header.ItemModelMode;
import com.stalemated.lib.config.LocalConfigManager;
import com.stalemated.lib.config.SLibConfig;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TooltipConfigTest {

    @Test
    void aNewConfigStartsWithEveryLookOn() {
        TooltipConfig config = new TooltipConfig();

        assertEveryNewLookIsOn(config);
        assertTrue(config.align_attribute_icons);
    }

    @Test
    void aConfigFromAnOlderVersionGetsTheNewLooksAndKeepsItsChoices(@TempDir Path folder) throws IOException {
        Path file = Files.writeString(folder.resolve("config.json5"), "{\"align_attribute_icons\": false}");
        LocalConfigManager<TooltipConfig> config = SLibConfig.local("custom_tooltip_api", TooltipConfig.class)
                .configPath(file)
                .build();

        config.register();

        assertEveryNewLookIsOn(config.get());
        assertFalse(config.get().align_attribute_icons);
    }

    private static void assertEveryNewLookIsOn(TooltipConfig config) {
        assertEquals(ItemModelMode.ALL, config.item_model);
        assertTrue(config.item_model_worn_armor);
        assertTrue(config.title_separator);
        assertTrue(config.tooltip_shadow);
        assertTrue(config.rarity_border);
    }
}
