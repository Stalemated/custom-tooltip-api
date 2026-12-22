package com.stalemated.customtooltips.core.header;

//? if <1.21.2 {
import com.stalemated.customtooltips.api.enums.ItemModelDisplay;
import com.stalemated.lib.predicate.target.TargetMatcher;
import com.stalemated.lib.predicate.target.TargetMatcherFactory;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ElytraItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
//? if >=1.20.5 {
/*import net.minecraft.world.item.MaceItem;
*///?}
import net.minecraft.world.item.ProjectileWeaponItem;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.item.TieredItem;
import net.minecraft.world.item.TridentItem;

import static com.stalemated.customtooltips.CustomTooltips.LOGGER;

public final class ItemModelRule {
    private static final String EXCLUDED = "!";
    private static final List<Class<? extends Item>> EQUIPMENT = List.of(
            //? if >=1.20.5 {
            /*MaceItem.class,
            *///?}
            ArmorItem.class, ElytraItem.class, ShieldItem.class,
            TieredItem.class, ProjectileWeaponItem.class, TridentItem.class);

    private final ItemModelMode mode;
    private final List<ListedTarget> targets;

    private ItemModelRule(ItemModelMode mode, List<ListedTarget> targets) {
        this.mode = mode;
        this.targets = targets;
    }

    static ItemModelRule of(ItemModelMode mode, List<String> targets) {
        return new ItemModelRule(mode, targets.stream().filter(Objects::nonNull).flatMap(ListedTarget::parse).toList());
    }

    public boolean shows(ItemStack stack, ItemModelDisplay entryChoice) {
        if (stack.isEmpty()) return false;
        if (entryChoice != ItemModelDisplay.DEFAULT) return entryChoice == ItemModelDisplay.SHOW;

        return this.targets.stream()
                .filter(target -> target.matcher().matches(stack))
                .reduce((earlier, later) -> later)
                .map(ListedTarget::shown)
                .orElseGet(() -> modeShows(stack.getItem()));
    }

    private boolean modeShows(Item item) {
        return switch (this.mode) {
            case OFF -> false;
            case EQUIPMENT -> EQUIPMENT.stream().anyMatch(type -> type.isInstance(item));
            case ALL -> true;
        };
    }

    private record ListedTarget(TargetMatcher matcher, boolean shown) {
        static Stream<ListedTarget> parse(String target) {
            String trimmed = target.trim();
            boolean excluded = trimmed.startsWith(EXCLUDED);
            Optional<TargetMatcher> matcher = TargetMatcherFactory.tryCreate(excluded ? trimmed.substring(EXCLUDED.length()) : trimmed);
            if (matcher.isEmpty()) LOGGER.warn("Item model target '{}' is invalid, it is ignored", target);
            return matcher.map(found -> new ListedTarget(found, !excluded)).stream();
        }
    }
}
//?}
