package com.stalemated.customtooltips.compat.emi;

//? if emi {
import com.stalemated.customtooltips.compat.ModClasses;
import com.stalemated.customtooltips.core.CurrentTooltip;
import com.stalemated.customtooltips.core.header.TooltipHeaders;
import dev.emi.emi.api.render.EmiTooltipMetadata;
import dev.emi.emi.api.stack.EmiStack;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.world.item.ItemStack;

public final class EmiCompat {
    private static final boolean TELLS_ITEM = ModClasses.isPresent("dev.emi.emi.api.render.EmiTooltipMetadata");

    private EmiCompat() {
    }

    public static void renderTooltip(List<ClientTooltipComponent> components, Consumer<List<ClientTooltipComponent>> render) {
        ItemStack item = itemOf(components);
        if (item.isEmpty()) {
            render.accept(components);
            return;
        }
        CurrentTooltip.renderItem(item, () -> render.accept(TooltipHeaders.addTo(components)));
    }

    static ItemStack itemOf(List<ClientTooltipComponent> components) {
        if (!TELLS_ITEM) return ItemStack.EMPTY;

        List<EmiStack> shown = EmiTooltipMetadata.of(components).getStack().getEmiStacks();
        return shown.size() == 1 ? shown.get(0).getItemStack() : ItemStack.EMPTY;
    }
}
//?}
