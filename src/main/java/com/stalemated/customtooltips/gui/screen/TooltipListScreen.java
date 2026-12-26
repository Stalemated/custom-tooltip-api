package com.stalemated.customtooltips.gui.screen;

import com.stalemated.customtooltips.config.CustomTooltipsConfigRegistry;
import com.stalemated.customtooltips.TooltipEntry;
import com.stalemated.customtooltips.core.EntryOrder;
import com.stalemated.customtooltips.gui.TooltipListChanges;
import com.stalemated.customtooltips.gui.TooltipListToasts;
import com.stalemated.customtooltips.gui.TooltipPreview;
import com.stalemated.customtooltips.gui.widget.TooltipListWidget;

import java.util.List;
import net.minecraft.ChatFormatting;
//? if >=26.1 {
/*import net.minecraft.client.gui.GuiGraphicsExtractor;
*///?} else {
import net.minecraft.client.gui.GuiGraphics;
//?}
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.MultiLineTextWidget;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
//? if >=1.21.9 {
/*import net.minecraft.client.input.MouseButtonEvent;
*///?}
import net.minecraft.network.chat.Component;

public class TooltipListScreen extends Screen {
    private static final int LIST_TOP = 55;
    private static final int FOOTER_HEIGHT = 32;
    private static final int MAX_MESSAGE_WIDTH = 340;
    private static final int NO_ENTRY_EXPECTED = -1;
    private static final int DROP_LINE_COLOR = 0xFF55FF55;

    private final Screen parent;
    private TooltipListWidget listWidget;
    private EditBox searchBox;
    private Button modEntriesButton;
    private MultiLineTextWidget emptyListMessage;
    private String searchText = "";
    private TooltipEntry activeTooltip = null;
    private List<Component> activeTooltipText = null;
    private boolean showsModEntries = false;
    private int entriesBeforeAdding = NO_ENTRY_EXPECTED;

    public TooltipListScreen(Screen parent) {
        super(Component.translatable("customtooltips.tooltip_list_screen.title"));
        this.parent = parent;
    }

    public boolean showsModEntries() {
        return this.showsModEntries;
    }

    void showModEntries(boolean showsModEntries) {
        this.showsModEntries = showsModEntries;
        TooltipListControls.labelModEntriesButton(this.modEntriesButton, showsModEntries);
        refreshList();
        this.listWidget.setScrollAmount(0);
    }

    @Override
    protected void init() {
        double scrollPosition = this.listWidget == null ? 0 : this.listWidget.scrollPosition();

        this.listWidget = new TooltipListWidget(this.minecraft, this.width, this.height, LIST_TOP, this.height - FOOTER_HEIGHT, this);
        this.addRenderableWidget(this.listWidget);

        this.emptyListMessage = new MultiLineTextWidget(Component.empty(), this.font)
                .setMaxWidth(Math.min(TooltipListWidget.rowWidth(this.width), MAX_MESSAGE_WIDTH))
                .setCentered(true);
        this.addRenderableWidget(this.emptyListMessage);

        this.searchBox = TooltipListControls.createSearchBox(this, this.font, this.searchText);
        this.addRenderableWidget(this.searchBox);
        this.setInitialFocus(this.searchBox);

        this.addRenderableWidget(TooltipListControls.createSortButton(this));
        this.modEntriesButton = this.addRenderableWidget(TooltipListControls.createModEntriesButton(this));
        TooltipListControls.createFooterButtons(this).forEach(this::addRenderableWidget);

        refreshList();
        this.listWidget.setScrollAmount(scrollPosition);
        showExpectedEntry();

        if (CustomTooltipsConfigRegistry.consumeLoadFailure()) TooltipListToasts.showBrokenConfigToast();
    }

    void search(String searchText) {
        this.searchText = searchText;
        refreshList();
        this.listWidget.setScrollAmount(0);
    }

    public void refreshList() {
        this.listWidget.updateEntries(this.searchText);
        updateEmptyListMessage();
    }

    private void updateEmptyListMessage() {
        this.emptyListMessage.visible = this.listWidget.children().isEmpty();
        this.emptyListMessage.setMessage(emptyListText());
        this.emptyListMessage.setX((this.width - this.emptyListMessage.getWidth()) / 2);
        this.emptyListMessage.setY((LIST_TOP + this.height - FOOTER_HEIGHT - this.emptyListMessage.getHeight()) / 2);
    }

    private Component emptyListText() {
        if (this.listWidget.search().isForItem()) {
            return withDescription("customtooltips.tooltip_list_screen.no_item_results", this.listWidget.search().item().getHoverName());
        }
        if (!this.searchText.isEmpty()) return Component.translatable("customtooltips.tooltip_list_screen.no_results", this.searchText);
        return withDescription("customtooltips.tooltip_list_screen.empty");
    }

    private static Component withDescription(String key, Object... args) {
        return Component.translatable(key, args)
                .append("\n\n")
                .append(Component.translatable(key + ".desc").withStyle(ChatFormatting.GRAY));
    }

    void expectNewEntry() {
        this.entriesBeforeAdding = CustomTooltipsConfigRegistry.CONFIG.get().entries.size();
    }

    private void showExpectedEntry() {
        if (this.entriesBeforeAdding == NO_ENTRY_EXPECTED) return;

        List<TooltipEntry> entries = CustomTooltipsConfigRegistry.CONFIG.get().entries;
        if (entries.size() > this.entriesBeforeAdding) showNewEntry(entries.get(entries.size() - 1));
        this.entriesBeforeAdding = NO_ENTRY_EXPECTED;
    }

    public void showNewEntry(TooltipEntry entry) {
        if (this.showsModEntries) showModEntries(false);
        else refreshList();

        if (this.listWidget.highlight(entry.getIdentifier())) return;
        this.searchBox.setValue("");
        this.listWidget.highlight(entry.getIdentifier());
    }

    public void moveEntry(TooltipEntry entry, int index) {
        int from = CustomTooltipsConfigRegistry.CONFIG.get().entries.indexOf(entry);
        if (from < 0 || from == index) return;
        if (!TooltipListChanges.save(config -> EntryOrder.move(config.entries, from, index))) return;

        refreshList();
        this.listWidget.highlight(entry.getIdentifier());
    }

    public void setHoveredTooltip(List<Component> tooltipText, TooltipEntry tooltip) {
        this.activeTooltip = tooltip;
        this.activeTooltipText = tooltipText;
    }

    private Component heading() {
        if (this.showsModEntries) return Component.translatable("customtooltips.tooltip_list_screen.mod_entries_title");
        if (!this.listWidget.search().isForItem()) return this.title;
        return Component.translatable("customtooltips.tooltip_list_screen.item_title", this.listWidget.search().item().getHoverName());
    }

    //? if >=26.1 {
    /*private void renderDropLine(GuiGraphicsExtractor context, int mouseY) {
    *///?} else {
    private void renderDropLine(GuiGraphics context, int mouseY) {
    //?}
        this.listWidget.followMouse(mouseY);
        if (!this.listWidget.isMoving()) return;

        int left = this.listWidget.getRowLeft() - 4;
        int y = this.listWidget.dropLineY();
        context.fill(left, y, left + this.listWidget.getRowWidth() + 4, y + 2, DROP_LINE_COLOR);
    }

    // Overrides

    //? if >=26.1 {
    /*@Override
    public void extractRenderState(GuiGraphicsExtractor context, int mouseX, int mouseY, float delta) {
        this.activeTooltipText = null;

        super.extractRenderState(context, mouseX, mouseY, delta);
        context.centeredText(this.font, heading(), this.width / 2, 8, 0xFFFFFFFF);

        renderDropLine(context, mouseY);

        if (this.activeTooltipText != null) {
            TooltipPreview.render(this.activeTooltip, this.activeTooltipText, context, mouseX, mouseY);
        }
    }
    *///?} else {
    @Override
    public void render(GuiGraphics context, int mouseX, int mouseY, float delta) {
        this.activeTooltipText = null;

        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredString(this.font, heading(), this.width / 2, 8, 0xFFFFFFFF);

        renderDropLine(context, mouseY);

        if (this.activeTooltipText != null) {
            TooltipPreview.render(this.activeTooltip, this.activeTooltipText, context, mouseX, mouseY);
        }
    }
    //?}

    @Override
    public void tick() {
        //? if <1.20.4 {
        this.searchBox.tick();
        //?}
        this.listWidget.scrollWhileMoving();
    }

    //? if >=1.21.9 {
    /*@Override
    public boolean mouseReleased(MouseButtonEvent event) {
        this.listWidget.drop();
        return super.mouseReleased(event);
    }
    *///?} else {
    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        this.listWidget.drop();
        return super.mouseReleased(mouseX, mouseY, button);
    }
    //?}

    @Override
    public void setFocused(GuiEventListener listener) {
        if (this.listWidget != null && listener != this.listWidget) this.listWidget.releaseFocus();
        super.setFocused(listener);
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return !this.listWidget.cancelMoving();
    }

    @Override
    public void onClose() {
        if (this.minecraft != null) {
            //? if >=26.2 {
            /*this.minecraft.gui.setScreen(this.parent);
            *///?} else {
            this.minecraft.setScreen(this.parent);
            //?}
        }
    }
}