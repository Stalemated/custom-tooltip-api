package com.stalemated.customtooltips.core.header;

//? if <1.21.2 {
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexMultiConsumer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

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

    private static void addCorner(VertexConsumer buffer, float x, float z) {
        //? if >=1.21 {
        /*buffer.addVertex(x, 0, z).setColor(255, 255, 255, 255).setUv(0, 0).setUv1(0, 0).setUv2(0, 0).setNormal(0, 1, 0);
        *///?} else {
        buffer.vertex(x, 0, z).color(255, 255, 255, 255).uv(0, 0).overlayCoords(0, 0).uv2(0, 0).normal(0, 1, 0).endVertex();
        //?}
    }
}
//?}
