package com.stalemated.customtooltips.core;

import com.stalemated.customtooltips.TooltipEntry;
import java.util.List;

public final class EntryOrder {

    private EntryOrder() {
    }

    public static int positionBelow(List<TooltipEntry> entries, TooltipEntry entry) {
        int index = entries.indexOf(entry);
        return index < 0 ? entries.size() : index + 1;
    }
}
