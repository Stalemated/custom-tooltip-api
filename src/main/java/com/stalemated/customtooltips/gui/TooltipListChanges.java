package com.stalemated.customtooltips.gui;

import com.stalemated.customtooltips.config.CustomTooltipsConfigRegistry;
import com.stalemated.customtooltips.config.TooltipConfig;
import java.io.UncheckedIOException;
import java.util.function.Consumer;

import static com.stalemated.customtooltips.CustomTooltips.LOGGER;

public final class TooltipListChanges {
    private TooltipListChanges() {
    }

    public static boolean save(Consumer<TooltipConfig> change) {
        try {
            CustomTooltipsConfigRegistry.CONFIG.modify(change);
            return true;
        } catch (UncheckedIOException e) {
            LOGGER.error("Did not apply a tooltip list change because the config could not be saved: {}", e.getMessage());
            TooltipListToasts.showSaveFailedToast();
            return false;
        }
    }
}
