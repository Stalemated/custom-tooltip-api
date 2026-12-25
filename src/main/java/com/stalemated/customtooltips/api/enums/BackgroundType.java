package com.stalemated.customtooltips.api.enums;

/**
 * Rendering mode used for a tooltip's background.
 */
public enum BackgroundType {
    /** Single flat background color. */
    SOLID,
    /** Vertical gradient between two background colors. */
    GRADIENT,
    /** Single texture stretched to fill the tooltip background. */
    SIMPLE_TEXTURE,
    /** Nine-slice framed texture scaled to fit the tooltip background. */
    TEXTURE,
    /** Texture tiled repeatedly across the tooltip background. */
    REPEATING_TEXTURE
}