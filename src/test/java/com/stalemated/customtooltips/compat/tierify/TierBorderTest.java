package com.stalemated.customtooltips.compat.tierify;

//? if tierify {
import com.stalemated.customtooltips.core.TooltipPalette;
import com.stalemated.customtooltips.core.frame.FramePiece;
import com.stalemated.customtooltips.core.frame.FramePieceRegion;
import com.stalemated.customtooltips.core.frame.TooltipFrame;
import com.stalemated.lib.util.ResourceIds;
import draylar.tiered.api.BorderTemplate;
import java.util.List;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class TierBorderTest {
    private static final int X = 100;
    private static final int Y = 60;
    private static final int WIDTH = 150;
    private static final int HEIGHT = 90;
    private static final int OUTLINE = 4;

    private static final List<BorderTemplate> TEMPLATES = List.of(
            template(0, 0xFFBABABA, 0xFF565656, "common_melee_1"),
            template(5, 0xFFAA1616, 0xFF5A0A0A, "mythic_melee_1"),
            template(13, 0xFF00FFFF, 0xFF008080, "cosmic_melee_1"));

    @BeforeAll
    static void bootMinecraft() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void anItemTakesTheColorsOfItsTier() {
        TierBorder mythic = TierBorder.find(swordOfTier("mythic_melee_1"), TEMPLATES);

        assertEquals(new TooltipPalette(0xF0100010, 0xF0100010, 0xFFAA1616, 0xFF5A0A0A), mythic.colors());
    }

    @Test
    void anItemWithoutTierOrWithAnUnknownOneHasNoTierBorder() {
        assertNull(TierBorder.find(new ItemStack(Items.IRON_SWORD), TEMPLATES));
        assertNull(TierBorder.find(swordOfTier("removed_melee_1"), TEMPLATES));
    }

    @Test
    void theFramePiecesLandWhereTierifyDrawsThem() {
        TooltipFrame frame = TierBorder.find(swordOfTier("mythic_melee_1"), TEMPLATES).frame();

        assertEquals(ResourceIds.parse("tiered:textures/gui/tiered_borders.png"), frame.texture());
        assertPiece(frame, FramePiece.TOP_LEFT, X - 6, Y - 6, 0, 80);
        assertPiece(frame, FramePiece.TOP, X + WIDTH / 2 - 24, Y - 9, 8, 80);
        assertPiece(frame, FramePiece.TOP_RIGHT, X + WIDTH - 2, Y - 6, 56, 80);
        assertPiece(frame, FramePiece.BOTTOM_LEFT, X - 6, Y + HEIGHT - 2, 0, 88);
        assertPiece(frame, FramePiece.BOTTOM, X + WIDTH / 2 - 24, Y + HEIGHT + 1, 8, 88);
        assertPiece(frame, FramePiece.BOTTOM_RIGHT, X + WIDTH - 2, Y + HEIGHT - 2, 56, 88);
    }

    @Test
    void bordersPastTheEighthUseTheRightHalfOfTheTexture() {
        TooltipFrame frame = TierBorder.find(swordOfTier("cosmic_melee_1"), TEMPLATES).frame();

        assertPiece(frame, FramePiece.TOP_LEFT, X - 6, Y - 6, 64, 80);
        assertPiece(frame, FramePiece.BOTTOM_RIGHT, X + WIDTH - 2, Y + HEIGHT - 2, 120, 88);
    }

    private static void assertPiece(TooltipFrame frame, FramePiece piece, int x, int y, int u, int v) {
        FramePieceRegion region = frame.pieces().get(piece);
        assertEquals(List.of(x, y, u, v), List.of(
                piece.left(X - OUTLINE, WIDTH + OUTLINE * 2, region), piece.top(Y - OUTLINE, HEIGHT + OUTLINE * 2, region),
                region.u(), region.v()), piece.key());
    }

    private static ItemStack swordOfTier(String tier) {
        ItemStack sword = new ItemStack(Items.IRON_SWORD);
        sword.getOrCreateTagElement("Tiered").putString("Tier", "tiered:" + tier);
        return sword;
    }

    private static BorderTemplate template(int index, int start, int end, String tier) {
        return new BorderTemplate(index, "tiered_borders", start, end, 0xF0100010, List.of("{Tier:\"tiered:" + tier + "\"}"));
    }
}
//?}
