package com.stalemated.customtooltips.compat.emi;

//? if emi {
import com.stalemated.customtooltips.compat.ModClasses;
import com.stalemated.customtooltips.core.CurrentTooltip;
import com.stalemated.customtooltips.core.header.TooltipHeaders;
import dev.emi.emi.api.EmiApi;
import dev.emi.emi.api.render.EmiTooltipMetadata;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.world.item.ItemStack;

public final class EmiCompat {
    private static final boolean TELLS_ITEM = ModClasses.isPresent("dev.emi.emi.api.render.EmiTooltipMetadata");

    private static List<ClientTooltipComponent> slotTooltip = List.of();
    private static EmiIngredient slotStack = EmiStack.EMPTY;

    private EmiCompat() {
    }

    public static List<ClientTooltipComponent> recordSlot(EmiIngredient stack, List<ClientTooltipComponent> tooltip) {
        slotStack = stack;
        slotTooltip = tooltip;
        return tooltip;
    }

    public static void renderTooltip(List<ClientTooltipComponent> components, int mouseX, int mouseY, Consumer<List<ClientTooltipComponent>> render) {
        Runnable renderWithHeader = () -> render.accept(TooltipHeaders.addTo(components));
        ItemStack stack = itemOf(components);
        if (stack.isEmpty() && isNotAnItem(shownStack(components, mouseX, mouseY))) CurrentTooltip.renderWithoutItem(renderWithHeader);
        else CurrentTooltip.renderItem(stack, renderWithHeader);
    }

    private static EmiIngredient shownStack(List<ClientTooltipComponent> components, int mouseX, int mouseY) {
        return components == slotTooltip ? slotStack : EmiApi.getHoveredStack(mouseX, mouseY, true).getStack();
    }

    static boolean isNotAnItem(EmiIngredient shown) {
        List<EmiStack> stacks = shown.getEmiStacks();
        return stacks.size() == 1 && !stacks.get(0).isEmpty() && stacks.get(0).getItemStack().isEmpty();
    }

    static ItemStack itemOf(List<ClientTooltipComponent> components) {
        if (!TELLS_ITEM) return ItemStack.EMPTY;

        List<EmiStack> shown = EmiTooltipMetadata.of(components).getStack().getEmiStacks();
        return shown.size() == 1 ? shown.get(0).getItemStack() : ItemStack.EMPTY;
    }
}
//?}
