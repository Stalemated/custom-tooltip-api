package com.stalemated.customtooltips.core.header;

//? if fabric && <1.21.2 {
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FailedItemsTest {
    private final FailedItems failures = new FailedItems();

    @BeforeAll
    static void bootMinecraft() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void anItemThatFailsOnceIsNotTriedAgain() {
        AtomicInteger tries = new AtomicInteger();

        for (int frame = 0; frame < 3; frame++) {
            assertFalse(this.failures.draw(Items.IRON_HELMET, () -> {
                tries.incrementAndGet();
                throw new ClassCastException("ArmorStand cannot be cast to AbstractClientPlayer");
            }));
        }
        assertEquals(1, tries.get());
    }

    @Test
    void aModBuiltForAnotherVersionOfItsLibraryCountsAsAFailure() {
        assertFalse(this.failures.draw(Items.IRON_HELMET, () -> {
            throw new NoSuchMethodError("GeoArmorRenderer.prepForRender");
        }));
    }

    @Test
    void theOtherItemsAreStillDrawn() {
        this.failures.draw(Items.IRON_HELMET, () -> {
            throw new IllegalStateException("no az_id");
        });

        assertTrue(this.failures.draw(Items.IRON_BOOTS, () -> true));
    }
}
//?}
