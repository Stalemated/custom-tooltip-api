package com.stalemated.customtooltips.api.enums;

/**
 * Color and animation style applied to a tooltip's text.
 */
public enum TooltipStyle {
    /** Single solid color. */
    SOLID,
    /** Static gradient across the text. */
    STATIC_GRADIENT,
    /** Animated gradient sliding along the text. */
    SLIDE_GRADIENT,
    /** Animated gradient pulsing between the configured colors. */
    BREATHING_GRADIENT,
    /** Animated rainbow cycle. */
    RAINBOW
}
