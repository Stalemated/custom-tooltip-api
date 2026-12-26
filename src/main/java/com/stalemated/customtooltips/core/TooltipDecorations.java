package com.stalemated.customtooltips.core;

import java.util.List;

public final class TooltipDecorations {
    private static List<TooltipMod> otherMods = List.of();
    private static List<TooltipMod> otherModsInTierify = List.of();

    private TooltipDecorations() {
    }

    public static boolean isShown(TooltipDecoration decoration) {
        return isLeftToUs(decoration, otherMods);
    }

    public static boolean isShownInTierify(TooltipDecoration decoration) {
        return isLeftToUs(decoration, otherModsInTierify);
    }

    public static void shareWith(List<TooltipMod> mods, List<TooltipMod> modsReachingTierify) {
        otherMods = mods;
        otherModsInTierify = modsReachingTierify;
    }

    private static boolean isLeftToUs(TooltipDecoration decoration, List<TooltipMod> mods) {
        return CurrentTooltip.isStyled() && mods.stream().noneMatch(mod -> mod.draws(decoration, CurrentTooltip.stack()));
    }
}
