package com.stalemated.customtooltips.gui.widget;

import com.stalemated.customtooltips.TooltipEntry;
import com.stalemated.customtooltips.gui.TargetName;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.Component;

final class PositionBox extends EditBox {
    private static final int WIDTH = 26;
    private static final int HEIGHT = 18;
    private static final int TEXT_X = 4;
    private static final int TEXT_Y = 5;

    private final String position;
    private final Tooltip mouseHint;
    private final Tooltip keyboardHint;

    PositionBox(TooltipEntry entry, int index, boolean canMove) {
        super(Minecraft.getInstance().font, 0, 0, WIDTH, HEIGHT, Component.translatable("customtooltips.tooltip_list_widget.entry.narration", TargetName.of(entry)));
        this.position = String.valueOf(index + 1);

        this.active = canMove;
        this.setEditable(canMove);
        this.setMaxLength(4);
        this.setValue(this.position);
        this.mouseHint = hint(canMove ? "position" : "position_locked");
        this.keyboardHint = hint("position_keyboard");
    }

    private static Tooltip hint(String key) {
        return Tooltip.create(Component.translatable("customtooltips.tooltip_list_widget." + key));
    }

    void placeAt(int x, int y, boolean showBox, boolean isReachedWithKeyboard) {
        this.setTooltip(isReachedWithKeyboard ? this.keyboardHint : this.mouseHint);
        this.setBordered(showBox);
        this.setX(showBox ? x : x + TEXT_X);
        this.setY(showBox ? y : y + TEXT_Y);
    }

    @Override
    public void insertText(String text) {
        String digits = text.replaceAll("\\D", "");
        if (text.isEmpty() || !digits.isEmpty()) super.insertText(digits);
    }

    String takeTypedPosition() {
        String typed = this.getValue();
        this.setValue(this.position);
        selectAll();
        return typed;
    }

    private void selectAll() {
        this.setCursorPosition(this.getValue().length());
        this.setHighlightPos(0);
    }

    @Override
    public void setFocused(boolean focused) {
        super.setFocused(focused);
        if (focused) selectAll();
        else this.setValue(this.position);
    }
}
