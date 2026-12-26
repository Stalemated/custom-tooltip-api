package com.stalemated.customtooltips.core.header;

//? if <1.21.2 {
import net.minecraft.client.renderer.MultiBufferSource;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MeasuringBuffersTest {
    private final MultiBufferSource.BufferSource gameBuffers = new ModelBounds();

    @Test
    void aRendererThatAsksTheGameForBuffersIsMeasuredToo() {
        MeasuringBuffers.measure(given -> assertSame(given, MeasuringBuffers.insteadOf(this.gameBuffers)));

        assertSame(this.gameBuffers, MeasuringBuffers.insteadOf(this.gameBuffers));
    }

    @Test
    void theGameGetsItsBuffersBackWhenARendererFails() {
        assertThrows(IllegalStateException.class, () -> MeasuringBuffers.measure(given -> {
            throw new IllegalStateException("no az_id");
        }));

        assertSame(this.gameBuffers, MeasuringBuffers.insteadOf(this.gameBuffers));
    }
}
//?}
