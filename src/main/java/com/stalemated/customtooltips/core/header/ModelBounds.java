package com.stalemated.customtooltips.core.header;

//? if <1.21.2 {
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.LinkedHashMap;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.MethodsReturnNonnullByDefault;

@MethodsReturnNonnullByDefault
final class ModelBounds extends MultiBufferSource.BufferSource {
    private float minX = Float.POSITIVE_INFINITY;
    private float maxX = Float.NEGATIVE_INFINITY;
    private float minZ = Float.POSITIVE_INFINITY;
    private float maxZ = Float.NEGATIVE_INFINITY;

    ModelBounds() {
        super(null, new LinkedHashMap<>());
    }

    @Override
    public VertexConsumer getBuffer(RenderType type) {
        return new Corners();
    }

    ModelCenter center() {
        if (this.minX > this.maxX) return ModelCenter.OF_SLOT;
        return new ModelCenter((this.minX + this.maxX) / 2, (this.minZ + this.maxZ) / 2);
    }

    private final class Corners implements VertexConsumer {
        private void add(float x, float z) {
            ModelBounds.this.minX = Math.min(ModelBounds.this.minX, x);
            ModelBounds.this.maxX = Math.max(ModelBounds.this.maxX, x);
            ModelBounds.this.minZ = Math.min(ModelBounds.this.minZ, z);
            ModelBounds.this.maxZ = Math.max(ModelBounds.this.maxZ, z);
        }

        //? if >=1.21 {
        /*@Override
        public VertexConsumer addVertex(float x, float y, float z) {
            add(x, z);
            return this;
        }

        @Override
        public VertexConsumer setColor(int red, int green, int blue, int alpha) {
            return this;
        }

        @Override
        public VertexConsumer setUv(float u, float v) {
            return this;
        }

        @Override
        public VertexConsumer setUv1(int u, int v) {
            return this;
        }

        @Override
        public VertexConsumer setUv2(int u, int v) {
            return this;
        }

        @Override
        public VertexConsumer setNormal(float x, float y, float z) {
            return this;
        }
        *///?} else {
        @Override
        public VertexConsumer vertex(double x, double y, double z) {
            add((float) x, (float) z);
            return this;
        }

        @Override
        public VertexConsumer color(int red, int green, int blue, int alpha) {
            return this;
        }

        @Override
        public VertexConsumer uv(float u, float v) {
            return this;
        }

        @Override
        public VertexConsumer overlayCoords(int u, int v) {
            return this;
        }

        @Override
        public VertexConsumer uv2(int u, int v) {
            return this;
        }

        @Override
        public VertexConsumer normal(float x, float y, float z) {
            return this;
        }

        @Override
        public void endVertex() {
        }

        @Override
        public void defaultColor(int red, int green, int blue, int alpha) {
        }

        @Override
        public void unsetDefaultColor() {
        }
        //?}
    }
}
//?}
