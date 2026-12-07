package com.stalemated.customtooltips.registry;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.regex.Pattern;
import net.minecraft.world.item.ItemStack;

public class PlaceholderRegistry {
    public static final Pattern KEY = Pattern.compile("[a-zA-Z_]+");
    private static final Map<String, Function<ItemStack, String>> PLACEHOLDERS = new ConcurrentHashMap<>();

    static {
        DefaultPlaceholders.registerDefaults();
    }

    public static void register(String key, Function<ItemStack, String> provider) {
        if (key == null || !KEY.matcher(key).matches()) throw new IllegalArgumentException("placeholder key must be letters and underscores, got '" + key + "'");
        PLACEHOLDERS.put(key, provider);
    }

    public static Function<ItemStack, String> getProvider(String key) {
        return PLACEHOLDERS.get(key);
    }
}
