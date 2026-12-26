package com.stalemated.customtooltips.core.header;

//? if <1.21.2 {
import java.util.function.Consumer;
import net.minecraft.client.renderer.MultiBufferSource;

public final class MeasuringBuffers {
    private static ModelBounds measuring;

    private MeasuringBuffers() {
    }

    public static MultiBufferSource.BufferSource insteadOf(MultiBufferSource.BufferSource gameBuffers) {
        return measuring == null ? gameBuffers : measuring;
    }

    static ModelBounds measure(Consumer<MultiBufferSource> drawing) {
        ModelBounds bounds = new ModelBounds(Texels::of);
        measuring = bounds;
        try {
            drawing.accept(bounds);
        } finally {
            measuring = null;
        }
        return bounds;
    }
}
//?}
