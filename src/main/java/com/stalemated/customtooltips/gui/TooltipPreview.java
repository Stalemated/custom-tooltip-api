package com.stalemated.customtooltips.gui;

import com.stalemated.customtooltips.TooltipEntry;
import com.stalemated.customtooltips.api.enums.TooltipPosition;
import com.stalemated.customtooltips.core.CurrentTooltip;
import com.stalemated.customtooltips.core.TooltipLook;
import com.stalemated.lib.util.state.SharedTooltipState;
import java.util.List;
import net.minecraft.client.Minecraft;
//? if >=26.1 {
/*import net.minecraft.client.gui.GuiGraphicsExtractor;
*///?} else {
import net.minecraft.client.gui.GuiGraphics;
//?}
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public final class TooltipPreview {

    private TooltipPreview() {
    }

    //? if >=26.1 {
    /*public static void render(TooltipEntry entry, List<Component> lines, GuiGraphicsExtractor context, int mouseX, int mouseY) {
    *///?} else {
    public static void render(TooltipEntry entry, List<Component> lines, GuiGraphics context, int mouseX, int mouseY) {
    //?}
        if (entry.position != TooltipPosition.REPLACE_NAME) {
            lines.add(0, Component.nullToEmpty(entry.target));
        }
        if (!lines.isEmpty()) CurrentTooltip.recordName(lines.get(0));

        //? if <1.21.2 {
        ItemStack stack = PreviewItem.of(entry);
        //?} else {
        /*ItemStack stack = ItemStack.EMPTY;
        *///?}
        //? if >=1.21.6 {
        /*CurrentTooltip.render(TooltipLook.of(List.of(entry), stack), stack, () -> SharedTooltipState.withCustomDimensions(() -> context.setComponentTooltipForNextFrame(Minecraft.getInstance().font, lines, mouseX, mouseY)));
        *///?} else {
        CurrentTooltip.render(TooltipLook.of(List.of(entry), stack), stack, () -> SharedTooltipState.withCustomDimensions(() -> context.renderComponentTooltip(Minecraft.getInstance().font, lines, mouseX, mouseY)));
        //?}
    }
}
