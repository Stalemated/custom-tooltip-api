package com.stalemated.customtooltips.core;

import com.stalemated.customtooltips.TooltipEntry;
import com.stalemated.customtooltips.api.CustomTooltipApi;
import com.stalemated.customtooltips.config.TooltipConfig;
import com.stalemated.lib.util.ResourceIds;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.awt.Color;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TooltipRegistryTest {
    //? if fabric {
    @BeforeAll
    static void bootMinecraft() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void anIdCanBeRegisteredOnlyOnce() {
        CustomTooltipApi.builder("minecraft:stick").id("cta_test:only_once").register();

        IllegalArgumentException twice = assertThrows(IllegalArgumentException.class,
                () -> CustomTooltipApi.builder("minecraft:apple").id("cta_test:only_once").register());
        assertEquals("tooltip id cta_test:only_once is already registered", twice.getMessage());
    }

    @Test
    void oneEntryGivesEachItemItsOwnBorderAndFrame() {
        Map<Integer, String> framesByTier = Map.of(1, "cta_test:common", 2, "cta_test:mythic");
        Map<Integer, Color> colorsByTier = Map.of(1, new Color(0xFFBABABA, true), 2, new Color(0xFFAA1616, true));
        CustomTooltipApi.builder("minecraft:golden_sword")
                .id("cta_test:tier_look")
                .displayCondition(stack -> framesByTier.containsKey(stack.getDamageValue()))
                .dynamicBorderColors(stack -> List.of(colorsByTier.get(stack.getDamageValue()), Color.BLACK))
                .dynamicFrame(stack -> ResourceIds.parse(framesByTier.get(stack.getDamageValue())))
                .register();

        assertEquals(new BorderColors(0xFFBABABA, 0xFF000000), lookOfSwordWithTier(1).border());
        assertEquals(ResourceIds.parse("cta_test:common"), lookOfSwordWithTier(1).frame());
        assertEquals(new BorderColors(0xFFAA1616, 0xFF000000), lookOfSwordWithTier(2).border());
        assertEquals(ResourceIds.parse("cta_test:mythic"), lookOfSwordWithTier(2).frame());
        assertEquals(TooltipLook.VANILLA, lookOfSwordWithTier(0));
    }

    private static TooltipLook lookOfSwordWithTier(int tier) {
        ItemStack sword = new ItemStack(Items.GOLDEN_SWORD);
        sword.setDamageValue(tier);
        return TooltipLook.of(TooltipRegistry.activeEntries().match(sword, false).shown(), sword);
    }

    @Test
    void aTooltipDisabledUnderItsOldIdStaysHidden() {
        TooltipEntry lore = CustomTooltipApi.builder("minecraft:blaze_rod").addLine("Old lore").id("cta_test:blaze_lore").build();
        TooltipConfig config = new TooltipConfig();
        config.disabled_entries.add(lore.legacyApiIdentifier());

        try {
            CustomTooltipApi.registerTooltip(lore);
            TooltipRegistry.reload(config);

            assertTrue(TooltipRegistry.isDisabled(lore));
            assertEquals(List.of(), TooltipRegistry.activeEntries().match(new ItemStack(Items.BLAZE_ROD), false).shown());
        } finally {
            TooltipRegistry.reload(new TooltipConfig());
        }
    }
    //?}
}
