package com.stalemated.customtooltips.gui;

import com.google.gson.JsonParseException;
import com.stalemated.customtooltips.TooltipEntry;
import com.stalemated.customtooltips.config.CustomTooltipsConfigRegistry;
import com.stalemated.lib.config.ConfigManager;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Function;
import net.minecraft.client.Minecraft;

import static com.stalemated.customtooltips.CustomTooltips.LOGGER;

public final class TooltipClipboard {
    private static final Map<String, Function<TooltipEntry, Object>> REQUIRED_FIELDS = Map.of(
            "target", entry -> entry.target,
            "text", entry -> entry.text,
            "style", entry -> entry.style,
            "colors", entry -> entry.colors,
            "border_colors", entry -> entry.borderColors,
            "background_colors", entry -> entry.backgroundColors,
            "background_texture", entry -> entry.backgroundTexture,
            "font", entry -> entry.font
    );

    private TooltipClipboard() {
    }

    public static void copy(TooltipEntry entry) {
        Minecraft.getInstance().keyboardHandler.setClipboard(CustomTooltipsConfigRegistry.CONFIG.toJson(entry));
    }

    public static Optional<TooltipEntry> paste() {
        return read(Minecraft.getInstance().keyboardHandler.getClipboard(), CustomTooltipsConfigRegistry.CONFIG);
    }

    static Optional<TooltipEntry> read(String clipboard, ConfigManager<?> config) {
        TooltipEntry entry;
        try {
            entry = config.fromJson(clipboard, TooltipEntry.class);
        } catch (JsonParseException e) {
            LOGGER.warn("Clipboard does not hold a tooltip entry: {}", e.getMessage());
            return Optional.empty();
        }
        if (entry == null) {
            LOGGER.warn("Clipboard does not hold a tooltip entry");
            return Optional.empty();
        }
        List<String> missing = missingFields(entry);
        if (!missing.isEmpty()) {
            LOGGER.warn("Clipboard tooltip entry has no value for {}", missing);
            return Optional.empty();
        }

        entry.uuid = UUID.randomUUID();
        entry.apiEntry = false;
        entry.apiId = null;
        return Optional.of(entry);
    }

    private static List<String> missingFields(TooltipEntry entry) {
        return REQUIRED_FIELDS.entrySet().stream()
                .filter(field -> field.getValue().apply(entry) == null)
                .map(Map.Entry::getKey)
                .sorted()
                .toList();
    }
}
