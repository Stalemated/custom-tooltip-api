package com.stalemated.customtooltips.gui.screen;

import com.stalemated.customtooltips.config.CustomTooltipsConfigRegistry;
import com.stalemated.customtooltips.TooltipEntry;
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
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class TooltipListScreen extends Screen {
    private static final int LIST_TOP = 55;
    private static final int FOOTER_HEIGHT = 32;
    private static final int MAX_MESSAGE_WIDTH = 340;
    private static final int NO_ENTRY_EXPECTED = -1;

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

        this.listWidget = new TooltipListWidget(this.minecraft, this.width, this.height, LIST_TOP, this.height - FOOTER_HEIGHT, 25, this);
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
        if (!this.searchText.isEmpty()) return Component.translatable("customtooltips.tooltip_list_screen.no_results", this.searchText);
        return Component.translatable("customtooltips.tooltip_list_screen.empty")
                .append("\n\n")
                .append(Component.translatable("customtooltips.tooltip_list_screen.empty.desc").withStyle(ChatFormatting.GRAY));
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

        if (this.listWidget.select(entry.getIdentifier())) return;
        this.searchBox.setValue("");
        this.listWidget.select(entry.getIdentifier());
    }

    public void setHoveredTooltip(List<Component> tooltipText, TooltipEntry tooltip) {
        this.activeTooltip = tooltip;
        this.activeTooltipText = tooltipText;
    }

    private Component heading() {
        return this.showsModEntries ? Component.translatable("customtooltips.tooltip_list_screen.mod_entries_title") : this.title;
    }

    // Overrides

    //? if >=26.1 {
    /*@Override
    public void extractRenderState(GuiGraphicsExtractor context, int mouseX, int mouseY, float delta) {
        this.activeTooltipText = null;

        super.extractRenderState(context, mouseX, mouseY, delta);
        context.centeredText(this.font, heading(), this.width / 2, 8, 0xFFFFFFFF);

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
        
        if (this.activeTooltipText != null) {
            TooltipPreview.render(this.activeTooltip, this.activeTooltipText, context, mouseX, mouseY);
        }
    }
    //?}

    //? if <1.20.4 {
    @Override
    public void tick() {
        if (this.searchBox != null) {
            this.searchBox.tick();
        }
    }
    //?}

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