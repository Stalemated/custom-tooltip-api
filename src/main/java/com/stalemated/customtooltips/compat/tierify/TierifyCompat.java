package com.stalemated.customtooltips.compat.tierify;

//? if tierify {
import com.stalemated.customtooltips.compat.ModClasses;
import com.stalemated.customtooltips.core.CurrentTooltip;
import elocindev.tierify.Tierify;
import elocindev.tierify.TierifyClient;

public final class TierifyCompat {
    private static final boolean TIERIFY_PRESENT = ModClasses.isPresent("elocindev.tierify.TierifyClient");

    private TierifyCompat() {
    }

    public static TierBorder currentBorder() {
        if (!TIERIFY_PRESENT || !CurrentTooltip.isItem() || !Tierify.CLIENT_CONFIG.tieredTooltip) return null;
        return TierBorder.find(CurrentTooltip.stack(), TierifyClient.BORDER_TEMPLATES);
    }
}
//?}
