package com.stalemated.customtooltips.gui.widget;

import com.stalemated.customtooltips.config.CustomTooltipsConfigRegistry;
import com.stalemated.customtooltips.TooltipEntry;
import com.stalemated.customtooltips.core.EntryOrder;
import com.stalemated.customtooltips.core.LegacyApiIds;
import com.stalemated.customtooltips.core.TooltipRegistry;
import com.stalemated.customtooltips.gui.screen.TooltipEditScreen;
import com.stalemated.customtooltips.gui.screen.TooltipListScreen;
import com.stalemated.customtooltips.gui.EditButtons;
import com.stalemated.customtooltips.gui.GuiIcon;
import com.stalemated.customtooltips.gui.TargetName;
import com.stalemated.customtooltips.gui.TooltipClipboard;
import com.stalemated.customtooltips.gui.TooltipListChanges;
import com.stalemated.customtooltips.gui.TooltipListToasts;
import java.util.ArrayList;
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
//? if >=1.21.9 {
/*import net.minecraft.client.input.MouseButtonEvent;
*///?}

public class RowActionsWidget {
    private final List<Button> visibleButtons;

    private final int BUTTON_STEP = 24;

    public RowActionsWidget(TooltipListScreen screen, TooltipEntry entry) {
        Minecraft client = Minecraft.getInstance();
        String identifier = entry.getIdentifier();
        boolean isDisabled = TooltipRegistry.isDisabled(entry);

        List<Button> buttons = new ArrayList<>();
        buttons.add(Button.builder(GuiIcon.DELETE.text().withStyle(ChatFormatting.RED), button -> {
            //? if >=26.2 {
            /*Screen currentScreen = client.gui.screen();
            client.gui.setScreen(new ConfirmScreen(
            *///?} else {
            Screen currentScreen = client.screen;
            client.setScreen(new ConfirmScreen(
            //?}
                    (confirmed) -> {
                        int index = CustomTooltipsConfigRegistry.CONFIG.get().entries.indexOf(entry);
                        if (confirmed && index >= 0) {
                            TooltipListChanges.save(config -> {
                                config.entries.remove(index);
                                if (isDisabled) config.disabled_entries.remove(identifier);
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
                    Component.translatable("customtooltips.tooltip_list_widget.delete_confirm.message", TargetName.of(entry))
            ));
        })
                .tooltip(Tooltip.create(Component.translatable("customtooltips.tooltip_list_widget.delete_button")))
                .build());

        //? if >=26.2 {
        /*buttons.add(EditButtons.requireYacl(Button.builder(GuiIcon.EDIT.text(), btn -> client.gui.setScreen(TooltipEditScreen.edit(client.gui.screen(), entry)))
        *///?} else {
        buttons.add(EditButtons.requireYacl(Button.builder(GuiIcon.EDIT.text(), btn -> client.setScreen(TooltipEditScreen.edit(client.screen, entry)))
        //?}
                .tooltip(Tooltip.create(Component.translatable("customtooltips.tooltip_list_widget.edit_button")))
                .build()));

        List<Button> apiButtons = new ArrayList<>();
        apiButtons.add(Button.builder(GuiIcon.COPY.text(), btn -> {
            TooltipClipboard.copy(entry);

            TooltipListToasts.showCopiedToast(TargetName.of(entry));
        })
                .tooltip(Tooltip.create(Component.translatable("customtooltips.tooltip_list_widget.copy_button")))
                .build());

        apiButtons.add(Button.builder(GuiIcon.DUPLICATE.text(), btn -> {
            TooltipEntry newEntry = entry.copy();

            newEntry.apiEntry = false;
            newEntry.apiId = null;

            int position = EntryOrder.positionBelow(CustomTooltipsConfigRegistry.CONFIG.get().entries, entry);
            if (!TooltipListChanges.save(config -> config.entries.add(position, newEntry))) return;

            TooltipListToasts.showDuplicatedToast(TargetName.of(entry));
            screen.showNewEntry(newEntry);
        })
                .tooltip(Tooltip.create(Component.translatable("customtooltips.tooltip_list_widget.duplicate_button")))
                .build());

        apiButtons.add(Button.builder(getDisabledEntryIcon(isDisabled), btn -> {
            TooltipListChanges.save(config -> {
                config.disabled_entries = LegacyApiIds.replaceIn(config.disabled_entries, TooltipRegistry.apiEntries());
                if (isDisabled) config.disabled_entries.remove(identifier);
                else config.disabled_entries.add(identifier);
            });
            screen.refreshList();
        })
                .tooltip(getDisabledEntryTooltip(isDisabled))
                .build());

        buttons.addAll(apiButtons);
        this.visibleButtons = entry.apiEntry ? apiButtons : buttons;
    }

    //? if >=26.1 {
    /*public void render(GuiGraphicsExtractor context, int x, int y, int entryWidth, int mouseX, int mouseY, float tickDelta) {
    *///?} else {
    public void render(GuiGraphics context, int x, int y, int entryWidth, int mouseX, int mouseY, float tickDelta) {
    //?}
        int currentX = x + entryWidth;

        for (Button button : visibleButtons) {
            currentX -= BUTTON_STEP;
            button.setX(currentX);
            button.setY(y);
            button.setWidth(20);
            //? if >=26.1 {
            /*button.extractRenderState(context, mouseX, mouseY, tickDelta);
            *///?} else {
            button.render(context, mouseX, mouseY, tickDelta);
            //?}
        }
    }

    //? if >=1.21.9 {
    /*public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        for (Button btn : visibleButtons) {
            if (btn.mouseClicked(event, doubleClick)) return true;
        }
        return false;
    }
    *///?} else {
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        for (Button btn : visibleButtons) {
            if (btn.mouseClicked(mouseX, mouseY, button)) return true;
        }
        return false;
    }
    //?}

    public int getWidth() {
        return visibleButtons.size() * (BUTTON_STEP - 1);
    }

    private Component getDisabledEntryIcon(boolean isDisabled) {
        return isDisabled ? GuiIcon.DISABLED.text().withStyle(ChatFormatting.RED) : GuiIcon.ENABLED.text().withStyle(ChatFormatting.GREEN);
    }

    private Tooltip getDisabledEntryTooltip(boolean isDisabled) {
        return Tooltip.create(Component.translatable(isDisabled ? "customtooltips.tooltip_list_widget.disabled_button" : "customtooltips.tooltip_list_widget.enabled_button"));
    }
}