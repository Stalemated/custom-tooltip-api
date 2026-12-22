package com.stalemated.customtooltips.core.builder;

import com.stalemated.customtooltips.TooltipEntry;
import com.stalemated.customtooltips.api.*;
import com.stalemated.customtooltips.api.enums.BackgroundType;
import com.stalemated.customtooltips.api.enums.ItemModelDisplay;
import com.stalemated.customtooltips.api.enums.TooltipPosition;
import com.stalemated.customtooltips.api.enums.TooltipStyle;
import com.stalemated.lib.util.ResourceIds;
import java.awt.Color;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public class TooltipEntryBuilderImpl implements TooltipBuilder {
    private final TooltipEntry entry;

    public TooltipEntryBuilderImpl(String target) {
        this.entry = new TooltipEntry();
        this.entry.target = target;
    }

    @Override
    public TooltipBuilder addLine(String line) {
        this.entry.text.add(line);
        return this;
    }

    @Override
    public TooltipBuilder text(List<String> lines) {
        this.entry.text.addAll(lines);
        return this;
    }

    @Override
    public TooltipBuilder dynamicText(Function<ItemStack, List<String>> provider) {
        this.entry.dynamicTextProvider = provider;
        return this;
    }

    @Override
    public TooltipBuilder style(TooltipStyle style) {
        this.entry.style = Objects.requireNonNull(style, "style cannot be null");
        return this;
    }

    @Override
    public TooltipBuilder colors(TextColor... colors) {
        this.entry.colors.addAll(List.of(colors));
        return this;
    }

    @Override
    public TooltipBuilder colorsList(List<TextColor> colors) {
        this.entry.colors.addAll(colors);
        return this;
    }

    @Override
    public TooltipBuilder borderColors(Color... colors) {
        this.entry.borderColors.addAll(List.of(colors));
        return this;
    }

    @Override
    public TooltipBuilder borderColorsList(List<Color> colors) {
        this.entry.borderColors.addAll(colors);
        return this;
    }

    @Override
    public TooltipBuilder backgroundColors(Color... colors) {
        this.entry.backgroundColors.addAll(List.of(colors));
        return this;
    }

    @Override
    public TooltipBuilder backgroundColorsList(List<Color> colors) {
        this.entry.backgroundColors.addAll(colors);
        return this;
    }

    @Override
    public TooltipBuilder backgroundType(BackgroundType backgroundType) {
        this.entry.backgroundType = Objects.requireNonNull(backgroundType, "background type cannot be null");
        return this;
    }

    @Override
    public TooltipBuilder backgroundTexture(String backgroundTexture) {
        this.entry.backgroundTexture = Objects.requireNonNull(backgroundTexture, "background texture cannot be null");
        return this;
    }

    @Override
    public TooltipBuilder backgroundOpacity(float backgroundOpacity) {
        this.entry.backgroundOpacity = requireOpacity("background opacity", backgroundOpacity);
        return this;
    }

    @Override
    public TooltipBuilder backgroundScale(int backgroundScale) {
        this.entry.backgroundScale = backgroundScale;
        return this;
    }

    @Override
    public TooltipBuilder frame(String frameId) {
        if (frameId == null || frameId.indexOf(':') < 1 || !ResourceIds.isValid(frameId)) throw new IllegalArgumentException("frame id must be namespace:path, got '" + frameId + "'");
        this.entry.frame = frameId;
        return this;
    }

    @Override
    public TooltipBuilder dynamicFrame(Function<ItemStack, ResourceLocation> provider) {
        this.entry.dynamicFrame = provider;
        return this;
    }

    @Override
    public TooltipBuilder dynamicBorderColors(Function<ItemStack, List<Color>> provider) {
        this.entry.dynamicBorderColors = provider;
        return this;
    }

    @Override
    public TooltipBuilder itemModel(boolean itemModel) {
        this.entry.itemModel = itemModel ? ItemModelDisplay.SHOW : ItemModelDisplay.HIDE;
        return this;
    }

    @Override
    public TooltipBuilder borderOpacity(float borderOpacity) {
        this.entry.borderOpacity = requireOpacity("border opacity", borderOpacity);
        return this;
    }

    @Override
    public TooltipBuilder position(TooltipPosition position) {
        this.entry.position = Objects.requireNonNull(position, "position cannot be null");
        return this;
    }

    @Override
    public TooltipBuilder lineOffset(int lineOffset) {
        this.entry.lineOffset = lineOffset;
        return this;
    }

    @Override
    public TooltipBuilder bold(boolean bold) {
        this.entry.bold = bold;
        return this;
    }

    @Override
    public TooltipBuilder italic(boolean italic) {
        this.entry.italic = italic;
        return this;
    }

    @Override
    public TooltipBuilder underlined(boolean underlined) {
        this.entry.underlined = underlined;
        return this;
    }

    @Override
    public TooltipBuilder strikethrough(boolean strikethrough) {
        this.entry.strikethrough = strikethrough;
        return this;
    }

    @Override
    public TooltipBuilder obfuscated(boolean obfuscated) {
        this.entry.obfuscated = obfuscated;
        return this;
    }

    @Override
    public TooltipBuilder requireKeybind(boolean requireKeybind) {
        this.entry.requireKeybind = requireKeybind;
        return this;
    }

    @Override
    public TooltipBuilder emptyLineBefore(boolean emptyLineBefore) {
        this.entry.emptyLineBefore = emptyLineBefore;
        return this;
    }

    @Override
    public TooltipBuilder hideVanillaLines(boolean hideVanillaLines) {
        this.entry.hideVanillaLines = hideVanillaLines;
        return this;
    }

    @Override
    public TooltipBuilder showOnlyIfDamaged(boolean showOnlyIfDamaged) {
        this.entry.showOnlyIfDamaged = showOnlyIfDamaged;
        return this;
    }

    @Override
    public TooltipBuilder showOnlyIfEnchanted(boolean showOnlyIfEnchanted) {
        this.entry.showOnlyIfEnchanted = showOnlyIfEnchanted;
        return this;
    }

    @Override
    public TooltipBuilder showOnlyIfUnbreakable(boolean showOnlyIfUnbreakable) {
        this.entry.showOnlyIfUnbreakable = showOnlyIfUnbreakable;
        return this;
    }

    @Override
    public TooltipBuilder font(ResourceLocation fontIdentifier) {
        this.entry.font = Objects.requireNonNull(fontIdentifier, "font cannot be null");
        return this;
    }

    @Override
    public TooltipBuilder animationOffset(int offset) {
        this.entry.animationOffset = offset;
        return this;
    }

    @Override
    public TooltipBuilder tickrate(int tickrate) {
        this.entry.tickrate = tickrate;
        return this;
    }

    @Override
    public TooltipBuilder reverseAnimation(boolean reverse) {
        this.entry.reverseAnimation = reverse;
        return this;
    }

    @Override
    public TooltipBuilder displayCondition(Predicate<ItemStack> condition) {
        this.entry.displayCondition = condition;
        return this;
    }

    @Override
    public TooltipBuilder id(String id) {
        if (id == null || id.indexOf(':') < 1 || !ResourceIds.isValid(id)) throw new IllegalArgumentException("tooltip id must be namespace:path, got '" + id + "'");
        this.entry.apiId = id;
        return this;
    }

    @Override
    public TooltipEntry build() {
        return this.entry;
    }

    @Override
    public TooltipEntry register() {
        CustomTooltipApi.registerTooltip(this.entry);
        return this.entry;
    }

    private static float requireOpacity(String option, float opacity) {
        if (!(opacity >= 0 && opacity <= 1)) throw new IllegalArgumentException(option + " must be 0-1, got " + opacity);
        return opacity;
    }
}
