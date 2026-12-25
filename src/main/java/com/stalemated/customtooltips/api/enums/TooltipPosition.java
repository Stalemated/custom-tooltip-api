package com.stalemated.customtooltips.api.enums;

/**
 * Position where a custom tooltip entry's text is inserted relative to the existing lines.
 */
public enum TooltipPosition {
    /** Inserted directly below the item name, at the top of the body. */
    TOP,
    /** Appended at the bottom of the tooltip. */
    BOTTOM,
    /** Replaces the item name line. */
    REPLACE_NAME,
    /** Replaces the line selected by {@code lineOffset}. */
    REPLACE_LINE,
    /** Replaces all tooltip lines. */
    REPLACE_ALL,
    /** Appends text to the end of the target line. */
    APPEND,
    /** Prepends text to the start of the target line. */
    PREPEND
}
