package com.stalemated.customtooltips.core.background;

//? if fabric && <1.20.2 {
import com.stalemated.lib.util.ResourceIds;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BackgroundTextureDrawerTest {
    private static final ResourceLocation RELIC = ResourceIds.of("customtooltips", "textures/gui/tooltip_frames/relic.png");

    @Test
    void theQueuedBackgroundIsPaintedBeforeTheTexture() {
        QueuedGraphics graphics = new QueuedGraphics();

        assertThrows(IllegalStateException.class, () -> BackgroundTextureDrawer.draw(graphics, RELIC, 1.0f, List.of()), "OpenGL must refuse to draw in a test");

        assertTrue(graphics.queuePainted);
    }

    private static class QueuedGraphics extends GuiGraphics {
        private boolean queuePainted;

        private QueuedGraphics() {
            super(null, null);
        }

        @Override
        public void flush() {
            this.queuePainted = true;
        }
    }
}
//?}
