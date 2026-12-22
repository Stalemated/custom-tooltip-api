package com.stalemated.customtooltips.core.frame;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public enum FramePiece {
    TOP_LEFT("top_left", FrameAlignment.START, FrameAlignment.START),
    TOP("top", FrameAlignment.CENTER, FrameAlignment.START),
    TOP_RIGHT("top_right", FrameAlignment.END, FrameAlignment.START),
    BOTTOM_LEFT("bottom_left", FrameAlignment.START, FrameAlignment.END),
    BOTTOM("bottom", FrameAlignment.CENTER, FrameAlignment.END),
    BOTTOM_RIGHT("bottom_right", FrameAlignment.END, FrameAlignment.END);

    private static final Map<String, FramePiece> BY_KEY = Arrays.stream(values()).collect(Collectors.toMap(FramePiece::key, Function.identity()));
    private static final List<String> KEYS = Arrays.stream(values()).map(FramePiece::key).toList();

    private final String key;
    private final FrameAlignment horizontal;
    private final FrameAlignment vertical;

    FramePiece(String key, FrameAlignment horizontal, FrameAlignment vertical) {
        this.key = key;
        this.horizontal = horizontal;
        this.vertical = vertical;
    }

    public static Optional<FramePiece> byKey(String key) {
        return Optional.ofNullable(BY_KEY.get(key));
    }

    public static List<String> keys() {
        return KEYS;
    }

    public String key() {
        return this.key;
    }

    public int left(int boxLeft, int boxWidth, FramePieceRegion region) {
        return this.horizontal.place(boxLeft, boxWidth, region.width()) + region.offsetX();
    }

    public int top(int boxTop, int boxHeight, FramePieceRegion region) {
        return this.vertical.place(boxTop, boxHeight, region.height()) + region.offsetY();
    }
}
