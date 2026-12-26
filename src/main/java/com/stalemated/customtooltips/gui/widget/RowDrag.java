package com.stalemated.customtooltips.gui.widget;

final class RowDrag {
    private static final int EDGE = 20;
    private static final int MAX_SCROLL_STEP = 12;

    private RowDrag() {
    }

    static int gapAt(double distanceFromFirstRow, int rowHeight, int rowCount) {
        long closest = Math.round(distanceFromFirstRow / rowHeight);
        return Math.toIntExact(Math.max(0, Math.min(closest, rowCount)));
    }

    static int scrollStep(int mouseY, int top, int bottom) {
        int insideTopEdge = top + EDGE - mouseY;
        if (insideTopEdge > 0) return -Math.min(insideTopEdge / 2, MAX_SCROLL_STEP);

        int insideBottomEdge = mouseY - (bottom - EDGE);
        return Math.max(0, Math.min(insideBottomEdge / 2, MAX_SCROLL_STEP));
    }
}
