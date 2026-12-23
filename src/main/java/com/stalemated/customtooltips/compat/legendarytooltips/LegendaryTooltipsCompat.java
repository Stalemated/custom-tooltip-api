package com.stalemated.customtooltips.compat.legendarytooltips;

//? if legendary_tooltips {
import com.anthonyhilyard.legendarytooltips.config.LegendaryTooltipsConfig;
import com.anthonyhilyard.legendarytooltips.config.LegendaryTooltipsConfig.FrameSource;
import com.stalemated.customtooltips.core.TooltipDecoration;
import com.stalemated.customtooltips.core.TooltipMod;
//? if >=1.20.5 {
/*import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.RegistryAccess;
*///?}
import net.minecraft.world.item.ItemStack;

public final class LegendaryTooltipsCompat implements TooltipMod {

    @Override
    public boolean draws(TooltipDecoration decoration, ItemStack stack) {
        return switch (decoration) {
            case HEADER -> options().nameSeparator.get() || LegendaryTooltipsConfig.showModelForItem(stack);
            case SHADOW -> options().tooltipShadow.get();
            case FRAME -> hasFrame(stack);
            case BORDER -> options().bordersMatchRarity.get() || hasFrame(stack);
        };
    }

    private static boolean hasFrame(ItemStack stack) {
        //? if >=1.20.5 {
        /*return options().getFrameDefinition(stack, registries()).source() != FrameSource.NONE;
        *///?} else {
        return options().getFrameDefinition(stack).source() != FrameSource.NONE;
        //?}
    }

    private static LegendaryTooltipsConfig options() {
        //? if >=1.21 {
        /*return LegendaryTooltipsConfig.getInstance();
        *///?} else {
        return LegendaryTooltipsConfig.INSTANCE;
        //?}
    }

    //? if >=1.20.5 {
    /*private static RegistryAccess registries() {
        ClientLevel level = Minecraft.getInstance().level;
        return level == null ? RegistryAccess.EMPTY : level.registryAccess();
    }
    *///?}
}
//?}
