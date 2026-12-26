package com.stalemated.customtooltips.core.header;

//? if <1.21.2 {
import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;

public final class WornArmor {
    private static final Set<EquipmentSlot> SLOTS = Set.of(EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET);
    private static final int SIZE = 16;
    private static final int DEPTH = 150;
    private static final int FACING_FRONT = 180;

    private static WornArmor current;

    private final ClientLevel level;
    private final InvisibleStand stand;
    private final FailedItems failures = new FailedItems();
    private ItemStack worn = ItemStack.EMPTY;
    private ModelFit fit;

    private WornArmor(ClientLevel level) {
        this.level = level;
        this.stand = new InvisibleStand(level);
    }

    public static void forgetOtherLevels(ClientLevel level) {
        if (current != null && current.level != level) current = null;
    }

    static boolean isArmor(ItemStack stack) {
        return stack.getItem() instanceof ArmorItem armor && SLOTS.contains(armor.getEquipmentSlot());
    }

    static boolean draw(GuiGraphics graphics, ItemStack stack, int x, int y, float degrees) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null || !isArmor(stack)) return false;

        forgetOtherLevels(level);
        if (current == null) current = new WornArmor(level);
        WornArmor armor = current;
        return armor.failures.draw(stack.getItem(), () -> armor.drawFitted(graphics, stack, x, y, degrees));
    }

    private boolean drawFitted(GuiGraphics graphics, ItemStack stack, int x, int y, float degrees) {
        if (!ModelCenters.looksTheSame(this.worn, stack)) wear(stack.copy());
        if (this.fit == null) return false;

        graphics.flush();
        Lighting.setupForEntityInInventory();
        try {
            render(poseInSlot(graphics, x, y, degrees), graphics.bufferSource());
            graphics.flush();
        } finally {
            Lighting.setupFor3DItems();
        }
        return true;
    }

    private void wear(ItemStack stack) {
        this.worn = stack;
        this.fit = null;
        SLOTS.forEach(slot -> this.stand.setItemSlot(slot, ItemStack.EMPTY));
        this.stand.setItemSlot(((ArmorItem) stack.getItem()).getEquipmentSlot(), stack);

        this.fit = MeasuringBuffers.measure(buffers -> render(new PoseStack(), buffers)).fitInto(SIZE);
    }

    private PoseStack poseInSlot(GuiGraphics graphics, int x, int y, float degrees) {
        PoseStack pose = new PoseStack();
        pose.last().pose().set(graphics.pose().last().pose());
        pose.last().normal().set(graphics.pose().last().normal());
        pose.translate(x + SIZE / 2f, y + SIZE / 2f, DEPTH);
        //? if >=1.20.5 {
        /*pose.scale(this.fit.scale(), this.fit.scale(), -this.fit.scale());
        *///?} else {
        pose.last().pose().scale(this.fit.scale(), this.fit.scale(), -this.fit.scale());
        //?}
        pose.mulPose(Axis.ZP.rotationDegrees(180));
        pose.mulPose(Axis.YP.rotationDegrees(FACING_FRONT + degrees));
        pose.translate(-this.fit.x(), -this.fit.y(), -this.fit.z());
        return pose;
    }

    private void render(PoseStack pose, MultiBufferSource buffers) {
        this.stand.tickCount = (int) this.level.getGameTime();
        Minecraft.getInstance().getEntityRenderDispatcher().render(this.stand, 0, 0, 0, 0, partialTick(), pose, buffers, LightTexture.FULL_BRIGHT);
    }

    private static float partialTick() {
        //? if >=1.21 {
        /*return Minecraft.getInstance().getTimer().getGameTimeDeltaPartialTick(false);
        *///?} else {
        return Minecraft.getInstance().getFrameTime();
        //?}
    }

    private static final class InvisibleStand extends ArmorStand {
        private InvisibleStand(ClientLevel level) {
            super(level, 0, 0, 0);
            setInvisible(true);
        }

        @Override
        public boolean isInvisibleTo(Player player) {
            return true;
        }
    }
}
//?}
