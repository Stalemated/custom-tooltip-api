# Custom Tooltip API

**Custom Tooltip API** is a client-side Minecraft mod and developer library for item tooltips. Add custom lore, live item data, animated gradients and custom backgrounds.

You don't need to write code: everything can be set up in game or in the config file. Mods that want to add their own tooltips can use the **Developer API**.

***

### Key Features

*   **Icon Alignment:** Align tooltip icons from external resource packs to the start of the line so the position stays consistent!

*   **Advanced Targeting:** Target specific item IDs (`minecraft:diamond_sword`), tag groups (`#c:swords`), entire mod namespaces (`minecraft:*`), Regex patterns (`regex:.*_sword`), rarities (`rarity:epic`, the rarity the tooltip shows, which goes up when the item is enchanted), or every item at once (`*`). Start a target with `!` to match every other item (`!#c:swords`).

*   **Dynamic Placeholders:** Embed real-time item data into your text using variables like `%durability%`, `%max_durability%`, `%weapon_damage%`, or `%enchantments%`. You can also embed keybind hints using the format `<key:key.jump>` -> `[Space]`.

*   **Multi-line Support (Lore):** Add entire paragraphs of lore or skill descriptions.

*   **Visual Effects & Gradients:**

    *   **Rainbow:** Animated rainbow effect.
    *   **Slide Gradient:** Two-color gradients that flow through the text.
    *   **Breathing Gradient:** A smooth pulse between two colors.
    *   **Static Gradient & Solid:** Fixed gradients or traditional solid text.
    *   **Colors:** Hex codes (e.g. `#RRGGBB`), legacy codes (e.g. `&d`) or Minecraft color names (e.g. `blue`).

*   **Custom Backgrounds & Borders:** Solid, Gradient, Texture (Stretch), Texture (Framed / Nine-Slice) or Texture (Repeating) modes, with a separate opacity for the background and the border. Drop any `.png` (with an optional `.mcmeta` for animations) into `config/custom_tooltip_api/backgrounds/`, press F3+T and pick it in the tooltip's options.

*   **Custom Fonts:** Drop any `.ttf` font into `config/custom_tooltip_api/fonts/`, press F3+T and pick it in the tooltip's options.

*   **Compatibility:** Custom backgrounds and borders also apply to **Tierify** tooltips (Fabric 1.20.1), and **Legendary Tooltips** uses the custom border color for its title separator and item model box.

*   **Positioning:** Decide exactly where your text appears:

    *   **Insert (Top):** Right below the item's name.
    *   **Insert (Bottom):** At the very end of all descriptions.
    *   **Prepend:** At the start of a specific line.
    *   **Append:** At the end of a specific line.
    *   **Replace Name:** Swap the item's default name for your custom text.
    *   **Replace Line:** Replace a specific line with your custom text.
    *   **Replace All:** Completely clear the original tooltip and show only yours.

*   **Several Entries per Item:** Every entry that matches an item adds its text, in list order. For the background and the border, the last entry that sets them wins, so an entry further down the list overrides the ones above it.

*   **Visibility Conditions:** Show a tooltip only when an item is Damaged, Enchanted, or Unbreakable. Use **Requires Keybind** mode to hide tooltips until the player holds a configurable key, and **Hide Vanilla Tooltip** to show only your text.

*   **Text Modifiers:** Full support for **Bold**, _Italic_, Underlined, ~~Strikethrough~~, and O̷͍̞͐͑b̷̻̌f̶̯̈u̸̲͗͐s̶̩̬͝c̵͎̊a̸̹̟̎ẗ̴͖̿e̴̟̪͊̈́ď̴̹̪ (obfuscated) text.

***

### In-Game Interface (GUI)

*   Manage all your tooltips from **Mod Menu** (Fabric), the mods list (Forge and NeoForge) or the **Open Config** key, which you can bind in Controls. No need to manually edit files unless you want to. The edit screen and the config button in the mods list need **YACL**; without it, the key still opens the list.

*   Hold `CTRL` in the edit screen for a **Live Preview** of your tooltip.

*   Copy/paste entries to clipboard, reorder, duplicate, enable/disable, and sort by manual order, by name and tag, or with disabled entries first.

***

### For Developers (API)

Mods can add their own tooltips and placeholders from code, including text that changes with the item, like energy or mana. Players see these entries in their tooltip list, where they can disable them or override their background and border.

*   The [README on GitHub](https://github.com/Stalemated/custom-tooltip-api/blob/master/README.md) has a code example.

***

### For Modpack Creators

The mod generates a `custom_tooltip_api/config.json5` file in your `config` folder. You can edit it by hand, but saving from the game rewrites it, so your own comments are lost.

Drop custom backgrounds into `config/custom_tooltip_api/backgrounds/` and custom fonts into `config/custom_tooltip_api/fonts/`. They live in the config folder, so they ship with your modpack, and F3+T loads new or changed files without a restart.

To offer textures from other mods or resource packs in the background list, add their ids or folders to `config/custom_tooltip_api/external_backgrounds.json5`.

***

### Dependencies

**Required:**
*   [S-Lib](https://modrinth.com/project/s-lib)

**Optional:**
*   [YACL](https://modrinth.com/mod/yacl): needed to edit and add tooltips in game

**Fabric only:**
*   [Fabric API](https://modrinth.com/mod/fabric-api) (required)
*   [ModMenu](https://modrinth.com/mod/modmenu) (optional)