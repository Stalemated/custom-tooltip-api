package com.stalemated.customtooltips.config;

import com.stalemated.customtooltips.TooltipEntry;
import com.stalemated.customtooltips.core.header.ItemModelMode;
import com.stalemated.customtooltips.core.sorting.SortMode;
import com.stalemated.lib.config.annotation.Comment;
import com.stalemated.lib.config.annotation.ItemDropdown;
import com.stalemated.lib.config.annotation.Nest;
import com.stalemated.lib.config.annotation.RangeInt;

import java.util.ArrayList;
import java.util.List;

public class TooltipConfig {

    @Comment("Aligns icons from resource packs at the start of the line so they stay aligned.")
    public boolean align_attribute_icons = false;

    @Comment("Draws a line under the item's name, in the color of the tooltip's border.")
    public boolean title_separator = false;

    @Comment("Shows the item in a box to the left of its name. Accepts: OFF, EQUIPMENT (armor, elytra, shields, weapons and tools), ALL")
    public ItemModelMode item_model = ItemModelMode.OFF;

    @Comment("Items (minecraft:clock) and tags (#minecraft:boats) that show the box whatever 'item_model' says. With ! in front (!minecraft:bow) they hide it. If several match an item, the last one decides. The 'item_model' of an entry goes over this list.")
    @ItemDropdown
    public List<String> item_model_targets = new ArrayList<>();

    @Comment("Shows armor in the box as it looks when worn, instead of its icon. Armor that cannot be drawn keeps its icon.")
    public boolean item_model_worn_armor = false;

    @Comment("Degrees per second that the item in the box turns. 0 keeps it still.")
    @RangeInt(min = 0, max = 360)
    public int item_model_rotation_speed = 45;

    @Comment("Draws a shadow to the right of item tooltips and below them.")
    public boolean tooltip_shadow = false;

    @Comment("Gives the tooltip's border the color of the item's rarity, unless an entry sets the border. Common items keep the border they have.")
    public boolean rarity_border = false;

    @Comment("Enables double click to select text in textboxes throughout the entire game.")
    public boolean enable_double_click_selection = true;

    @Comment("Tooltip sorting mode in the config menu. Accepts: MANUAL_ORDER, NAME_AND_TAG, DISABLED_FIRST")
    public SortMode sort_mode = SortMode.MANUAL_ORDER;

    @Comment("List of unique IDs that are disabled from showing.")
    public List<String> disabled_entries = new ArrayList<>();

    @Comment("""
            Custom Tooltip API Config
            'target': Accepts tags (e.g. #c:swords) or item ids (e.g. minecraft:diamond_sword).
            'text': Accepts multiple lines of text, each one limited by quotes and separated by a comma.
            'style': Animation type. Accepts: SOLID, STATIC_GRADIENT, SLIDE_GRADIENT, BREATHING_GRADIENT, RAINBOW.
            'colors': Accepted values are: Color hex codes or Minecraft formatting colors. Up to 2 colors.
            'bold': If the displayed text should be bold. Accepts true / false.
            'italic': If the displayed text should be italic. Accepts true / false.
            'underlined': If the displayed text should be underlined. Accepts true / false.
            'strikethrough': If the displayed text should be strikethrough. Accepts true / false.
            'obfuscated': If the displayed text should be obfuscated. Accepts true / false.
            'require_keybind': If the tooltip requires pressing the shift key to display. Accepts true / false.
            'empty_line_before': Adds an empty line before the tooltip. Accepts true / false.
            'position': Accepts: TOP (Under the item's name) or BOTTOM (Bottom of the tooltip).
            'line_offset': Offsets which line the tooltip is gonna show up on. Accepts integers.
            'animation_offset': Animation animation_offset that desynchronizes different animations. Accepts integers.
            'tickrate': Accepts positive integers. Cycle duration of the animation. 100 is normal speed, 50 is fast, 200 is slow.
            """)
    @Nest
    public List<TooltipEntry> entries = new ArrayList<>();
}