package com.stalemated.customtooltips.core;

import com.stalemated.customtooltips.api.enums.ItemModelDisplay;
import com.stalemated.lib.util.state.SharedTooltipState;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
//? if fabric {
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
//?}
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.world.item.ItemStack;
import org.junit.jupiter.api.Test;

import static com.stalemated.customtooltips.core.TooltipColors.UNCHANGED_OPACITY;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CurrentTooltipTest {
    private static final ItemStack NO_STACK = null;

    @Test
    void aTooltipDrawnLaterKeepsTheLookItWasSetWith() {
        TooltipLook halfOpacity = new TooltipLook(null, 0.5f, null, UNCHANGED_OPACITY, null, ItemModelDisplay.DEFAULT);
        AtomicReference<TooltipLook> lookWhileDrawing = new AtomicReference<>();
        AtomicReference<Runnable> later = new AtomicReference<>();

        CurrentTooltip.render(halfOpacity, NO_STACK, () -> later.set(CurrentTooltip.drawLater(() -> lookWhileDrawing.set(CurrentTooltip.look()))));
        later.get().run();

        assertSame(halfOpacity, lookWhileDrawing.get());
        assertSame(TooltipLook.VANILLA, CurrentTooltip.look());
    }

    @Test
    void onlyATooltipSetWhileAnItemIsShownIsStyled() {
        AtomicBoolean styledWhileDrawing = new AtomicBoolean();
        AtomicReference<Runnable> itemTooltip = new AtomicReference<>();
        Runnable recordStyled = () -> styledWhileDrawing.set(CurrentTooltip.isStyled());

        CurrentTooltip.render(TooltipLook.VANILLA, NO_STACK, () -> itemTooltip.set(CurrentTooltip.drawLater(recordStyled)));
        Runnable buttonTooltip = CurrentTooltip.drawLater(recordStyled);

        itemTooltip.get().run();
        assertTrue(styledWhileDrawing.get());
        buttonTooltip.run();
        assertFalse(styledWhileDrawing.get());
    }

    //? if fabric {
    @Test
    void aTooltipOfSomethingThatIsNotAnItemHasALookButNoItem() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
        AtomicBoolean drawn = new AtomicBoolean();

        CurrentTooltip.renderWithoutItem(() -> {
            drawn.set(true);
            assertTrue(CurrentTooltip.isStyled());
            assertTrue(CurrentTooltip.stack().isEmpty());
        });
        assertTrue(drawn.get());
        assertFalse(CurrentTooltip.isStyled());
    }

    @Test
    void anEmptyStackIsDrawnAsATooltipWithoutItem() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
        AtomicBoolean drawn = new AtomicBoolean();

        CurrentTooltip.renderItem(ItemStack.EMPTY, () -> {
            drawn.set(true);
            assertFalse(CurrentTooltip.isStyled());
        });
        assertTrue(drawn.get());
    }
    //?}

    @Test
    void aNameReadOnAnotherThreadDoesNotReplaceTheOneBeingDrawn() throws InterruptedException {
        FormattedText shown = Component.literal("Golden Axe");
        CurrentTooltip.recordName(shown);

        Thread searchIndex = new Thread(() -> CurrentTooltip.recordName(Component.literal("Stick")));
        searchIndex.start();
        searchIndex.join();

        assertSame(shown, CurrentTooltip.lastName());
    }

    @Test
    void aTooltipDrawnLaterKeepsTheCustomSizeRequest() {
        AtomicBoolean customSizeWhileDrawing = new AtomicBoolean();
        AtomicReference<Runnable> later = new AtomicReference<>();

        SharedTooltipState.withCustomDimensions(() -> later.set(CurrentTooltip.drawLater(() -> customSizeWhileDrawing.set(SharedTooltipState.isCustomDimensionsRequested()))));
        later.get().run();

        assertTrue(customSizeWhileDrawing.get());
        assertFalse(SharedTooltipState.isCustomDimensionsRequested());
    }
}
