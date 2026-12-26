package com.stalemated.customtooltips.gui.widget;

import com.mojang.blaze3d.platform.InputConstants;
import com.stalemated.customtooltips.TooltipEntry;
import com.stalemated.customtooltips.core.TooltipRegistry;
import com.stalemated.customtooltips.gui.EntrySummary;
import com.stalemated.customtooltips.gui.TargetName;
import com.stalemated.lib.helper.text.ScrollingTextRenderer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
//? if >=26.1 {
/*import net.minecraft.client.gui.GuiGraphicsExtractor;
*///?} else {
import net.minecraft.client.gui.GuiGraphics;
//?}
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.ContainerObjectSelectionList;
//? if <1.21.9 {
import net.minecraft.client.gui.screens.Screen;
//?}
//? if >=1.21.9 {
/*import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
*///?}
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public final class TooltipRow extends ContainerObjectSelectionList.Entry<TooltipRow> {
    private static final int GRIP_WIDTH = 10;
    private static final int GRIP_COLOR = 0xFF6E6E6E;
    private static final int ACTIVE_GRIP_COLOR = 0xFFFFFFFF;
    private static final int POSITION_X = 12;
    private static final int TEXT_X = 44;
    private static final int ACTIVE_ROW_COLOR = 0x28FFFFFF;
    private static final int NO_SCROLLING = Integer.MAX_VALUE;
    private static final int NOWHERE = -1;

    private final TooltipListWidget owner;
    private final TooltipEntry entry;
    private final boolean isDisabled;
    private final String target;
    private final String summary;
    private final PositionBox positionBox;
    private final RowActionsWidget actions;
    private final List<AbstractWidget> widgets = new ArrayList<>();
    private final ScrollingTextRenderer targetText = new ScrollingTextRenderer();
    private final ScrollingTextRenderer summaryText = new ScrollingTextRenderer();

    TooltipRow(TooltipListWidget owner, TooltipEntry entry, int index) {
        this.owner = owner;
        this.entry = entry;
        this.isDisabled = TooltipRegistry.isDisabled(entry);
        this.target = ChatFormatting.BOLD + TargetName.of(entry).getString() + (entry.apiEntry ? ChatFormatting.RESET + "  (" + entry.getIdentifier() + ")" : "");
        this.summary = EntrySummary.of(entry);
        this.positionBox = new PositionBox(entry, index, owner.canMoveEntries());
        this.actions = new RowActionsWidget(owner.screen(), entry);

        if (!entry.apiEntry) this.widgets.add(this.positionBox);
        this.widgets.addAll(this.actions.buttons());
    }

    TooltipEntry entry() {
        return this.entry;
    }

    //? if >=26.1 {
    /*@Override
    public void extractContent(GuiGraphicsExtractor context, int mouseX, int mouseY, boolean hovered, float tickDelta) {
        renderRow(context, getContentX(), getContentY(), getContentWidth(), getContentHeight(), mouseX, mouseY, hovered, tickDelta);
    }
    *///?} elif >=1.21.9 {
    /*@Override
    public void renderContent(GuiGraphics context, int mouseX, int mouseY, boolean hovered, float tickDelta) {
        renderRow(context, getContentX(), getContentY(), getContentWidth(), getContentHeight(), mouseX, mouseY, hovered, tickDelta);
    }
    *///?} else {
    @Override
    public void render(GuiGraphics context, int index, int y, int x, int entryWidth, int entryHeight, int mouseX, int mouseY, boolean hovered, float tickDelta) {
        renderRow(context, x, y, entryWidth, entryHeight, mouseX, mouseY, hovered, tickDelta);
    }
    //?}

    //? if >=26.1 {
    /*private void renderRow(GuiGraphicsExtractor context, int x, int y, int width, int height, int mouseX, int mouseY, boolean hovered, float tickDelta) {
    *///?} else {
    private void renderRow(GuiGraphics context, int x, int y, int width, int height, int mouseX, int mouseY, boolean hovered, float tickDelta) {
    //?}
        boolean isActive = this.owner.isMoving() ? this.owner.isMoving(this) : hovered || isReachedWithKeyboard();
        int widgetMouseX = this.owner.isMoving() ? NOWHERE : mouseX;
        if (isActive || this.owner.isHighlighted(this.entry)) context.fill(x - 4, y - 2, x + width, y + height + 2, ACTIVE_ROW_COLOR);

        int textX = x + 4;
        if (!this.entry.apiEntry) {
            renderGrip(context, x, y + 3, isActive && this.owner.canMoveEntries());
            this.positionBox.placeAt(x + POSITION_X, y + 1, this.owner.canMoveEntries() && (isActive || this.positionBox.isFocused()), isReachedWithKeyboard());
            //? if >=26.1 {
            /*this.positionBox.extractRenderState(context, widgetMouseX, mouseY, tickDelta);
            *///?} else {
            this.positionBox.render(context, widgetMouseX, mouseY, tickDelta);
            //?}
            textX = x + TEXT_X;
        }

        boolean showsAllActions = isActive && !this.owner.isMoving();
        this.actions.render(context, x + width - 4, y, showsAllActions, widgetMouseX, mouseY, tickDelta);
        int textRight = x + width - 8 - this.actions.width(showsAllActions);
        int scrollWidth = isActive ? textRight - textX : NO_SCROLLING;

        context.enableScissor(textX, y, textRight, y + height);
        //? if >=26.1 {
        /*this.targetText.extract(context, this.target, textX, y + 1, scrollWidth, this.isDisabled);
        this.summaryText.extract(context, this.summary, textX, y + 11, scrollWidth, true);
        *///?} else {
        this.targetText.render(context, this.target, textX, y + 1, scrollWidth, this.isDisabled);
        this.summaryText.render(context, this.summary, textX, y + 11, scrollWidth, true);
        //?}
        context.disableScissor();

        boolean isMouseOverText = hovered && mouseX >= textX && mouseX < textRight;
        if (isMouseOverText && !this.owner.isMoving()) this.owner.screen().setHoveredTooltip(new ArrayList<>(this.entry.getTextComponents(ItemStack.EMPTY)), this.entry);
    }

    //? if >=26.1 {
    /*private static void renderGrip(GuiGraphicsExtractor context, int x, int y, boolean isActive) {
    *///?} else {
    private static void renderGrip(GuiGraphics context, int x, int y, boolean isActive) {
    //?}
        int color = isActive ? ACTIVE_GRIP_COLOR : GRIP_COLOR;
        for (int dot = 0; dot < 8; dot++) {
            int dotX = x + dot % 2 * 4;
            int dotY = y + dot / 2 * 4;
            context.fill(dotX, dotY, dotX + 2, dotY + 2, color);
        }
    }

    int focusedWidgetIndex() {
        return this.getFocused() instanceof AbstractWidget widget ? this.widgets.indexOf(widget) : -1;
    }

    private boolean isReachedWithKeyboard() {
        return this.isFocused() && Minecraft.getInstance().getLastInputType().isKeyboard();
    }

    @Override
    public @NotNull List<AbstractWidget> children() {
        return this.widgets;
    }

    @Override
    public @NotNull List<AbstractWidget> narratables() {
        return this.widgets;
    }

    private boolean isOnGrip(double mouseX, int mouseButton) {
        return mouseButton == InputConstants.MOUSE_BUTTON_LEFT && !this.entry.apiEntry && mouseX < this.owner.getRowLeft() + GRIP_WIDTH;
    }

    private boolean moveWithKey(int key, boolean isShiftDown) {
        if (this.entry.apiEntry) return false;
        if (isShiftDown && key == InputConstants.KEY_UP) return this.owner.moveToNeighbour(this, -1);
        if (isShiftDown && key == InputConstants.KEY_DOWN) return this.owner.moveToNeighbour(this, 1);

        boolean isEnter = key == InputConstants.KEY_RETURN || key == InputConstants.KEY_NUMPADENTER;
        return isEnter && this.positionBox.isFocused() && this.owner.moveToTypedPosition(this.entry, this.positionBox.takeTypedPosition());
    }

    //? if >=1.21.9 {
    /*@Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (isOnGrip(event.x(), event.button()) && this.owner.startMoving(this)) return true;
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        return moveWithKey(event.key(), event.hasShiftDown()) || super.keyPressed(event);
    }
    *///?} else {
    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (isOnGrip(mouseX, button) && this.owner.startMoving(this)) return true;
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean keyPressed(int key, int scanCode, int modifiers) {
        return moveWithKey(key, Screen.hasShiftDown()) || super.keyPressed(key, scanCode, modifiers);
    }
    //?}
}
