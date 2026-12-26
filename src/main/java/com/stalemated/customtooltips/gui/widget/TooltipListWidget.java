package com.stalemated.customtooltips.gui.widget;

import com.stalemated.customtooltips.TooltipEntry;
import com.stalemated.customtooltips.config.CustomTooltipsConfigRegistry;
import com.stalemated.customtooltips.config.TooltipConfig;
import com.stalemated.customtooltips.core.EntryOrder;
import com.stalemated.customtooltips.core.EntrySearch;
import com.stalemated.customtooltips.core.TooltipRegistry;
import com.stalemated.customtooltips.core.sorting.SortMode;
import com.stalemated.customtooltips.core.sorting.TooltipSorter;
import com.stalemated.customtooltips.gui.screen.TooltipListScreen;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ContainerObjectSelectionList;
import net.minecraft.client.gui.components.events.GuiEventListener;

public class TooltipListWidget extends ContainerObjectSelectionList<TooltipRow> {
    private static final int ROW_HEIGHT = 25;
    private static final int MAX_ROW_WIDTH = 500;

    private final TooltipListScreen screen;
    private final int top;
    private final int bottom;
    private EntrySearch search = EntrySearch.of("");
    private String highlightedId;
    private TooltipRow movingRow;
    private int mouseY;

    public TooltipListWidget(Minecraft client, int width, int height, int top, int bottom, TooltipListScreen screen) {
        //? if >=1.20.4 {
        /*super(client, width, bottom - top, top, ROW_HEIGHT);
        *///?} else {
        super(client, width, height, top, bottom, ROW_HEIGHT);
        //?}
        this.screen = screen;
        this.top = top;
        this.bottom = bottom;
    }

    TooltipListScreen screen() {
        return this.screen;
    }

    public EntrySearch search() {
        return this.search;
    }

    public void updateEntries(String searchText) {
        TooltipRow focusedRow = this.getFocused();
        int focusedWidget = focusedRow == null ? -1 : focusedRow.focusedWidgetIndex();
        releaseFocus();

        this.clearEntries();
        this.search = EntrySearch.of(searchText);
        this.highlightedId = null;
        this.movingRow = null;

        TooltipConfig config = CustomTooltipsConfigRegistry.CONFIG.get();
        List<TooltipEntry> entries = shownEntries(config);
        TooltipSorter.sort(entries, config);
        for (TooltipEntry entry : entries) {
            if (this.search.matches(entry)) this.addEntry(new TooltipRow(this, entry, config.entries.indexOf(entry)));
        }
        this.setScrollAmount(scrollPosition());

        if (focusedWidget >= 0) focus(focusedRow.entry(), focusedWidget);
    }

    private List<TooltipEntry> shownEntries(TooltipConfig config) {
        List<TooltipEntry> entries = new ArrayList<>();
        if (this.screen.showsModEntries() || this.search.isForItem()) entries.addAll(TooltipRegistry.apiEntries());
        if (!this.screen.showsModEntries()) entries.addAll(config.entries);
        return entries;
    }

    private void focus(TooltipEntry entry, int widget) {
        int row = rowOf(entry.getIdentifier());
        if (row < 0) return;

        TooltipRow focusedRow = this.children().get(row);
        this.setFocused(focusedRow);
        focusedRow.setFocused(focusedRow.children().get(widget));
    }

    public void releaseFocus() {
        TooltipRow focusedRow = this.getFocused();
        if (focusedRow != null) focusedRow.setFocused(null);
        this.setFocused(null);
    }

    @Override
    public void setFocused(GuiEventListener listener) {
        super.setFocused(listener instanceof TooltipRow row && this.children().contains(row) ? row : null);
    }

    public double scrollPosition() {
        //? if >=1.21.4 {
        /*return this.scrollAmount();
        *///?} else {
        return this.getScrollAmount();
        //?}
    }

    public boolean highlight(String entryId) {
        int row = rowOf(entryId);
        if (row < 0) return false;

        this.highlightedId = entryId;
        int hiddenAbove = this.top - this.getRowTop(row);
        int hiddenBelow = this.getRowBottom(row) - this.bottom;
        if (hiddenAbove > 0) this.setScrollAmount(scrollPosition() - hiddenAbove);
        else if (hiddenBelow > 0) this.setScrollAmount(scrollPosition() + hiddenBelow);
        return true;
    }

    boolean isHighlighted(TooltipEntry entry) {
        return entry.getIdentifier().equals(this.highlightedId);
    }

    private int rowOf(String entryId) {
        for (int row = 0; row < this.children().size(); row++) {
            if (this.children().get(row).entry().getIdentifier().equals(entryId)) return row;
        }
        return -1;
    }

    boolean canMoveEntries() {
        return CustomTooltipsConfigRegistry.CONFIG.get().sort_mode == SortMode.MANUAL_ORDER;
    }

    boolean startMoving(TooltipRow row) {
        if (!canMoveEntries()) return false;
        this.movingRow = row;
        return true;
    }

    public boolean isMoving() {
        return this.movingRow != null;
    }

    public boolean cancelMoving() {
        boolean wasMoving = isMoving();
        this.movingRow = null;
        return wasMoving;
    }

    boolean isMoving(TooltipRow row) {
        return this.movingRow == row;
    }

    public void followMouse(int mouseY) {
        this.mouseY = mouseY;
    }

    public void scrollWhileMoving() {
        if (isMoving()) this.setScrollAmount(scrollPosition() + RowDrag.scrollStep(this.mouseY, this.top, this.bottom));
    }

    public int dropLineY() {
        int line = this.getRowTop(0) + gapUnderMouse() * ROW_HEIGHT - 3;
        return Math.max(this.top, Math.min(line, this.bottom - 2));
    }

    public void drop() {
        if (!isMoving()) return;

        TooltipEntry entry = this.movingRow.entry();
        int gap = gapInConfig(gapUnderMouse());
        this.movingRow = null;
        this.screen.moveEntry(entry, EntryOrder.indexAfterDrop(indexInConfig(entry), gap));
    }

    private int gapUnderMouse() {
        return RowDrag.gapAt(this.mouseY - this.getRowTop(0), ROW_HEIGHT, this.children().size());
    }

    private int gapInConfig(int gap) {
        List<TooltipRow> rows = this.children();
        for (int row = gap; row < rows.size(); row++) {
            if (!rows.get(row).entry().apiEntry) return indexInConfig(rows.get(row).entry());
        }
        return indexInConfig(rows.get(rows.size() - 1).entry()) + 1;
    }

    private static int indexInConfig(TooltipEntry entry) {
        return CustomTooltipsConfigRegistry.CONFIG.get().entries.indexOf(entry);
    }

    boolean moveToNeighbour(TooltipRow row, int direction) {
        if (!canMoveEntries()) return false;

        int neighbour = this.children().indexOf(row) + direction;
        boolean isInList = neighbour >= 0 && neighbour < this.children().size();
        if (isInList && !this.children().get(neighbour).entry().apiEntry) this.screen.moveEntry(row.entry(), indexInConfig(this.children().get(neighbour).entry()));
        return true;
    }

    boolean moveToTypedPosition(TooltipEntry entry, String position) {
        EntryOrder.typedIndex(position, CustomTooltipsConfigRegistry.CONFIG.get().entries.size())
                .ifPresent(index -> this.screen.moveEntry(entry, index));
        return true;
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
}
