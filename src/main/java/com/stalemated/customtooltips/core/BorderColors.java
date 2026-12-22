package com.stalemated.customtooltips.core;

public record BorderColors(int top, int bottom) {
    private static final int OPAQUE = 0xFF000000;
    private static final int HALF_BRIGHTNESS_BITS = 0x7F7F7F;

    static BorderColors fadingFrom(int rgb) {
        return new BorderColors(OPAQUE | rgb, OPAQUE | ((rgb >> 1) & HALF_BRIGHTNESS_BITS));
    }
}
