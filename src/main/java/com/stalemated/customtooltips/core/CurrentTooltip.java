package com.stalemated.customtooltips.core;

import com.stalemated.customtooltips.core.header.TitleSeparator;
import com.stalemated.lib.util.state.SharedTooltipState;
//? if <1.21.2 {
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.network.chat.Component;
//?}
import net.minecraft.network.chat.FormattedText;
import net.minecraft.world.item.ItemStack;

public final class CurrentTooltip {
    private static final ThreadLocal<FormattedText> LAST_NAME = ThreadLocal.withInitial(() -> FormattedText.EMPTY);
    private static TooltipLook itemLook;
    private static ItemStack itemStack;
    private static TitleSeparator separator;

    private CurrentTooltip() {
    }

    public static TooltipLook look() {
        return isStyled() ? itemLook : TooltipLook.VANILLA;
    }

    public static boolean isStyled() {
        return itemLook != null;
    }

    public static ItemStack stack() {
        return itemStack;
    }

    public static TitleSeparator separator() {
        return separator;
    }

    public static FormattedText lastName() {
        return LAST_NAME.get();
    }

    public static void recordName(FormattedText name) {
        LAST_NAME.set(name);
    }

    public static void recordBackground(int x, int width, TooltipPalette palette) {
        separator = TitleSeparator.across(x, width, palette);
    }

    public static void renderItem(ItemStack stack, Runnable render) {
        if (stack.isEmpty()) {
            render.run();
            return;
        }
        renderWithEntries(stack, render);
    }

    //? if <1.21.2 {
    public static void renderLines(List<Component> lines, Consumer<List<Component>> render) {
        if (isStyled() || lines.isEmpty()) {
            render.accept(lines);
            return;
        }

        ItemStack stack = ItemLines.stackOf(lines);
        if (stack.isEmpty()) renderName(lines.get(0), name -> render.accept(withName(lines, name)));
        else renderWithEntries(stack, () -> render.accept(lines));
    }

    public static void renderName(Component name, Consumer<Component> render) {
        ItemStack stack = isStyled() ? ItemStack.EMPTY : ItemLines.stackNamed(name);
        if (stack.isEmpty()) {
            render.accept(name);
            return;
        }

        Component shownName = ItemName.inTooltip(stack, name);
        recordName(shownName);
        renderWithEntries(stack, () -> render.accept(shownName));
    }

    private static List<Component> withName(List<Component> lines, Component name) {
        if (name == lines.get(0)) return lines;

        List<Component> named = new ArrayList<>(lines);
        named.set(0, name);
        return named;
    }
    //?}

    public static void renderWithoutItem(Runnable render) {
        renderWithEntries(ItemStack.EMPTY, render);
    }

    private static void renderWithEntries(ItemStack stack, Runnable render) {
        render(TooltipLook.of(TooltipRegistry.activeEntries().match(stack, HoldKey.isDown()).shown(), stack), stack, render);
    }

    public static void render(TooltipLook shownLook, ItemStack shownStack, Runnable render) {
        TooltipLook previousLook = itemLook;
        ItemStack previousStack = itemStack;
        itemLook = shownLook;
        itemStack = shownStack;
        separator = null;
        try {
            render.run();
        } finally {
            itemLook = previousLook;
            itemStack = previousStack;
            separator = null;
        }
    }

    public static Runnable drawLater(Runnable render) {
        TooltipLook shownLook = itemLook;
        ItemStack shownStack = itemStack;
        boolean customDimensions = SharedTooltipState.isCustomDimensionsRequested();
        return () -> render(shownLook, shownStack, customDimensions ? () -> SharedTooltipState.withCustomDimensions(render) : render);
    }
}
