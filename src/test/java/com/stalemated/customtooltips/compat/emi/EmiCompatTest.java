package com.stalemated.customtooltips.compat.emi;

//? if fabric && emi {
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.stack.ListEmiIngredient;
import dev.emi.emi.screen.tooltip.EmiTextTooltipWrapper;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.List;
import net.minecraft.SharedConstants;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.server.Bootstrap;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.material.Fluids;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EmiCompatTest {
    private static final ClientTooltipComponent LORE = ClientTooltipComponent.create(FormattedCharSequence.EMPTY);

    @BeforeAll
    static void bootMinecraft() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void theTooltipOfAnItemTellsWhichItemItIs() {
        ItemStack usedBow = new ItemStack(Items.BOW);
        usedBow.setDamageValue(7);

        assertTrue(ItemStack.matches(usedBow, EmiCompat.itemOf(List.of(titleOf(EmiStack.of(usedBow)), LORE))));
    }

    @Test
    void aSlotWithSeveralItemsIsNotTheTooltipOfOneItem() {
        EmiIngredient anyPlanks = new ListEmiIngredient(List.of(EmiStack.of(Items.OAK_PLANKS), EmiStack.of(Items.BIRCH_PLANKS)), 1);

        assertTrue(EmiCompat.itemOf(List.of(titleOf(anyPlanks), LORE)).isEmpty());
    }

    @Test
    void fluidsAndPlainTextHaveNoItem() {
        assertTrue(EmiCompat.itemOf(List.of(titleOf(EmiStack.of(Fluids.WATER)))).isEmpty());
        assertTrue(EmiCompat.itemOf(List.of(LORE)).isEmpty());
        assertTrue(EmiCompat.itemOf(List.of()).isEmpty());
    }

    @Test
    void anOldEmiThatDoesNotTellTheItemGivesNone() throws Exception {
        Method itemOf = new OldEmi().loadClass(EmiCompat.class.getName()).getDeclaredMethod("itemOf", List.class);
        itemOf.setAccessible(true);

        assertTrue(((ItemStack) itemOf.invoke(null, List.of(titleOf(EmiStack.of(Items.BOW))))).isEmpty());
    }

    @Test
    void aHoveredFluidIsSomethingThatIsNotAnItem() {
        assertTrue(EmiCompat.isNotAnItem(EmiStack.of(Fluids.WATER)));
    }

    @Test
    void anItemOrNothingUnderTheMouseIsNotStyledAsSomethingElse() {
        assertFalse(EmiCompat.isNotAnItem(EmiStack.of(Items.BOW)));
        assertFalse(EmiCompat.isNotAnItem(EmiStack.EMPTY));
        assertFalse(EmiCompat.isNotAnItem(new ListEmiIngredient(List.of(EmiStack.of(Items.OAK_PLANKS), EmiStack.of(Items.BIRCH_PLANKS)), 1)));
    }

    private static ClientTooltipComponent titleOf(EmiIngredient shown) {
        return new EmiTextTooltipWrapper(shown, FormattedCharSequence.EMPTY);
    }

    private static class OldEmi extends ClassLoader {
        private static final String METADATA = "dev.emi.emi.api.render.EmiTooltipMetadata";

        private OldEmi() {
            super(EmiCompatTest.class.getClassLoader());
        }

        @Override
        protected Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
            if (name.equals(METADATA)) throw new ClassNotFoundException(name);
            if (!name.startsWith("com.stalemated.customtooltips.compat.")) return super.loadClass(name, resolve);
            try (InputStream bytes = super.getResourceAsStream(name.replace('.', '/') + ".class")) {
                byte[] code = bytes.readAllBytes();
                return defineClass(name, code, 0, code.length);
            } catch (IOException e) {
                throw new ClassNotFoundException(name, e);
            }
        }

        @Override
        public URL getResource(String name) {
            return name.equals(METADATA.replace('.', '/') + ".class") ? null : super.getResource(name);
        }
    }
}
//?}
