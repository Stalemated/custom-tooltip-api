package com.stalemated.customtooltips.core;

import com.stalemated.customtooltips.TooltipEntry;
import com.stalemated.customtooltips.api.enums.BackgroundType;
import com.stalemated.customtooltips.api.enums.ItemModelDisplay;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

import static com.stalemated.customtooltips.core.TooltipColors.UNCHANGED_OPACITY;
import static com.stalemated.lib.util.color.VanillaTooltipColors.BACKGROUND_GRADIENT;
import static com.stalemated.lib.util.color.VanillaTooltipColors.BORDER;

public record TooltipLook(TooltipEntry background, float backgroundOpacity, BorderColors border, float borderOpacity, ResourceLocation frame, ItemModelDisplay itemModel) {
    public static final TooltipLook VANILLA = new TooltipLook(null, UNCHANGED_OPACITY, null, UNCHANGED_OPACITY, null, ItemModelDisplay.DEFAULT);

    private static final Set<BackgroundType> TEXTURED = EnumSet.of(BackgroundType.TEXTURE, BackgroundType.SIMPLE_TEXTURE, BackgroundType.REPEATING_TEXTURE);

    public static TooltipLook of(List<TooltipEntry> shown, ItemStack stack) {
        TooltipEntry background = null;
        float backgroundOpacity = UNCHANGED_OPACITY;
        BorderColors border = null;
        float borderOpacity = UNCHANGED_OPACITY;
        ResourceLocation frame = null;
        ItemModelDisplay itemModel = ItemModelDisplay.DEFAULT;

        for (TooltipEntry entry : shown) {
            if (setsBackground(entry)) background = entry;
            if (entry.backgroundOpacity != UNCHANGED_OPACITY) backgroundOpacity = entry.backgroundOpacity;
            BorderColors entryBorder = borderOf(entry, stack);
            if (entryBorder != null) border = entryBorder;
            if (entry.borderOpacity != UNCHANGED_OPACITY) borderOpacity = entry.borderOpacity;
            ResourceLocation entryFrame = frameOf(entry, stack);
            if (entryFrame != null) frame = entryFrame;
            if (entry.itemModel != null && entry.itemModel != ItemModelDisplay.DEFAULT) itemModel = entry.itemModel;
        }
        return new TooltipLook(background, backgroundOpacity, border, borderOpacity, frame, itemModel);
    }

    private static BorderColors borderOf(TooltipEntry entry, ItemStack stack) {
        if (entry.dynamicBorderColors != null) return BorderColors.of(entry.dynamicBorderColors.apply(stack));
        if (!setsBorderColors(entry)) return null;
        return new BorderColors(entry.runtimeCache().borderColorStart(), entry.runtimeCache().borderColorEnd());
    }

    private static ResourceLocation frameOf(TooltipEntry entry, ItemStack stack) {
        return entry.dynamicFrame != null ? entry.dynamicFrame.apply(stack) : entry.runtimeCache().frame();
    }

    public static boolean setsBackground(TooltipEntry entry) {
        BackgroundType type = entry.backgroundType;
        if (type == null) return false;
        if (TEXTURED.contains(type)) return !entry.backgroundTexture.isEmpty();
        if (entry.backgroundColors.isEmpty()) return false;

        TooltipRuntimeCache cache = entry.runtimeCache();
        if (type == BackgroundType.SOLID) return cache.backgroundColorStart() != BACKGROUND_GRADIENT.get(0);
        return !List.of(cache.backgroundColorStart(), cache.backgroundColorEnd()).equals(BACKGROUND_GRADIENT);
    }

    public static boolean setsBorderColors(TooltipEntry entry) {
        if (entry.borderColors.isEmpty()) return false;

        TooltipRuntimeCache cache = entry.runtimeCache();
        return !List.of(cache.borderColorStart(), cache.borderColorEnd()).equals(BORDER);
    }

    public TooltipLook withDefaultBorder(BorderColors defaultBorder) {
        if (this.border != null || defaultBorder == null) return this;
        return new TooltipLook(this.background, this.backgroundOpacity, defaultBorder, this.borderOpacity, this.frame, this.itemModel);
    }

    public boolean keepsVanillaBackground() {
        return this.background == null && this.backgroundOpacity == UNCHANGED_OPACITY
                && this.border == null && this.borderOpacity == UNCHANGED_OPACITY;
    }
}
