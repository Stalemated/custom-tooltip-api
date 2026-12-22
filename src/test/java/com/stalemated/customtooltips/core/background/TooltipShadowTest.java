package com.stalemated.customtooltips.core.background;

//? if <1.21.2 {
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TooltipShadowTest {
    private static final int X = 20;
    private static final int Y = 30;
    private static final int WIDTH = 10;
    private static final int HEIGHT = 8;

    @Test
    void theShadowIsTheTooltipMovedTwoPixelsAndOnlyShowsOutsideOfIt() {
        Set<Pixel> expected = tooltipMovedBy(2);
        expected.removeAll(tooltipMovedBy(0));

        List<Pixel> painted = new ArrayList<>();
        for (TooltipShadow.Strip strip : TooltipShadow.around(X, Y, WIDTH, HEIGHT)) {
            painted.addAll(pixels(strip.left(), strip.top(), strip.right(), strip.bottom()));
        }

        assertEquals(expected, new HashSet<>(painted));
        assertEquals(expected.size(), painted.size());
    }

    private static Set<Pixel> tooltipMovedBy(int offset) {
        int left = X + offset;
        int top = Y + offset;
        Set<Pixel> tooltip = new HashSet<>(pixels(left - 4, top - 3, left + WIDTH + 4, top + HEIGHT + 3));
        tooltip.addAll(pixels(left - 3, top - 4, left + WIDTH + 3, top + HEIGHT + 4));
        return tooltip;
    }

    private static List<Pixel> pixels(int left, int top, int right, int bottom) {
        List<Pixel> pixels = new ArrayList<>();
        for (int x = left; x < right; x++) {
            for (int y = top; y < bottom; y++) pixels.add(new Pixel(x, y));
        }
        return pixels;
    }

    private record Pixel(int x, int y) {
    }
}
//?}
