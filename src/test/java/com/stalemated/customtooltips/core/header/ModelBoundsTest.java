package com.stalemated.customtooltips.core.header;

//? if <1.21.2 {
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexMultiConsumer;
import java.util.BitSet;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ModelBoundsTest {
    private final ModelBounds bounds = new ModelBounds();

    @Test
    void theCenterIsHalfwayBetweenTheOutermostCorners() {
        VertexConsumer buffer = this.bounds.getBuffer(null);
        addCorner(buffer, 6, 160);
        addCorner(buffer, 2, 130);
        addCorner(buffer, 10, 190);

        assertEquals(new ModelCenter(6, 160), this.bounds.center());
    }

    @Test
    void aModelWithoutCornersTurnsAroundTheMiddleOfTheSlot() {
        assertEquals(new ModelCenter(8, 150), this.bounds.center());
    }

    @Test
    void anEnchantedModelWritesToTwoBuffersAtOnce() {
        VertexConsumer glintAndModel = VertexMultiConsumer.create(this.bounds.getBuffer(null), this.bounds.getBuffer(null));
        addCorner(glintAndModel, 0, 100);
        addCorner(glintAndModel, 4, 120);

        assertEquals(new ModelCenter(2, 110), this.bounds.center());
    }

    @Test
    void aTallModelIsScaledToTheHeightOfTheSlot() {
        VertexConsumer buffer = this.bounds.getBuffer(null);
        addCorner(buffer, -0.25f, 1, -0.25f);
        addCorner(buffer, 0.25f, 3, 0.25f);

        assertEquals(new ModelFit(0, 2, 0, 8), this.bounds.fitInto(16));
    }

    @Test
    void aWideModelFitsAtEveryAngleOfTheTurn() {
        VertexConsumer buffer = this.bounds.getBuffer(null);
        addCorner(buffer, 0, 0, 0);
        addCorner(buffer, 3, 1, 4);

        assertEquals(new ModelFit(1.5f, 0.5f, 2, 3.2f), this.bounds.fitInto(16));
    }

    @Test
    void aModelThatDrewNothingHasNoFit() {
        assertNull(this.bounds.fitInto(16));
    }

    @Test
    void transparentPartsOfTheTextureDoNotCount() {
        Texels lowerHalf = new Texels(1, 2, BitSet.valueOf(new long[] {0b10}));
        ModelBounds boots = new ModelBounds(type -> lowerHalf);
        VertexConsumer buffer = boots.getBuffer(null);
        addTexturedCorner(buffer, 0, 12, 0, 0);
        addTexturedCorner(buffer, 4, 12, 1, 0);
        addTexturedCorner(buffer, 4, 0, 1, 1);
        addTexturedCorner(buffer, 0, 0, 0, 1);

        assertEquals(new ModelFit(2, 3, 0, 16 / 6f), boots.fitInto(16));
    }

    @Test
    void aModelWithAnInvisibleTextureKeepsItsWholeSize() {
        ModelBounds cape = new ModelBounds(type -> new Texels(1, 1, new BitSet()));
        VertexConsumer buffer = cape.getBuffer(null);
        addTexturedCorner(buffer, 0, 8, 0, 0);
        addTexturedCorner(buffer, 2, 8, 1, 0);
        addTexturedCorner(buffer, 2, 0, 1, 1);
        addTexturedCorner(buffer, 0, 0, 0, 1);

        assertEquals(new ModelFit(1, 4, 0, 2), cape.fitInto(16));
    }

    private static void addTexturedCorner(VertexConsumer buffer, float x, float y, float u, float v) {
        //? if >=1.21 {
        /*buffer.addVertex(x, y, 0).setColor(255, 255, 255, 255).setUv(u, v).setUv1(0, 0).setUv2(0, 0).setNormal(0, 1, 0);
        *///?} else {
        buffer.vertex(x, y, 0).color(255, 255, 255, 255).uv(u, v).overlayCoords(0, 0).uv2(0, 0).normal(0, 1, 0).endVertex();
        //?}
    }

    private static void addCorner(VertexConsumer buffer, float x, float z) {
        addCorner(buffer, x, 0, z);
    }

    private static void addCorner(VertexConsumer buffer, float x, float y, float z) {
        //? if >=1.21 {
        /*buffer.addVertex(x, y, z).setColor(255, 255, 255, 255).setUv(0, 0).setUv1(0, 0).setUv2(0, 0).setNormal(0, 1, 0);
        *///?} else {
        buffer.vertex(x, y, z).color(255, 255, 255, 255).uv(0, 0).overlayCoords(0, 0).uv2(0, 0).normal(0, 1, 0).endVertex();
        //?}
    }
}
//?}
