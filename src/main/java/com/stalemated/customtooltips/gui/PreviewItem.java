package com.stalemated.customtooltips.gui;

//? if <1.21.2 {
import com.stalemated.customtooltips.TooltipEntry;
import com.stalemated.lib.predicate.target.TargetMatcher;
import java.util.Objects;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemStack;

final class PreviewItem {
    private static Found lastFound = new Found("", false, ItemStack.EMPTY);

    private PreviewItem() {
    }

    static ItemStack of(TooltipEntry entry) {
        boolean inWorld = Minecraft.getInstance().level != null;
        if (!lastFound.isFor(entry.target, inWorld)) lastFound = new Found(entry.target, inWorld, firstMatch(entry.runtimeCache().targetMatcher()));
        return lastFound.stack();
    }

    private static ItemStack firstMatch(TargetMatcher matcher) {
        if (matcher == null) return ItemStack.EMPTY;
        return BuiltInRegistries.ITEM.stream()
                .map(ItemStack::new)
                .filter(stack -> !stack.isEmpty() && matcher.matches(stack))
                .findFirst()
                .orElse(ItemStack.EMPTY);
    }

    private record Found(String target, boolean inWorld, ItemStack stack) {
        boolean isFor(String otherTarget, boolean otherInWorld) {
            return Objects.equals(this.target, otherTarget) && this.inWorld == otherInWorld;
        }
    }
}
//?}
