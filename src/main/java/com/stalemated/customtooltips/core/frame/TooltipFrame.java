package com.stalemated.customtooltips.core.frame;

import java.util.Map;
import net.minecraft.resources.ResourceLocation;

public record TooltipFrame(ResourceLocation texture, int textureWidth, int textureHeight, Map<FramePiece, FramePieceRegion> pieces) {
}
