package com.stalemated.customtooltips.gui.screen;

import com.stalemated.customtooltips.CustomTooltips;
import com.stalemated.customtooltips.config.CustomTooltipsConfigRegistry;
import com.stalemated.customtooltips.config.TooltipConfig;
import com.stalemated.lib.compat.yacl.builder.YaclScreenBuilder;
import com.stalemated.lib.config.ConfigManager;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class OptionsScreen {
    private static final String TRANSLATION_PREFIX = CustomTooltips.MOD_ID + ".options_screen";

    public static Screen create(Screen parent) {
        return builder(parent, CustomTooltipsConfigRegistry.CONFIG).generateScreen();
    }

    static YaclScreenBuilder builder(Screen parent, ConfigManager<TooltipConfig> config) {
        Component title = Component.translatable(TRANSLATION_PREFIX + ".title");

        return YaclScreenBuilder.create(parent, title, TRANSLATION_PREFIX)
                .category(config, "options", cat ->
                        cat.name(title)
                        .group("tooltip", grp ->
                                grp.include("align_attribute_icons")
                                //? if <1.21.2 {
                                .include("title_separator", "tooltip_shadow", "rarity_border")
                                //?}
                        )
                        //? if <1.21.2 {
                        .group("item_model", grp -> grp.include("item_model", "item_model_worn_armor", "item_model_rotation_speed"))
                        .listOption("item_model_targets")
                        //?}
                        .group("text_boxes", grp -> grp.include("enable_double_click_selection"))
                );
    }
}
