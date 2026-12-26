package com.stalemated.customtooltips.core;

import com.stalemated.customtooltips.TooltipEntry;
import java.util.List;
import java.util.OptionalInt;

public final class EntryOrder {

    private EntryOrder() {
    }

    public static int positionBelow(List<TooltipEntry> entries, TooltipEntry entry) {
        int index = entries.indexOf(entry);
        return index < 0 ? entries.size() : index + 1;
    }

    public static void move(List<TooltipEntry> entries, int from, int to) {
        entries.add(to, entries.remove(from));
    }

    public static int indexAfterDrop(int from, int gap) {
        return gap > from ? gap - 1 : gap;
    }

    public static OptionalInt typedIndex(String position, int entryCount) {
        if (position.isEmpty()) return OptionalInt.empty();
        return OptionalInt.of(Math.max(0, Math.min(Integer.parseInt(position), entryCount) - 1));
    }
}
