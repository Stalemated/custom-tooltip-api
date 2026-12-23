package com.stalemated.customtooltips.core.background;

//? if <1.21.2 && fabric {
import com.stalemated.customtooltips.config.TooltipConfig;
import com.stalemated.customtooltips.core.CurrentTooltip;
import com.stalemated.customtooltips.core.TooltipDecoration;
import com.stalemated.customtooltips.core.TooltipDecorations;
import com.stalemated.customtooltips.core.TooltipLook;
import java.util.List;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class ItemTooltipBackgroundTest {
    private final TooltipConfig config = new TooltipConfig();

    @BeforeAll
    static void bootMinecraft() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @AfterEach
    void removeOtherMods() {
        TooltipDecorations.shareWith(List.of(), List.of());
    }

    @Test
    void theRarityColorsTheBorderUnlessAnotherModColorsIt() {
        this.config.rarity_border = true;

        CurrentTooltip.render(TooltipLook.VANILLA, new ItemStack(Items.COMMAND_BLOCK), () -> {
            TooltipDecorations.shareWith(List.of((decoration, stack) -> decoration == TooltipDecoration.SHADOW), List.of());
            assertNotNull(ItemTooltipBackground.lookWithRarityBorder(this.config).border());

            TooltipDecorations.shareWith(List.of((decoration, stack) -> decoration == TooltipDecoration.BORDER), List.of());
            assertNull(ItemTooltipBackground.lookWithRarityBorder(this.config).border());
        });
    }
}
//?}
