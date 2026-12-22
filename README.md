# Custom Tooltip API

**Custom Tooltip API** is a client-side Minecraft mod and developer library for item tooltips. Add custom lore, live item data, animated gradients, and custom backgrounds.

You don't need to write code: everything can be set up in game or in the config file. Mods that want to add their own tooltips can use the **Developer API**.

***

## Features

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

*   **Custom Backgrounds & Borders:** Solid, Gradient, Texture (Stretch), Texture (Framed / Nine-Slice) or Texture (Repeating) modes, with a separate opacity for the background and the border. Drop any `.png` (with an optional `.mcmeta` for animations) into `config/custom_tooltip_api/backgrounds/`, press F3+T, and pick it in the tooltip's options.

*   **Custom Fonts:** Drop any `.ttf` font into `config/custom_tooltip_api/fonts/`, press F3+T, and pick it in the tooltip's options.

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

## In-Game Interface (GUI)

*   Manage all your tooltips from **Mod Menu** (Fabric), the mods list (Forge and NeoForge) or the **Open Config** key, which you can bind in Controls. No need to manually edit files unless you want to. The edit screen and the config button in the mods list need **YACL**; without it, the key still opens the list.

*   Hold `CTRL` in the edit screen for a **Live Preview** of your tooltip.

*   Copy/paste entries to clipboard, reorder, duplicate, enable/disable, and sort by manual order, by name and tag, or with disabled entries first.

***

## For Modpack Creators

The mod generates a `custom_tooltip_api/config.json5` file in your `config` folder. You can edit it by hand, but saving from the game rewrites it, so your own comments are lost.

Drop custom backgrounds into `config/custom_tooltip_api/backgrounds/` and custom fonts into `config/custom_tooltip_api/fonts/`. They live in the config folder, so they ship with your modpack, and F3+T loads new or changed files without a restart.

To offer textures from other mods or resource packs in the background list, add their ids or folders to `config/custom_tooltip_api/external_backgrounds.json5`.

---

## Developer API

Register tooltips and custom placeholders from code using the fluent Builder API:

```java
// Dynamic tooltip that reads live NBT/state every frame
CustomTooltipApi.builder("minecraft:diamond_sword")
    .id("examplemod:sword_durability")
    .style(TooltipStyle.BREATHING_GRADIENT)
    .colors("0x00FF00", "red")
    .bold(true)
    .position(TooltipPosition.TOP)
    .tickrate(35)
    .requireKeybind(true)
    .dynamicText(stack -> {
        int remaining = stack.getMaxDamage() - stack.getDamageValue();
        return List.of("Durability: " + remaining);
    })
    .register();

// Register a custom placeholder usable in any tooltip text
CustomTooltipApi.registerPlaceholder("mana", stack -> getManaAmount(stack));
```

API entries show up in the player's tooltip list, where they can be disabled. They apply before the player's own entries, so a player can override their background and border. Give each entry an id with `.id("yourmod:name")`: the player's choice to disable it is saved under that id. The builder's javadoc lists every option.

---

## Building from Source

Starting from v4.0.0, CTA depends on **S-Lib**, which must be published to your local Maven repository before compiling.

#### 1. Clone and Publish S-Lib
```bash
git clone https://github.com/Stalemated/s-lib.git
cd s-lib
# Publish to maven local
gradlew.bat publishToMavenLocal # (Windows)
./gradlew publishToMavenLocal   # (Linux/macOS)
cd ..
```

#### 2. Clone CTA and Build
```bash
git clone https://github.com/Stalemated/custom-tooltip-api.git
cd custom-tooltip-api
# Build the mod
gradlew.bat build # (Windows)
./gradlew build   # (Linux/macOS)
```

The project builds every supported version with Stonecutter, which takes a while. To build a single one, name it: `./gradlew :1.20.1-fabric:build`. Output jars are in `versions/<minecraft>-<loader>/build/libs/`.

---

## Platform Support

| Platform | Minecraft versions      |
|----------|-------------------------|
| Fabric   | 1.20.1, 1.21 and 1.21.1 |
| Forge    | 1.20.1                  |
| NeoForge | 1.21 and 1.21.1         |

---

## Dependencies

- [S-Lib](https://github.com/Stalemated/s-lib) (required)
- [YACL](https://www.curseforge.com/minecraft/mc-mods/yacl) (optional, needed to edit and add tooltips in game)
#### Fabric only
- [Fabric API](https://www.curseforge.com/minecraft/mc-mods/fabric-api) (required)
- [ModMenu](https://www.curseforge.com/minecraft/mc-mods/modmenu) (optional)
