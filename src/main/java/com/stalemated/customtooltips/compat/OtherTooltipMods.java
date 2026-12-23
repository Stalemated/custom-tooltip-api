package com.stalemated.customtooltips.compat;

import com.stalemated.customtooltips.CustomTooltips;
//? if legendary_tooltips {
import com.stalemated.customtooltips.compat.legendarytooltips.LegendaryTooltipsCompat;
//?}
//? if obscure_tooltips {
import com.stalemated.customtooltips.compat.obscuretooltips.ObscureTooltipsCompat;
//?}
//? if tooltip_overhaul {
import com.stalemated.customtooltips.compat.tooltipoverhaul.TooltipOverhaulCompat;
//?}
import com.stalemated.customtooltips.core.TooltipDecoration;
import com.stalemated.customtooltips.core.TooltipDecorations;
import com.stalemated.customtooltips.core.TooltipMod;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.world.item.ItemStack;

public final class OtherTooltipMods {
    private static final String LEGENDARY_TOOLTIPS = "legendarytooltips";
    private static final String TOOLTIP_OVERHAUL = "tooltipoverhaul";
    private static final String OBSCURE_TOOLTIPS = "obscure_tooltips";
    private static final String SMART_TOOLTIP_SCROLL = "smart_tooltip_scroll";
    private static final List<String> BRIDGED_TO_TIERIFY = List.of(LEGENDARY_TOOLTIPS, TOOLTIP_OVERHAUL);

    private OtherTooltipMods() {
    }

    public static void detect(Predicate<String> isModLoaded) {
        List<OptionsReader> loaded = Stream.of(LEGENDARY_TOOLTIPS, TOOLTIP_OVERHAUL, OBSCURE_TOOLTIPS)
                .filter(isModLoaded)
                .map(modId -> new OptionsReader(modId, optionsOf(modId)))
                .toList();
        boolean bridged = isModLoaded.test(SMART_TOOLTIP_SCROLL);

        TooltipDecorations.shareWith(List.copyOf(loaded), loaded.stream()
                .filter(mod -> bridged && BRIDGED_TO_TIERIFY.contains(mod.modId))
                .map(TooltipMod.class::cast)
                .toList());
    }

    static TooltipMod reading(String modId, TooltipMod options) {
        return new OptionsReader(modId, options);
    }

    private static TooltipMod optionsOf(String modId) {
        return switch (modId) {
            //? if legendary_tooltips {
            case LEGENDARY_TOOLTIPS -> new LegendaryTooltipsCompat();
            //?}
            //? if tooltip_overhaul {
            case TOOLTIP_OVERHAUL -> new TooltipOverhaulCompat();
            //?}
            //? if obscure_tooltips {
            case OBSCURE_TOOLTIPS -> new ObscureTooltipsCompat();
            //?}
            default -> TooltipMod.WITHOUT_OPTIONS;
        };
    }

    private static final class OptionsReader implements TooltipMod {
        private final String modId;
        private TooltipMod options;

        private OptionsReader(String modId, TooltipMod options) {
            this.modId = modId;
            this.options = options;
        }

        @Override
        public boolean draws(TooltipDecoration decoration, ItemStack stack) {
            try {
                return this.options.draws(decoration, stack);
            } catch (LinkageError otherVersion) {
                CustomTooltips.LOGGER.warn("Could not read the options of this version of {}, so it keeps the whole tooltip look", this.modId, otherVersion);
                this.options = WITHOUT_OPTIONS;
                return true;
            }
        }
    }
}
