# Custom Tooltip API

**Custom Tooltip API (CTA)** lets you change how item tooltips look and what they say: lore, live item data, animated gradients, backgrounds, frames, and more. It's client side only.

You don't need to write any code, everything can be set up in game or in the config file. If you're a mod developer, there's also an API.

## Features

- **Targets:** Pick items by id (`minecraft:diamond_sword`), tag (`#c:swords`), mod (`minecraft:*`), regex (`regex:.*_sword`), or rarity (`rarity:epic`), or use `*` for every item. Start with `!` to match everything else (`!#c:swords`).
- **Text:** Write as many lines as you want, and put them at the top or the bottom of the tooltip, at the start or the end of a line, or in place of one. You can also replace the item's name or the entire tooltip.
- **Styles:** Solid colors, gradients that stay still, slide, or breathe, and rainbow. Colors can be hex codes (`#RRGGBB`), legacy codes (`&d`), or names (`blue`). Text can also be **bold**, _italic_, underlined, ~~strikethrough~~, and O̷͍̞͐͑b̷̻̌f̶̯̈u̸̲͗͐s̶̩̬͝c̵͎̊a̸̹̟̎ẗ̴͖̿e̴̟̪͊̈́ď̴̹̪ (obfuscated).
- **Placeholders:** `%durability%`, `%weapon_damage%`, `%enchantments%`, and others get replaced with the item's real values. `<key:key.jump>` shows the key the player has bound, like `[Space]`.
- **Backgrounds and Borders:** Solid colors, gradients, or your own images (stretched, framed, or repeated), each with its own opacity. Animated images work too.
- **Frames:** Put your own images on the corners of the tooltip and on the center of its top and bottom edges.
- **Item Model:** Shows the item spinning in a box next to its name, for equipment, for every item, or only for the ones you choose. Armor can also show the way it looks when you wear it, even if it comes from another mod.
- **Separator, Shadow, and Rarity Border:** A line under the item's name, a shadow behind the tooltip, and a border with the color of the item's rarity.
- **Conditions:** Show a tooltip only if the item is damaged, enchanted, or unbreakable, or only while holding a key (Shift by default). You can also hide all the vanilla text.
- **Icon Alignment:** Keeps the icons from resource packs at the start of the line, so the position stays consistent!

## In-Game Editor

Open it from Mod Menu (Fabric), from the mods list (Forge and NeoForge), or with the **Open Config** key, which has to be bound in the controls first.

- Hold `Ctrl` while editing to see a live preview of your tooltip
- **Global Options** has the settings that apply to every tooltip: item model, separator, shadow, rarity border, and icon alignment. They're all on by default
- Entries can be moved, sorted, duplicated, disabled, and copied to your clipboard to share them. To move one, drag it by the dots on its left, or type its new position and press Enter
- Type the full id of an item in the search box (`minecraft:diamond_sword`) to see every tooltip that applies to it, in order
- If other mods add tooltips, **From Mods** shows them. You can disable them, or duplicate one to make your own version
- If several entries match the same item, all of their text shows up. For the background, border, frame, and item model, the entry further down the list wins

## Compatibility

- **EMI** (1.1.19+), **JEI** (15.8.0.17+ on 1.20.1), and **REI:** Items have the same tooltip there as in your inventory. In EMI, fluids and status effects ([EMIffect](https://modrinth.com/mod/emiffect)) also get the look of the entries that apply to every item.
- **Applied Energistics 2:** Items in terminals and ME Chests have the same tooltip as in your inventory.
- **Mods with their own item screens**, like Modern Industrialization, Chipped, and Patchouli: Their item tooltips get your look too.
- **Tierify** (Fabric 1.20.1): Backgrounds, borders, the item model, the separator, and the shadow also work in its tooltips. Each tier keeps its own frame and colors, even in recipe viewers.
- **Legendary Tooltips**, **Tooltip Overhaul**, **Obscure Tooltips**, and **Simply Tooltips:** These mods have their own look, so CTA doesn't add its item model, separator, frames, shadow, or rarity border to the tooltips they draw. If you turn them off in their config, CTA adds them again.

## For Modpack Makers

Everything is inside `config/custom_tooltip_api/`, so it ships with your modpack:

- `config.json5`: Your tooltips and options. You can edit it by hand, but if you save from the game, your comments in the file are lost
- `backgrounds/`: `.png` images, with an optional `.mcmeta` to animate them
- `fonts/`: `.ttf` fonts
- `frames/`: A `.png` and a `.json` for each frame. [Here's how to make one](https://github.com/Stalemated/custom-tooltip-api/blob/HEAD/README.md#frames)
- `external_backgrounds.json5`: Adds images from other mods or resource packs to the background list

If you add or change an image or a font, press F3+T to load it without restarting.

## For Mod Developers

You can add tooltips and placeholders from code, with text and looks that change with each item (energy, mana, tiers...). Players see your tooltips under **From Mods** in their list, where they can disable them or override how they look. The [README on GitHub](https://github.com/Stalemated/custom-tooltip-api/blob/HEAD/README.md) has code examples.

## Dependencies

- [S-Lib](https://modrinth.com/mod/s-lib) 4.2.0 or newer
- Fabric only: [Fabric API](https://modrinth.com/mod/fabric-api)
- **Optional:** [YACL](https://modrinth.com/mod/yacl) to add and edit tooltips in game. Without it, you can still see the list and edit the config file
- **Optional, Fabric only:** [Mod Menu](https://modrinth.com/mod/modmenu) for the config button
