package com.stalemated.customtooltips.gui.screen;

import com.stalemated.customtooltips.config.CustomTooltipsConfigRegistry;
import com.stalemated.customtooltips.core.TooltipRegistry;
import com.stalemated.customtooltips.core.sorting.SortMode;
import com.stalemated.customtooltips.gui.EditButtons;
import com.stalemated.customtooltips.gui.GuiIcon;
import com.stalemated.customtooltips.gui.TargetName;
import com.stalemated.customtooltips.gui.TooltipClipboard;
import com.stalemated.customtooltips.gui.TooltipListChanges;
import com.stalemated.customtooltips.gui.TooltipListToasts;
import com.stalemated.customtooltips.gui.widget.TooltipListWidget;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

final class TooltipListControls {

    private static final int BUTTON_SIZE = 20;
    private static final int SPACING = 4;
    private static final int HEADER_Y = 24;
    private static final int MAX_HEADER_BUTTON_WIDTH = 96;
    private static final int MAX_FOOTER_BUTTON_WIDTH = 130;

    private TooltipListControls() {
    }

    static EditBox createSearchBox(TooltipListScreen screen, Font font, String searchText) {
        int left = headerRight(screen.width) - TooltipListWidget.rowWidth(screen.width) + SPACING;
        int right = headerButtonX(screen.width, modEntriesExist() ? 1 : 0) - SPACING;
        Component label = Component.translatable("customtooltips.tooltip_list_screen.search");
        String hint = font.plainSubstrByWidth(label.getString(), right - left - 2 * SPACING);

        EditBox searchBox = new EditBox(font, left, HEADER_Y, right - left, BUTTON_SIZE, label);
        searchBox.setMaxLength(1024);
        searchBox.setValue(searchText);
        showHintWhileEmpty(searchBox, hint);
        searchBox.setResponder(text -> {
            showHintWhileEmpty(searchBox, hint);
            screen.search(text);
        });
        return searchBox;
    }

    private static void showHintWhileEmpty(EditBox searchBox, String hint) {
        searchBox.setSuggestion(searchBox.getValue().isEmpty() ? hint : null);
    }

    static Button createSortButton(TooltipListScreen screen) {
        Button sortButton = headerButton(screen, modEntriesExist() ? 1 : 0, button -> {
            TooltipListChanges.save(config -> config.sort_mode = config.sort_mode.next());

            labelSortButton(button);
            screen.refreshList();
        });
        labelSortButton(sortButton);
        return sortButton;
    }

    private static void labelSortButton(Button button) {
        SortMode mode = CustomTooltipsConfigRegistry.CONFIG.get().sort_mode;
        button.setMessage(Component.translatable("customtooltips.tooltip_list_screen.sort_button", Component.translatable(mode.translationKey())));
        button.setTooltip(Tooltip.create(Component.translatable(mode.translationKey() + ".desc")));
    }

    static Button createModEntriesButton(TooltipListScreen screen) {
        Button modEntriesButton = headerButton(screen, 0, button -> screen.showModEntries(!screen.showsModEntries()));
        modEntriesButton.visible = modEntriesExist();
        labelModEntriesButton(modEntriesButton, screen.showsModEntries());
        return modEntriesButton;
    }

    static void labelModEntriesButton(Button button, boolean showsModEntries) {
        String key = "customtooltips.tooltip_list_screen." + (showsModEntries ? "own_entries_button" : "mod_entries_button");
        button.setMessage(Component.translatable(key, TooltipRegistry.apiEntries().size()));
        button.setTooltip(Tooltip.create(Component.translatable(key + ".desc")));
    }

    private static boolean modEntriesExist() {
        return !TooltipRegistry.apiEntries().isEmpty();
    }

    static List<Button> createFooterButtons(TooltipListScreen screen) {
        int width = Math.min((screen.width - BUTTON_SIZE - 7 * SPACING) / 3, MAX_FOOTER_BUTTON_WIDTH);
        int addX = (screen.width - 3 * width - BUTTON_SIZE - 3 * SPACING) / 2;
        int pasteX = addX + width + SPACING;
        int optionsX = pasteX + BUTTON_SIZE + SPACING;
        int doneX = optionsX + width + SPACING;
        int y = screen.height - 26;

        return List.of(
                EditButtons.requireYacl(Button.builder(Component.translatable("customtooltips.tooltip_list_screen.add_new_tooltip"), button -> {
                    screen.expectNewEntry();
                    openScreen(TooltipEditScreen.add(screen));
                }).bounds(addX, y, width, BUTTON_SIZE).build()),
                Button.builder(GuiIcon.PASTE.text(), button -> paste(screen))
                        .bounds(pasteX, y, BUTTON_SIZE, BUTTON_SIZE)
                        .tooltip(Tooltip.create(Component.translatable("customtooltips.tooltip_list_screen.paste_button")))
                        .build(),
                EditButtons.requireYacl(Button.builder(Component.translatable("customtooltips.tooltip_list_screen.options"),
                                button -> openScreen(OptionsScreen.create(screen)))
                        .bounds(optionsX, y, width, BUTTON_SIZE)
                        .build(), "customtooltips.tooltip_list_screen.options_yacl_missing"),
                Button.builder(Component.translatable("gui.done"), button -> screen.onClose())
                        .bounds(doneX, y, width, BUTTON_SIZE)
                        .build()
        );
    }

    private static void paste(TooltipListScreen screen) {
        TooltipClipboard.paste().ifPresentOrElse(pasted -> {
            if (!TooltipListChanges.save(config -> config.entries.add(pasted))) return;

            screen.showNewEntry(pasted);
            TooltipListToasts.showPastedToast(TargetName.of(pasted));
        }, TooltipListToasts::showNothingToPasteToast);
    }

    private static void openScreen(Screen screen) {
        //? if >=26.2 {
        /*Minecraft.getInstance().gui.setScreen(screen);
        *///?} else {
        Minecraft.getInstance().setScreen(screen);
        //?}
    }

    private static Button headerButton(TooltipListScreen screen, int slot, Button.OnPress onPress) {
        return Button.builder(Component.empty(), onPress)
                .bounds(headerButtonX(screen.width, slot), HEADER_Y, headerButtonWidth(screen.width), BUTTON_SIZE)
                .build();
    }

    private static int headerButtonX(int screenWidth, int slot) {
        int width = headerButtonWidth(screenWidth);
        return headerRight(screenWidth) - width - slot * (width + SPACING);
    }

    private static int headerButtonWidth(int screenWidth) {
        return Math.min(TooltipListWidget.rowWidth(screenWidth) / 4, MAX_HEADER_BUTTON_WIDTH);
    }

    private static int headerRight(int screenWidth) {
        return (screenWidth + TooltipListWidget.rowWidth(screenWidth)) / 2 - 2;
    }
}
