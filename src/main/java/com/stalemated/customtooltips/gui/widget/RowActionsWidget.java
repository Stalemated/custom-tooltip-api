package com.stalemated.customtooltips.gui.widget;

import com.stalemated.customtooltips.config.CustomTooltipsConfigRegistry;
import com.stalemated.customtooltips.TooltipEntry;
import com.stalemated.customtooltips.core.EntryOrder;
import com.stalemated.customtooltips.core.LegacyApiIds;
import com.stalemated.customtooltips.core.TooltipRegistry;
import com.stalemated.customtooltips.gui.screen.TooltipEditScreen;
import com.stalemated.customtooltips.gui.screen.TooltipListScreen;
import com.stalemated.customtooltips.gui.EditButtons;
import com.stalemated.customtooltips.gui.EntrySummary;
import com.stalemated.customtooltips.gui.GuiIcon;
import com.stalemated.customtooltips.gui.TargetName;
import com.stalemated.customtooltips.gui.TooltipClipboard;
import com.stalemated.customtooltips.gui.TooltipListChanges;
import com.stalemated.customtooltips.gui.TooltipListToasts;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
//? if >=26.1 {
/*import net.minecraft.client.gui.GuiGraphicsExtractor;
*///?} else {
import net.minecraft.client.gui.GuiGraphics;
//?}
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.ConfirmScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class RowActionsWidget {
    private static final int BUTTON_SIZE = 20;
    private static final int BUTTON_STEP = 24;
    private static final int DELETE_SLOT = 4;
    private static final int DELETE_GAP = 8;

    private final List<Button> fixedButtons;
    private final List<Button> hoverButtons;

    public RowActionsWidget(TooltipListScreen screen, TooltipEntry entry) {
        Button enable = enableButton(screen, entry);
        Button duplicate = duplicateButton(screen, entry);
        Button copy = copyButton(entry);

        this.fixedButtons = List.of(entry.apiEntry ? duplicate : editButton(entry), enable);
        this.hoverButtons = entry.apiEntry ? List.of(copy) : List.of(copy, duplicate, deleteButton(screen, entry));
    }

    private static Button deleteButton(TooltipListScreen screen, TooltipEntry entry) {
        Minecraft client = Minecraft.getInstance();
        String identifier = entry.getIdentifier();

        return rowButton(GuiIcon.DELETE.text().withStyle(ChatFormatting.RED), "delete_button", button -> {
            int index = CustomTooltipsConfigRegistry.CONFIG.get().entries.indexOf(entry);
            if (index < 0) return;

            //? if >=26.2 {
            /*Screen currentScreen = client.gui.screen();
            client.gui.setScreen(new ConfirmScreen(
            *///?} else {
            Screen currentScreen = client.screen;
            client.setScreen(new ConfirmScreen(
            //?}
                    (confirmed) -> {
                        if (confirmed) {
                            TooltipListChanges.save(config -> {
                                config.entries.remove(index);
                                config.disabled_entries.remove(identifier);
                            });
                            screen.refreshList();
                        }
                        //? if >=26.2 {
                        /*client.gui.setScreen(currentScreen);
                        *///?} else {
                        client.setScreen(currentScreen);
                        //?}
                    },
                    Component.translatable("customtooltips.tooltip_list_widget.delete_confirm.title"),
                    Component.translatable("customtooltips.tooltip_list_widget.delete_confirm.message", index + 1, TargetName.of(entry), EntrySummary.of(entry))
            ));
        });
    }

    private static Button editButton(TooltipEntry entry) {
        Minecraft client = Minecraft.getInstance();
        return EditButtons.requireYacl(rowButton(GuiIcon.EDIT.text(), "edit_button", button -> {
            //? if >=26.2 {
            /*client.gui.setScreen(TooltipEditScreen.edit(client.gui.screen(), entry));
            *///?} else {
            client.setScreen(TooltipEditScreen.edit(client.screen, entry));
            //?}
        }));
    }

    private static Button copyButton(TooltipEntry entry) {
        return rowButton(GuiIcon.COPY.text(), "copy_button", button -> {
            TooltipClipboard.copy(entry);

            TooltipListToasts.showCopiedToast(TargetName.of(entry));
        });
    }

    private static Button duplicateButton(TooltipListScreen screen, TooltipEntry entry) {
        return rowButton(GuiIcon.DUPLICATE.text(), "duplicate_button", button -> {
            TooltipEntry newEntry = entry.copy();

            newEntry.apiEntry = false;
            newEntry.apiId = null;

            int position = EntryOrder.positionBelow(CustomTooltipsConfigRegistry.CONFIG.get().entries, entry);
            if (!TooltipListChanges.save(config -> config.entries.add(position, newEntry))) return;

            TooltipListToasts.showDuplicatedToast(TargetName.of(entry));
            screen.showNewEntry(newEntry);
        });
    }

    private static Button enableButton(TooltipListScreen screen, TooltipEntry entry) {
        String identifier = entry.getIdentifier();
        boolean isDisabled = TooltipRegistry.isDisabled(entry);
        Component icon = isDisabled ? GuiIcon.DISABLED.text().withStyle(ChatFormatting.RED) : GuiIcon.ENABLED.text().withStyle(ChatFormatting.GREEN);

        return rowButton(icon, isDisabled ? "disabled_button" : "enabled_button", button -> {
            TooltipListChanges.save(config -> {
                config.disabled_entries = LegacyApiIds.replaceIn(config.disabled_entries, TooltipRegistry.apiEntries());
                if (isDisabled) config.disabled_entries.remove(identifier);
                else config.disabled_entries.add(identifier);
            });
            screen.refreshList();
        });
    }

    private static Button rowButton(Component icon, String tooltipKey, Button.OnPress onPress) {
        return Button.builder(icon, onPress)
                .size(BUTTON_SIZE, BUTTON_SIZE)
                .tooltip(Tooltip.create(Component.translatable("customtooltips.tooltip_list_widget." + tooltipKey)))
                .build();
    }

    List<Button> buttons() {
        List<Button> leftToRight = new ArrayList<>(this.fixedButtons);
        leftToRight.addAll(this.hoverButtons);
        Collections.reverse(leftToRight);
        return leftToRight;
    }

    //? if >=26.1 {
    /*public void render(GuiGraphicsExtractor context, int right, int y, boolean showsAll, int mouseX, int mouseY, float tickDelta) {
    *///?} else {
    public void render(GuiGraphics context, int right, int y, boolean showsAll, int mouseX, int mouseY, float tickDelta) {
    //?}
        List<Button> buttons = new ArrayList<>(this.fixedButtons);
        buttons.addAll(this.hoverButtons);

        for (int slot = 0; slot < buttons.size(); slot++) {
            Button button = buttons.get(slot);
            button.setX(right - BUTTON_SIZE - slot * BUTTON_STEP - (slot == DELETE_SLOT ? DELETE_GAP : 0));
            button.setY(y);
            if (!showsAll && slot >= this.fixedButtons.size()) continue;
            //? if >=26.1 {
            /*button.extractRenderState(context, mouseX, mouseY, tickDelta);
            *///?} else {
            button.render(context, mouseX, mouseY, tickDelta);
            //?}
        }
    }

    public int width(boolean showsAll) {
        int lastSlot = this.fixedButtons.size() - 1 + (showsAll ? this.hoverButtons.size() : 0);
        return lastSlot * BUTTON_STEP + BUTTON_SIZE + (lastSlot == DELETE_SLOT ? DELETE_GAP : 0);
    }
}
