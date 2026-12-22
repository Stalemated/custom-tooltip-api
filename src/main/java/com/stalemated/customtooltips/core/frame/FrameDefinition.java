package com.stalemated.customtooltips.core.frame;

import java.util.Map;
import net.minecraft.resources.ResourceLocation;

public record FrameDefinition(ResourceLocation texture, Map<FramePiece, FramePieceRegion> pieces) {

    public TooltipFrame withTextureSize(int textureWidth, int textureHeight) {
        for (Map.Entry<FramePiece, FramePieceRegion> piece : this.pieces.entrySet()) {
            String key = piece.getKey().key();
            FramePieceRegion region = piece.getValue();
            int right = region.u() + region.width();
            int bottom = region.v() + region.height();
            if (right > textureWidth) throw new IllegalArgumentException(key + " reaches x " + right + " (u " + region.u() + " + width " + region.width() + "), but " + this.texture + " is " + textureWidth + " px wide");
            if (bottom > textureHeight) throw new IllegalArgumentException(key + " reaches y " + bottom + " (v " + region.v() + " + height " + region.height() + "), but " + this.texture + " is " + textureHeight + " px tall");
        }
        return new TooltipFrame(this.texture, textureWidth, textureHeight, this.pieces);
    }
}
