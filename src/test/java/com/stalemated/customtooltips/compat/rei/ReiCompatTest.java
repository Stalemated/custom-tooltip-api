package com.stalemated.customtooltips.compat.rei;

//? if fabric && rei {
import java.lang.reflect.Proxy;
import me.shedaniel.rei.api.common.entry.EntryStack;
import me.shedaniel.rei.api.common.entry.type.EntryDefinition;
import me.shedaniel.rei.impl.common.entry.TypedEntryStack;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ReiCompatTest {

    @BeforeAll
    static void bootMinecraft() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void theEntryOfAnItemTellsWhichItemItIs() {
        ItemStack bow = new ItemStack(Items.BOW);

        assertSame(bow, ReiCompat.itemOf(entryOf(bow)));
    }

    @Test
    void anEntryThatIsNotAnItemHasNone() {
        assertTrue(ReiCompat.itemOf(entryOf("minecraft:water")).isEmpty());
    }

    @SuppressWarnings("unchecked")
    private static <T> EntryStack<T> entryOf(T value) {
        EntryDefinition<T> anyValue = (EntryDefinition<T>) Proxy.newProxyInstance(
                ReiCompatTest.class.getClassLoader(), new Class<?>[]{EntryDefinition.class}, (proxy, method, args) -> method.getName().equals("acceptsNull"));
        return new TypedEntryStack<>(anyValue, value);
    }
}
//?}
