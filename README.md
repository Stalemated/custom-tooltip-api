# Custom Tooltip API

**Custom Tooltip API (CTA)** is a client-side Minecraft mod and developer library for item tooltips. It lets you change how item tooltips look and what they say: lore, live item data, animated gradients, backgrounds, frames, and more. 

You don't need to write any code, everything can be set up in game or in the config file. If you're a mod developer, there's also an [API](#developer-api).

---

## Features

- **Targets:** Pick items by id (`minecraft:diamond_sword`), tag (`#c:swords`), mod (`minecraft:*`), regex (`regex:.*_sword`), or rarity (`rarity:epic`), or use `*` for every item. Start with `!` to match everything else (`!#c:swords`). The rarity is the one the tooltip shows, so it goes up when the item is enchanted.
- **Text:** Write as many lines as you want and choose [where they go](#text-positions).
- **Styles:** Solid colors, gradients that stay still, slide, or breathe, and rainbow. Colors can be hex codes (`#RRGGBB`), legacy codes (`&d`), or names (`blue`). Text can also be **bold**, _italic_, underlined, ~~strikethrough~~, and O̷͍̞͐͑b̷̻̌f̶̯̈u̸̲͗͐s̶̩̬͝c̵͎̊a̸̹̟̎ẗ̴͖̿e̴̟̪͊̈́ď̴̹̪ (obfuscated).
- **Placeholders:** `%durability%`, `%weapon_damage%`, `%enchantments%`, and others get replaced with the item's real values. `<key:key.jump>` shows the key the player has bound, like `[Space]`, and `<translate:your.key>` shows a translation.
- **Backgrounds and Borders:** Solid colors, gradients, or your own images (stretched, framed, or repeated), each with its own opacity. Animated images work too.
- **Frames:** Put your own images on the corners of the tooltip and on the center of its top and bottom edges. [Here's how to make one](#frames).
- **Item Model:** Shows the item spinning in a box next to its name, for equipment, for every item, or only for the ones you choose. Armor can also show the way it looks when you wear it, even if it comes from another mod.
- **Separator, Shadow, and Rarity Border:** A line under the item's name, a shadow behind the tooltip, and a border with the color of the item's rarity.
- **Conditions:** Show a tooltip only if the item is damaged, enchanted, or unbreakable, or only while holding a key (Shift by default). You can also hide all the vanilla text.
- **Icon Alignment:** Keeps the icons from resource packs at the start of the line, so the position stays consistent!

### Text Positions

| Position        | Where the text goes                    |
|-----------------|----------------------------------------|
| Insert (Top)    | Right below the item's name            |
| Insert (Bottom) | At the end of the tooltip              |
| Prepend         | At the start of the line you choose    |
| Append          | At the end of the line you choose      |
| Replace Name    | Instead of the item's name             |
| Replace Line    | Instead of the line you choose         |
| Replace All     | Instead of the entire tooltip          |

---

## In-Game Editor

Open it from Mod Menu (Fabric), from the mods list (Forge and NeoForge), or with the **Open Config** key, which has to be bound in the controls first.

- Hold `Ctrl` while editing to see a live preview of your tooltip
- **Global Options** has the settings that apply to every tooltip: item model, separator, shadow, rarity border, and icon alignment. They're all on by default
- Entries can be moved, sorted, duplicated, disabled, and copied to your clipboard to share them. To move one, drag it by the dots on its left, or type its new position and press Enter
- Type the full id of an item in the search box (`minecraft:diamond_sword`) to see every tooltip that applies to it, in order
- If other mods add tooltips, **From Mods** shows them. You can disable them, or duplicate one to make your own version
- If several entries match the same item, all of their text shows up. For the background, border, frame, and item model, the entry further down the list wins

---

## Compatibility

- **EMI** (1.1.19+), **JEI** (15.8.0.17+ on 1.20.1), and **REI:** Items have the same tooltip there as in your inventory. In EMI, fluids and status effects ([EMIffect](https://modrinth.com/mod/emiffect)) also get the look of the entries that apply to every item.
- **Applied Energistics 2:** Items in terminals and ME Chests have the same tooltip as in your inventory.
- **Mods with their own item screens**, like Modern Industrialization, Chipped, and Patchouli: Their item tooltips get your look too.
- **Tierify** (Fabric 1.20.1): Backgrounds, borders, the item model, the separator, and the shadow also work in its tooltips. Each tier keeps its own frame and colors, even in recipe viewers.
- **Legendary Tooltips**, **Tooltip Overhaul**, **Obscure Tooltips**, and **Simply Tooltips:** These mods have their own look, so CTA doesn't add its item model, separator, frames, shadow, or rarity border to the tooltips they draw. If you turn them off in their config, CTA adds them again.
  - Legendary Tooltips has a switch for each part, so CTA only leaves out the ones that are on. The item model and the separator count as one
  - Legendary Tooltips also uses your border color for its own separator and item model

---

## For Modpack Makers

Everything is inside `config/custom_tooltip_api/`, so it ships with your modpack:

- `config.json5`: Your tooltips and options. You can edit it by hand, but if you save from the game, your comments in the file are lost
- `backgrounds/`: `.png` images, with an optional `.mcmeta` to animate them
- `fonts/`: `.ttf` fonts
- `frames/`: A `.png` and a `.json` for each frame
- `external_backgrounds.json5`: Adds images from other mods or resource packs to the background list. It takes texture ids or entire folders

If you add or change an image or a font, press F3+T to load it without restarting.

### Frames

A frame is a `.png` and a `.json` with the same name. It has up to six pieces: `top_left`, `top`, `top_right`, `bottom_left`, `bottom`, and `bottom_right`. For each one, write which part of the image it uses, in pixels. `x` and `y` are optional and move the piece:

```json
{
  "top_left": { "u": 0, "v": 0, "width": 8, "height": 8, "x": -2, "y": -2 },
  "top": { "u": 8, "v": 0, "width": 48, "height": 8, "y": -5 },
  "top_right": { "u": 56, "v": 0, "width": 8, "height": 8, "x": 2, "y": -2 }
}
```

Put `relic.png` and `relic.json` in the `frames` folder, press F3+T, and pick the frame in the edit screen. In the config file it's `"frame": "custom_tooltip_api:relic"`.

Mods and resource packs can add frames too:

- The `.json` goes in `assets/<namespace>/custom_tooltip_api/frames/`
- The `.png` goes in `assets/<namespace>/textures/gui/tooltip_frames/`. If you want to use an image from another folder, add `"texture": "examplemod:textures/gui/relic_border.png"` to the `.json`

---

## Developer API

Add tooltips and placeholders from code:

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

Give each entry an id with `.id("yourmod:name")`. Players see your entries under **From Mods** in their tooltip list and can disable them, and that choice is saved with the id. Their own entries go after yours, so they can also override your background and border.

Every option is in `TooltipBuilder`.

### Frames, Borders, and the Item Model

Entries don't need text. This one gives all the relics of a mod their own frame, and shows the item model:

```java
CustomTooltipApi.builder("#examplemod:relics")
    .id("examplemod:relic_look")
    .frame("examplemod:relic")
    .itemModel(true)
    .register();
```

If the look depends on the item's data, use the dynamic versions. They run every time the tooltip is drawn, and `null` leaves the frame or the border as it was:

```java
CustomTooltipApi.builder("*")
    .id("examplemod:tier_look")
    .displayCondition(stack -> Tiers.of(stack) != null)
    .dynamicFrame(stack -> Tiers.of(stack).frame())
    .dynamicBorderColors(stack -> Tiers.of(stack).borderColors())
    .register();
```

`dynamicFrame` returns the id of a frame, and `dynamicBorderColors` returns a list with the top and bottom colors.

### Mods That Change the Tooltip's Layout

When the item model or the separator is on, the first component of the tooltip is a `TooltipHeader`. It has the lines of the item's name, and it draws the box and the separator. If your mod wraps, centers, or scrolls the name, change the title and keep the header:

```java
if (components.get(0) instanceof TooltipHeader header) {
    components.set(0, header.withTitle(layOutTitle(header.title())));
}
```

- `title()` has one component for each line of the name, so there can be more than one
- `modelWidth()` is the space the box takes to the left of the name, or 0 if there's no box
- The height of the header already includes the separator

CTA adds the header at the start of `GuiGraphics.renderTooltipInternal` with mixin priority 900, so a mixin with the default priority already gets it.

---

## Building from Source

Building needs JDK 25 and S-Lib in your mavenLocal, or set `slibLocal=false` in `gradle.properties` to pull it from Modrinth's Maven.

If going the first route, publish S-Lib first with `./gradlew publishToMavenLocal` in the [S-Lib repository](https://github.com/Stalemated/s-lib).

Build every version (this takes a while):

```bash
./gradlew build
```

Or only one:

```bash
./gradlew :1.20.1-fabric:build
```

The jars are in `versions/<minecraft>-<loader>/build/libs/`.

---

## Platform Support

| Platform | Minecraft versions      |
|----------|-------------------------|
| Fabric   | 1.20.1, 1.21 and 1.21.1 |
| Forge    | 1.20.1                  |
| NeoForge | 1.21 and 1.21.1         |

---

## Dependencies

- [S-Lib](https://github.com/Stalemated/s-lib) 4.2.0 or newer
- **Optional:** [YACL](https://www.curseforge.com/minecraft/mc-mods/yacl) to add and edit tooltips in game. Without it, you can still see the list and edit the config file

#### Fabric only
- [Fabric API](https://www.curseforge.com/minecraft/mc-mods/fabric-api)
- **Optional:** [Mod Menu](https://www.curseforge.com/minecraft/mc-mods/modmenu) for the config button
