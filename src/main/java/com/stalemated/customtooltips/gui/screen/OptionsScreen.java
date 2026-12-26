package com.stalemated.customtooltips.gui.screen;

import com.stalemated.customtooltips.CustomTooltips;
import com.stalemated.customtooltips.config.CustomTooltipsConfigRegistry;
import com.stalemated.customtooltips.config.TooltipConfig;
import com.stalemated.customtooltips.registry.KeybindRegistry;
import com.stalemated.lib.compat.yacl.builder.YaclScreenBuilder;
import com.stalemated.lib.config.ConfigManager;
//? if <1.21.2 {
import com.stalemated.customtooltips.gui.OptionExample;
import com.stalemated.lib.compat.yacl.builder.YaclGroupBuilder;
import dev.isxander.yacl3.api.OptionDescription;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
//?}
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class OptionsScreen {
    private static final String TRANSLATION_PREFIX = CustomTooltips.MOD_ID + ".options_screen";

    public static Screen create(Screen parent) {
        return builder(parent, CustomTooltipsConfigRegistry.CONFIG, KeybindRegistry.OPEN_CONFIG.isUnbound()).generateScreen();
    }

    static YaclScreenBuilder builder(Screen parent, ConfigManager<TooltipConfig> config, boolean suggestsKeybind) {
        Component title = Component.translatable(TRANSLATION_PREFIX + ".title");

        return YaclScreenBuilder.create(parent, title, TRANSLATION_PREFIX)
                .category(config, "options", cat -> {
                        cat.name(title)
                        //? if <1.21.2 {
                        .group("item_model", grp -> {
                                grp.include("item_model", "item_model_worn_armor", "item_model_rotation_speed");
                                showExamples(grp, "item_model", "item_model_worn_armor");
                        })
                        .listOption("item_model_targets")
                        //?}
                        .group("tooltip", grp -> {
                                //? if <1.21.2 {
                                grp.include("title_separator", "tooltip_shadow", "rarity_border");
                                showExamples(grp, "title_separator", "tooltip_shadow", "rarity_border");
                                //?}
                                grp.include("align_attribute_icons");
                        })
                        .group("text_boxes", grp -> grp.include("enable_double_click_selection"));

                        if (suggestsKeybind) cat.group("keybind", grp -> grp.label(keybindTip()));
                });
    }

    //? if <1.21.2 {
    private static void showExamples(YaclGroupBuilder<TooltipConfig> group, String... keys) {
        for (String key : keys) {
            group.configureOption(key, option -> option.description(OptionDescription.createBuilder()
                    .customImage(CompletableFuture.completedFuture(Optional.of(OptionExample.of(key))))
                    .text(Component.translatable(TRANSLATION_PREFIX + ".option." + key + ".desc"))
                    .build()));
        }
    }
    //?}

    private static Component keybindTip() {
        return Component.translatable(TRANSLATION_PREFIX + ".keybind_tip", Component.translatable("key.customtooltips.open_config"));
    }
}
