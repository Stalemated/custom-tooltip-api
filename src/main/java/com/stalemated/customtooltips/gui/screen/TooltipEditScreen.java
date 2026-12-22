package com.stalemated.customtooltips.gui.screen;

import com.stalemated.customtooltips.CustomTooltips;
import com.stalemated.customtooltips.TooltipEntry;
import com.stalemated.customtooltips.config.CustomTooltipsConfigRegistry;
import com.stalemated.customtooltips.gui.TooltipPreview;
import com.stalemated.customtooltips.resource.AssetChoices;
import com.stalemated.lib.compat.yacl.builder.YaclScreenBuilder;
import com.stalemated.lib.config.ConfigManager;
import com.stalemated.lib.util.color.VanillaTooltipColors;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.ChatFormatting;
//? if >=26.1 {
/*import net.minecraft.client.gui.GuiGraphicsExtractor;
*///?} else {
import net.minecraft.client.gui.GuiGraphics;
//?}
//? if >=1.21.9 {
/*import net.minecraft.client.Minecraft;
*///?}
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.minecraft.world.item.ItemStack;

public class TooltipEditScreen {

    public static Screen edit(Screen parent, TooltipEntry entry) {
        return create(parent, CustomTooltipsConfigRegistry.CONFIG.editListElement(config -> config.entries, entry, TooltipEditScreen::defaultEntry));
    }

    public static Screen add(Screen parent) {
        return create(parent, CustomTooltipsConfigRegistry.CONFIG.addListElement(config -> config.entries, TooltipEditScreen::defaultEntry));
    }

    private static TooltipEntry defaultEntry() {
        TooltipEntry entry = new TooltipEntry();
        entry.text = new ArrayList<>(List.of("Default Text"));
        return entry;
    }

    private static Screen create(Screen parent, ConfigManager<TooltipEntry> entryManager) {
        return builder(parent, entryManager, AssetChoices.fonts(), AssetChoices.backgrounds(), AssetChoices.frames()).generateScreen();
    }

    //? if >=26.1 {
    /*private static void renderPreview(TooltipEntry preview, GuiGraphicsExtractor context, int mouseX, int mouseY) {
    *///?} else {
    private static void renderPreview(TooltipEntry preview, GuiGraphics context, int mouseX, int mouseY) {
    //?}
        //? if >=1.21.9 {
        /*if (!Minecraft.getInstance().hasControlDown()) return;
        *///?} else {
        if (!Screen.hasControlDown()) return;
        //?}
        TooltipPreview.render(preview, new ArrayList<>(preview.getTextComponents(ItemStack.EMPTY)), context, mouseX, mouseY);
    }

    static YaclScreenBuilder builder(Screen parent, ConfigManager<TooltipEntry> entryManager, List<String> fonts, List<String> backgrounds, List<String> frames) {
        TooltipEntry preview = entryManager.cloneConfig(entryManager.get());
        TextColor white = TextColor.fromLegacyFormat(ChatFormatting.WHITE);
        Color vanillaBackground = new Color(VanillaTooltipColors.BACKGROUND, true);

        return YaclScreenBuilder.create(parent, Component.translatable("customtooltips.tooltip_edit_screen.title"), CustomTooltips.MOD_ID)
                .livePreview(entryManager, preview, TooltipEntry::invalidateCaches)
                .onRender((context, mouseX, mouseY, partialTick) -> renderPreview(preview, context, mouseX, mouseY))
                .category(entryManager, "tooltip", cat ->
                        cat.name(Component.translatable("customtooltips.tooltip_edit_screen.title"))
                        .group("target", grp -> grp.include("target"))
                        .listOption("text")
                        .group("style_colors", grp ->
                                grp.include("style")
                                .listElement("colors", 0, "primaryColor", white,
                                        "style", "SOLID", "STATIC_GRADIENT", "SLIDE_GRADIENT", "BREATHING_GRADIENT")
                                .listElement("colors", 1, "secondaryColor", white,
                                        "style", "STATIC_GRADIENT", "SLIDE_GRADIENT", "BREATHING_GRADIENT")
                        )
                        .group("position_animation", grp ->
                                grp.include("position", "lineOffset", "tickrate", "animationOffset", "reverseAnimation")
                        )
                        .group("formatting", grp ->
                                grp.collapsed(true)
                                .dropdown("font", fonts)
                                .include("bold", "italic", "underlined", "strikethrough", "obfuscated")
                        )
                        .group("conditions", grp ->
                                grp.include("requireKeybind", "emptyLineBefore", "hideVanillaLines",
                                            "showOnlyIfDamaged", "showOnlyIfEnchanted", "showOnlyIfUnbreakable")
                        )
                )
                .category(entryManager, "background", cat ->
                        cat.name(Component.translatable("customtooltips.tooltip_edit_screen.title_background"))
                        .group("background", grp ->
                                grp.include("backgroundType", "backgroundOpacity")
                                .listElement("backgroundColors", 0, "backgroundTopColor", vanillaBackground)
                                .listElement("backgroundColors", 1, "backgroundBottomColor", vanillaBackground,
                                        "backgroundType", "GRADIENT", "SIMPLE_TEXTURE", "TEXTURE", "REPEATING_TEXTURE")
                                .dropdown("backgroundTexture", backgrounds,
                                        s -> Component.literal(s.replace(AssetChoices.BACKGROUND_PREFIX, ""))
                                )
                                .include("backgroundScale")
                        )
                        .group("border", grp ->
                                grp.include("borderOpacity")
                                .listElement("borderColors", 0, "borderTopColor", new Color(VanillaTooltipColors.BORDER_TOP, true))
                                .listElement("borderColors", 1, "borderBottomColor", new Color(VanillaTooltipColors.BORDER_BOTTOM, true))
                        )
                        .group("frame", grp -> grp.dropdown("frame", frames, TooltipEditScreen::frameName))
                        //? if <1.21.2 {
                        .group("item_model", grp -> grp.include("itemModel"))
                        //?}
                );
    }

    private static Component frameName(String frameId) {
        if (frameId.equals(AssetChoices.NO_FRAME)) return Component.translatable("customtooltips.option.frame.value.none");
        if (frameId.startsWith(AssetChoices.CONFIG_FRAME_PREFIX)) return Component.literal(frameId.substring(AssetChoices.CONFIG_FRAME_PREFIX.length()));
        return Component.literal(frameId);
    }
}
