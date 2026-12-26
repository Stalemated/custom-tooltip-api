package com.stalemated.customtooltips.compat.ae2;

//? if ae2 {
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import com.stalemated.customtooltips.core.CurrentTooltip;

public final class Ae2Compat {

    private Ae2Compat() {
    }

    public static void renderTooltip(AEKey stored, Runnable render) {
        if (stored instanceof AEItemKey item) CurrentTooltip.renderItem(item.toStack(), render);
        else CurrentTooltip.renderWithoutItem(render);
    }
}
//?}
