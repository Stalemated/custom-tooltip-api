package com.stalemated.customtooltips.compat.tierify;

//? if tierify {
import com.stalemated.customtooltips.core.TooltipPalette;
import com.stalemated.customtooltips.core.frame.FramePiece;
import com.stalemated.customtooltips.core.frame.FramePieceRegion;
import com.stalemated.customtooltips.core.frame.TooltipFrame;
import draylar.tiered.api.BorderTemplate;
import java.util.List;
import java.util.Map;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;

public record TierBorder(TooltipPalette colors, TooltipFrame frame) {
    private static final String TIER_TAG = "Tiered";
    private static final int TEXTURE_SIZE = 128;
    private static final int BORDERS_PER_COLUMN = 8;
    private static final int BORDER_WIDTH = 64;
    private static final int BORDER_HEIGHT = 16;
    private static final int CORNER = 8;
    private static final int EDGE = 48;

    static TierBorder find(ItemStack stack, List<BorderTemplate> templates) {
        CompoundTag tier = stack.getTagElement(TIER_TAG);
        if (tier == null) return null;

        String decider = tier.getAsString();
        return templates.stream().filter(template -> template.containsDecider(decider)).findFirst().map(TierBorder::of).orElse(null);
    }

    private static TierBorder of(BorderTemplate template) {
        int background = template.getBackgroundGradient();
        TooltipPalette colors = new TooltipPalette(background, background, template.getStartGradient(), template.getEndGradient());
        return new TierBorder(colors, new TooltipFrame(template.getIdentifier(), TEXTURE_SIZE, TEXTURE_SIZE, piecesOf(template.getIndex())));
    }

    private static Map<FramePiece, FramePieceRegion> piecesOf(int index) {
        int left = index / BORDERS_PER_COLUMN * BORDER_WIDTH;
        int top = index % BORDERS_PER_COLUMN * BORDER_HEIGHT;
        int middle = left + CORNER;
        int right = middle + EDGE;
        int bottom = top + CORNER;
        return Map.of(
                FramePiece.TOP_LEFT, new FramePieceRegion(left, top, CORNER, CORNER, -2, -2),
                FramePiece.TOP, new FramePieceRegion(middle, top, EDGE, CORNER, 0, -5),
                FramePiece.TOP_RIGHT, new FramePieceRegion(right, top, CORNER, CORNER, 2, -2),
                FramePiece.BOTTOM_LEFT, new FramePieceRegion(left, bottom, CORNER, CORNER, -2, 2),
                FramePiece.BOTTOM, new FramePieceRegion(middle, bottom, EDGE, CORNER, 0, 5),
                FramePiece.BOTTOM_RIGHT, new FramePieceRegion(right, bottom, CORNER, CORNER, 2, 2));
    }
}
//?}
