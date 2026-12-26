package com.stalemated.customtooltips.core.header;

//? if <1.21.2 {
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import org.joml.Vector3f;
import net.minecraft.MethodsReturnNonnullByDefault;

@MethodsReturnNonnullByDefault
final class ModelBounds extends MultiBufferSource.BufferSource {
    private final Function<RenderType, Texels> texelsOf;
    private final Map<RenderType, Texels> texelsByType = new HashMap<>();
    private final Extent whole = new Extent();
    private final Extent visible = new Extent();

    ModelBounds() {
        this(type -> Texels.OPAQUE);
    }

    ModelBounds(Function<RenderType, Texels> texelsOf) {
        super(null, new LinkedHashMap<>());
        this.texelsOf = texelsOf;
    }

    @Override
    public VertexConsumer getBuffer(RenderType type) {
        return new Corners(this.texelsByType.computeIfAbsent(type, this.texelsOf));
    }

    ModelCenter center() {
        if (this.whole.isEmpty()) return ModelCenter.OF_SLOT;
        Vector3f center = this.whole.center();
        return new ModelCenter(center.x, center.z);
    }

    ModelFit fitInto(int size) {
        if (this.whole.isEmpty()) return null;
        Extent shown = this.visible.isEmpty() ? this.whole : this.visible;
        Vector3f center = shown.center();
        Vector3f lengths = shown.size();
        double widestAngle = Math.hypot(lengths.x, lengths.z);
        return new ModelFit(center.x, center.y, center.z, (float) (size / Math.max(lengths.y, widestAngle)));
    }

    private final class Corners implements VertexConsumer {
        private final Texels texels;
        private final TexturedQuad quad = new TexturedQuad();
        private Vector3f corner;

        private Corners(Texels texels) {
            this.texels = texels;
        }

        private void add(float x, float y, float z) {
            this.corner = new Vector3f(x, y, z);
            ModelBounds.this.whole.add(this.corner);
        }

        private void addTexture(float u, float v) {
            if (this.quad.fill(this.corner, u, v)) this.quad.addVisibleParts(this.texels, ModelBounds.this.visible);
        }

        //? if >=1.21 {
        /*@Override
        public VertexConsumer addVertex(float x, float y, float z) {
            add(x, y, z);
            return this;
        }

        @Override
        public VertexConsumer setColor(int red, int green, int blue, int alpha) {
            return this;
        }

        @Override
        public VertexConsumer setUv(float u, float v) {
            addTexture(u, v);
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
            add((float) x, (float) y, (float) z);
            return this;
        }

        @Override
        public VertexConsumer color(int red, int green, int blue, int alpha) {
            return this;
        }

        @Override
        public VertexConsumer uv(float u, float v) {
            addTexture(u, v);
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
