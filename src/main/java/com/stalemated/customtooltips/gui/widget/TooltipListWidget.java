package com.stalemated.customtooltips.gui.widget;

import com.stalemated.customtooltips.TooltipEntry;
import com.stalemated.customtooltips.config.TooltipConfig;
import com.stalemated.customtooltips.core.TooltipRegistry;
import com.stalemated.customtooltips.core.sorting.SortMode;
import com.stalemated.customtooltips.core.sorting.TooltipSorter;
import com.stalemated.customtooltips.config.CustomTooltipsConfigRegistry;
import com.stalemated.customtooltips.gui.TargetName;
import com.stalemated.customtooltips.gui.screen.TooltipListScreen;
import com.stalemated.lib.helper.text.ScrollingTextRenderer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
//? if >=26.1 {
/*import net.minecraft.client.gui.GuiGraphicsExtractor;
*///?} else {
import net.minecraft.client.gui.GuiGraphics;
//?}
import net.minecraft.client.gui.components.ObjectSelectionList;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
//? if >=1.21.9 {
/*import net.minecraft.client.input.MouseButtonEvent;
*///?}

public class TooltipListWidget extends ObjectSelectionList<TooltipListWidget.Entry> {

    private static final int MAX_ROW_WIDTH = 500;

    private final TooltipListScreen screen;
    private final int top;
    private final int bottom;

    public TooltipListWidget(Minecraft client, int width, int height, int top, int bottom, int itemHeight, TooltipListScreen screen) {
        //? if >=1.20.4 {
        /*super(client, width, bottom - top, top, itemHeight);
        *///?} else {
        super(client, width, height, top, bottom, itemHeight);
        //?}
        this.screen = screen;
        this.top = top;
        this.bottom = bottom;
    }

    public void updateEntries(String searchText) {
        this.clearEntries();
        TooltipConfig config = CustomTooltipsConfigRegistry.CONFIG.get();
        String lowerSearch = searchText != null ? searchText.toLowerCase() : "";

        List<TooltipEntry> sortedEntries = new ArrayList<>();

        if (this.screen.showsModEntries()) {
            sortedEntries.addAll(TooltipRegistry.apiEntries());

        } else {
            if (config.entries != null) sortedEntries.addAll(config.entries);
        }

        TooltipSorter.sort(sortedEntries, config);

        for (TooltipEntry entry : sortedEntries) {
            if (lowerSearch.isEmpty() || entryMatchesSearch(entry, lowerSearch)) {
                this.addEntry(new TooltipListWidget.Entry(entry));
            }
        }
        this.setScrollAmount(scrollPosition());
    }

    public double scrollPosition() {
        //? if >=1.21.4 {
        /*return this.scrollAmount();
        *///?} else {
        return this.getScrollAmount();
        //?}
    }

    public boolean select(String entryId) {
        for (int row = 0; row < this.children().size(); row++) {
            Entry entry = this.children().get(row);
            if (!entry.tooltipEntry.getIdentifier().equals(entryId)) continue;

            this.setSelected(entry);
            if (this.getRowTop(row) < this.top || this.getRowBottom(row) > this.bottom) this.centerScrollOn(entry);
            return true;
        }
        return false;
    }

    private boolean entryMatchesSearch(TooltipEntry entry, String lowerSearch) {
        if (entry.target != null && entry.target.toLowerCase().contains(lowerSearch)) return true;
        if (entry.apiEntry && entry.getIdentifier().toLowerCase().contains(lowerSearch)) return true;

        if (entry.text != null) {
            for (String line : entry.text) {
                if (line.toLowerCase().contains(lowerSearch)) return true;
            }
        }
        return false;
    }

    @Override
    public int getRowWidth() {
        return rowWidth(this.width);
    }

    public static int rowWidth(int screenWidth) {
        return Math.min(Math.toIntExact(Math.round(screenWidth * 0.9)), MAX_ROW_WIDTH);
    }

    //? if >=1.21.4 {
    /*@Override
    protected int scrollBarX() { return this.width - 5; }
    *///?} else {
    @Override
    protected int getScrollbarPosition() { return this.width - 5; }
    //?}

    public class Entry extends ObjectSelectionList.Entry<TooltipListWidget.Entry> {
        private final TooltipEntry tooltipEntry;
        private final RowActionsWidget rowActions;
        private final ReorderActionsWidget reorderActions;
        private final ScrollingTextRenderer scrollingText;

        public Entry(TooltipEntry tooltipEntry) {
            this.tooltipEntry = tooltipEntry;
            this.rowActions = new RowActionsWidget(TooltipListWidget.this.screen, tooltipEntry);
            this.reorderActions = new ReorderActionsWidget(TooltipListWidget.this.screen::refreshList, tooltipEntry);
            this.scrollingText = new ScrollingTextRenderer();
        }

        //? if >=26.1 {
        /*@Override
        public void extractContent(GuiGraphicsExtractor context, int mouseX, int mouseY, boolean hovered, float tickDelta) {
            renderRow(context, getContentX(), getContentY(), getContentWidth(), getContentHeight(), mouseX, mouseY, tickDelta);
        }
        *///?} elif >=1.21.9 {
        /*@Override
        public void renderContent(GuiGraphics context, int mouseX, int mouseY, boolean hovered, float tickDelta) {
            renderRow(context, getContentX(), getContentY(), getContentWidth(), getContentHeight(), mouseX, mouseY, tickDelta);
        }
        *///?} else {
        @Override
        public void render(GuiGraphics context, int index, int y, int x, int entryWidth, int entryHeight, int mouseX, int mouseY, boolean hovered, float tickDelta) {
            renderRow(context, x, y, entryWidth, entryHeight, mouseX, mouseY, tickDelta);
        }
        //?}

        //? if >=26.1 {
        /*private void renderRow(GuiGraphicsExtractor context, int x, int y, int entryWidth, int entryHeight, int mouseX, int mouseY, float tickDelta) {
        *///?} else {
        private void renderRow(GuiGraphics context, int x, int y, int entryWidth, int entryHeight, int mouseX, int mouseY, float tickDelta) {
        //?}
            boolean isDisabled = TooltipRegistry.isDisabled(this.tooltipEntry);
            String targetText = TargetName.of(this.tooltipEntry).getString();
            if (this.tooltipEntry.apiEntry) targetText += "  (" + this.tooltipEntry.getIdentifier() + ")";

            rowActions.render(context, x, y, entryWidth, mouseX, mouseY, tickDelta);

            int textStartX = x;
            if (CustomTooltipsConfigRegistry.CONFIG.get().sort_mode == SortMode.MANUAL_ORDER && !TooltipListWidget.this.screen.showsModEntries() && !this.tooltipEntry.apiEntry) {
                reorderActions.render(context, x, y, mouseX, mouseY, tickDelta);
                textStartX += 48; // 2 buttons * 24px
            }

            int buttonsStartX = x + entryWidth - rowActions.getWidth() - 5;
            int availableTextWidth = buttonsStartX - textStartX - 5;

            context.enableScissor(textStartX, y, buttonsStartX, y + entryHeight);
            //? if >=26.1 {
            /*scrollingText.extract(context, targetText, textStartX + 4, y + 6, availableTextWidth, isDisabled);
            *///?} else {
            scrollingText.render(context, targetText, textStartX + 4, y + 6, availableTextWidth, isDisabled);
            //?}
            context.disableScissor();

            boolean isHoveringOverText = mouseX >= textStartX && mouseX < buttonsStartX && mouseY >= y && mouseY < y + entryHeight;
            if (isHoveringOverText) {
                List<Component> hoverTooltip = new ArrayList<>(this.tooltipEntry.getTextComponents(ItemStack.EMPTY));
                TooltipListWidget.this.screen.setHoveredTooltip(hoverTooltip, this.tooltipEntry);
            }
        }

        //? if >=1.21.9 {
        /*@Override
        public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
            if (rowActions.mouseClicked(event, doubleClick)) return true;
            if (!tooltipEntry.apiEntry && reorderActions.mouseClicked(event, doubleClick)) return true;
            return super.mouseClicked(event, doubleClick);
        }
        *///?} else {
        @Override
        public boolean mouseClicked(double mouseX, double mouseY, int button) {
            if (rowActions.mouseClicked(mouseX, mouseY, button)) return true;
            if (!tooltipEntry.apiEntry && reorderActions.mouseClicked(mouseX, mouseY, button)) return true;
            return super.mouseClicked(mouseX, mouseY, button);
        }
        //?}

        @Override
        public @NotNull Component getNarration() {
            return Component.translatable("customtooltips.tooltip_list_widget.entry.narration", TargetName.of(this.tooltipEntry));
        }
    }
}