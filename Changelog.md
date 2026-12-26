# Changelog

## 6.1.0

**CTA now needs S-Lib 4.2.0 or later. If you use Smart Tooltip Scroll, update it to 3.1.0: older versions can't wrap or scroll long names next to the item model.**

### Additions

#### Global Options, all on by default, also when you update:
- Item Model: shows a rotating model of the item next to its name, for equipment, every item, or the ones you choose. Entries can also show or hide it
- Worn Armor: the model shows armor as worn instead of its icon, including armor from other mods
- Title Separator: a line under the item's name
- Shadow
- Rarity Border: colors the border by rarity, unless an entry sets its own

#### For entries:
- Frames: your own images on the corners, top and bottom of the tooltip. They go in `config/custom_tooltip_api/frames/`, and the README on GitHub explains how to make them
- Rarity targets, like `rarity:epic` or `!rarity:common`

#### Compatibility:
- EMI (1.1.19 or newer), JEI (15.8.0.17 or newer on 1.20.1) and REI. In EMI, also fluids and EMIffect's status effects
- Tierify: items with a tier keep its frame and colors
- Applied Energistics 2 terminals and ME Chests
- Mods with their own item screens, like Modern Industrialization, Chipped, Patchouli, and the radial menus of Traveler's Tool Belt and Traveler's Backpack
- Legendary Tooltips, Tooltip Overhaul, Obscure Tooltips and Simply Tooltips keep their own look

### Changes

- Entries are moved by dragging them, typing their position, or with Shift + Up or Down. The arrow buttons were removed
- Each row shows the position, text and changes of its entry, with a red warning if the target is invalid
- Searching an item id, like `minecraft:diamond_sword`, lists every entry that applies to it
- Copy, duplicate and delete only show on the hovered row
- The list keeps its place after editing, and highlights new entries. Duplicates go under the original
- "From Mods" replaces the code icon and lists the entries of other mods
- "Align Icons", "Double Click to select text" and the keybind reminder were moved to Global Options. "Align Icons" is on by default in new configs
- The tabs of the edit screen are now "Target & Text" and "Look"
- New entries start without text instead of "Default Text"

### Fixes

- The list showing up empty when searching while scrolled down
- Long searches being cut to 32 characters after editing an entry

### API

- `frame`, `itemModel`, `dynamicFrame` and `dynamicBorderColors` in `TooltipBuilder`
- `TooltipHeader`, for mods that wrap, center or scroll the item's name
- `getIdentifier()` and `legacyApiIdentifier()` in `TooltipEntry` have the same name in every version. They were `getResourceLocation()` and `legacyApiResourceLocation()` on Forge 1.20.1 and on 1.21.1

## 6.0.0

**CTA now needs S-Lib 4.1.0 or later.**

### Breaking changes

- Background and border opacity now go from 0 to 1 and scale the alpha of their colors or texture
- Saved opacities are not converted, so custom ones load as 1 and need to be set again
- Textures draw at full opacity by default, instead of 94%

### Additions

- Backgrounds and fonts from the config folder load without enabling a resource pack, and F3+T reloads them without restarting
- Options that don't apply to the chosen style, position or background type are grayed out
- API entries can show their own id in the tooltip list, and the search finds it

### Changes

- When several entries change the same item, the one further down the list wins for background and border, and your entries win over API ones
- Entries that only add text no longer block the background of other entries
- The "Creation Date" sort is now called "Manual order"
- Lines added at the top of the tooltip and changes to the item name follow the list order
- With Require Keybind, Hide Vanilla Tooltip only hides the vanilla lines while the key is held
- On Forge, a custom background replaces the vanilla one instead of being drawn under it
- Solid backgrounds use the top color for the whole background
- `&&` writes a literal `&`
- The old `Custom Tooltip API - Resources` resource pack is no longer used and can be deleted
- Clearer option descriptions in English, Spanish, and German
- YACL is marked as incompatible under 3.6.6 on 1.20.1 and under 3.8.0 on 1.21 and 1.21.1

### Fixes

#### Fixed crashes:
- Pressing Edit or Add New without YACL, which are now grayed out
- The tooltip list failing to save the config
- Drawing pasted entries with a missing style or colors
- Invalid background texture ids
- Mods that build tooltips in the background, such as EMI's search

#### Fixed:
- Custom backgrounds making distant blocks look noisy
- Changed or deleted background and font files not updating, and `.PNG` or `.TTF` files not loading
- The thin lines around the background looking different on each loader and with Tierify
- One-line tooltips on Forge having a background taller than their border
- Icon alignment giving the same color to two lines with the same text
- Placeholders from other mods showing the same value on every item
- `<key:...>` showing the old key after rebinding it
- API entries losing their disabled state when their mod changes the text
- Untranslated text in the tooltip list, the delete dialog, and the toasts
- Duplicated API entries keeping the dynamic text and conditions of the original until a restart
- Rows of API entries in the list leaving space for buttons they don't have

### API

- `backgroundOpacity` and `borderOpacity` take a float from 0 to 1
- `colors`, `borderColors` and `backgroundColors` throw on colors they can't read, and read 8-digit hex as `AARRGGBB`
- `style`, `position`, `backgroundType`, `backgroundTexture` and `font` throw on `null`
- `registerPlaceholder` only accepts keys made of letters and underscores
- `TooltipBuilder.id("modid:name")` gives an entry its own id, and entries without one log a warning
- `TooltipEntry.getLineOffset`, `hasCustomBorder` and `initCaches` were removed
- The `custom_tooltip_api-common` artifact is gone: use the `-fabric`, `-forge` or `-neoforge` one

## 5.2.1+1.20.1

### Fix
- Fixed custom tooltip backgrounds and borders not rendering when registered via API.

## 5.2.0+1.20.1

### General Changes
- Updated the mod to work with S-Lib 3.0.0
- Updated the API to support the native TextColor class as well as Java's Color class on top of String for tooltip text color, border color and background color

## 5.1.1+1.20.1

### Fixes
- Fixed a crash due to ConcurrentModificationException by making the tooltip entries thread-safe

### Other changes
- Updated S-Lib dependency to 2.1.1, fixing another race condition in Forge

## 5.1.0+1.20.1

### New feature
- Added a new method to TooltipBuilder that allows for a Predicate function to set conditions for tooltip display for developers

### Other changes
- Updated S-Lib dependency to 2.0.0, making config registration be more unified

## 5.0.2+1.20.1

### New Features
- Added a new slider in the background editing screen that allows backgrounds to be scaled in 5% intervals. This only applies to the Texture (Framed) and Texture (Repeating) background types.

## 5.0.1+1.20.1

### New Features
- Added an automatic fallback rendering pipeline for background textures. CTA can now render external GUI textures directly using raw texture identifiers, even if they aren't stitched into Minecraft's block atlas or if the autogenerated resource pack is disabled.
- Added seamless color integration with **Legendary Tooltips**. Custom top border colors defined in CTA now automatically synchronize with Legendary Tooltips' item title separator and 3D item model box.
- Updated localization files for all supported languages.

### Dependencies & Technical Updates
- Updated **S-Lib** dependency to `1.0.5`

## 5.0.0+1.20.1

**This release introduces native dynamic translation support and a major structural refactoring of the API.**

### BREAKING: API CHANGES
- Moved `TooltipStyle`, `TooltipPosition` and`TooltipBuilder` to the public `com.stalemated.customtooltips.api` package to greatly improve Developer Experience and decouple internal code.
- If your mod uses Custom Tooltip API, you must update your imports and use `CustomTooltipApi.builder(target)` instead of `TooltipEntry.builder(target)`.

### New Features
- Added native Translation Key support! You can now use the `<translate:your.translation.key>` block directly inside your custom text.
- Tooltips using translation keys will bypass the static cache and evaluate dynamically, meaning the text will instantly update if the player changes their language in the Minecraft settings menu.
- Added full support for **Animated Tooltip Backgrounds**! You can now place `.png.mcmeta` files alongside your custom backgrounds in the `backgrounds` folder, and they will be displayed as native animated textures.
- Added a new configuration file `external_backgrounds.json5`. This allows users to cleanly add external textures (or scan entire folders) from other mods or resource packs directly into the GUI dropdown.

### Developer API
- Completely redesigned tooltip creation logic. Developers must now interact purely with `CustomTooltipApi` to build tooltips.
- Added a new helper method `CustomTooltipApi.translate(String key)` to easily inject translation blocks into your dynamic tooltips via code.

### Fixes & Optimizations
- Optimized resource pack generation: Custom textures and fonts are no longer aggressively rewritten to disk on every startup if they already exist, significantly reducing I/O operations
- Cleaned up internal background rendering code

## 4.0.1+1.20.1

### New Features
- Added a new background render strategy: Repeating
  - This mode allows you to set a custom background image, and it will infinitely repeat inside the tooltip bounds

### Fixes
- Fixed hard crash on Forge due to a mixin error

## 4.0.0

**This release marks a massive structural refactoring, splitting features into multiple mods and introducing S-Lib as a dependency!**

### Changes
- Decoupled and removed all tooltip scrolling and resizing logic, moving it to a brand-new standalone mod: **Smart Tooltip Scroll**.
- **Custom Tooltip API** now requires the **S-Lib** shared library dependency.

### Fixes
- Resolved crashes that occurred when using `InsertStrategy` and `ReplaceAllStrategy`.
- Fixed Tierify compatibility issues, resolving a bug where custom backgrounds and borders would fail to render.

## 3.3.0

**This release includes resizable and scrollable tooltips!**

### New Features
- Tooltips can now be resized to a percentage of the screen (max height and width percentage can be customized)
- Tooltips that are too long to be displayed on the screen become scrollable: use your mouse wheel to scroll through them
- There's now a new config screen accessible through the main menu by clicking the `Scroll & Custom Tooltip Dimensions` button! (Resize arrows icon)

### Technical Fixes
- Removed the unused CustomTooltipApitest class from the final jar file

## 3.2.0
**This release brings full compatibility with both 1.20.1 Fabric and Forge, 1.21 Fabric and NeoForge as well as Spanish translations!**

### New Features
- Added Spanish translations

### Technical Features
- Migrated project to an Architectury project (without using the Architectury API dependency)
- Added support for Forge 1.20.1
- Added support for Fabric, NeoForge 1.21.1

## 3.1.0
**This release brings new tools that allow to set custom colored backgrounds and borders, as well as background texture support.**

### New Features
- Tooltip background color and opacity can now be customized
- 4 new config modes for backgrounds were added:
  - Solid (default): Single static color
  - Gradient: Fixed gradient between two colors.
  - Texture (Stretch): Stretches the entire image to fit the tooltip. Best for seamless patterns, noisy backgrounds, or large abstract images.
  - Texture (Framed): Uses smart scaling (Nine-Slice). Corners and borders keep their original thickness while the center stretches. Best for RPG frames, custom UI boxes, or drawn borders.
- Tooltip border color and opacity can now be customized
- Separated the Tooltip Edit menu into 2 categories to better organize the menu:
  - Tooltip Edit category
  - Tooltip Background category

### Fixes
- Fixed the color picker not displaying the correct color when clicking on undo or reset value
- Added a translation key that was previously missing for the Hold Key in the Keybinds config
- Added better color validation in the tooltip edit menu, fixes some bugs related to invalid colors
- General code cleanup

## 3.0.0
**This release contains tons of new features and lots of changes to the Config menu, the Tooltip edit menu as well as the Developer API.**

### New Features
- Dropped Necronomicon API as a dependency, gradients are now managed without any extra dependency.

- Added a real-time tooltip preview in the Edit Screen. Hold `CTRL` to display it.

- Tooltips can now display real-time data using placeholders. Default placeholders were added like `%durability%`, `%weapon_damage%`, `%enchantments%` and more. They can also embed keybinds using the format: `<key:translation.key>` (e.g. `<key.key.jump>` -> `[Space]`)

- The target field now accepts Namespaces (`minecraft:*`), Regex (`regex:.*_sword`), and a global wildcard (`*`) to target all items at once. The Target field now autocompletes namespaces by default, followed by items from that namespace.

- Custom fonts can now be used for specific tooltips. Place your custom font in the `config/custom-tooltip-api/fonts/` folder and enable the dynamically generated Resource Pack to enable custom fonts.

- Added a "Hide Vanilla Tooltip" option to completely erase an item's default stats and lore, giving you a blank canvas.

- Added toggles to show tooltips *only* if the item is Damaged, Enchanted, or Unbreakable.

- "Require Shift" is now "Require Keybind". The key can be changed in Minecraft's keybinds menu.

- Added a feature to reverse the animation of a gradient.

### Fixes
- Fixed an issue where after creating a new tooltip and the player saving it many times, it created new entries instead of updating the newly created one

- API entries now get called before the config entries, this fixes a bug where a "needs shift" tooltip still showed api tooltips that did not need the hold key.

### UX / UI
- Completely changed the Tooltip list screen from clunky buttons to small, stylish buttons with custom icons and clear tooltips that show what the buttons do.
  - Added a button to change tooltip ordering in the tooltip list screen (creation date, alphabetically or disabled entries first)
  - Added a button to copy entries to and paste entries from the clipboard.
  - Added a button to enable or disable specific entries.
  - Added a button to show API entries, with the ability to copy, duplicate or enable/disable them.
  - Added buttons to manually sort entries (only available in the Creation Date ordering setting)

- Replaced standard text boxes in some of the options with dropdowns and sliders for targets, fonts, styles, etc.

- The color input now supports hex codes, legacy formatting codes (e.g., `&c`), and Minecraft colors. This allows for the removal of 2 extra text boxes from the config screen.

- The animation tickrate is now calculated using more intuitive values (100 is the default speed, closer to 1 is faster, and vice versa)

### Developer API
- Completely rewrote tooltip creation. Developers can now use `TooltipEntry.builder("id").(...).register();`.

- Added `.dynamicText(stack -> ...)` to the builder, allowing developers to inject real-time text that changes every frame (like energy, mana, or any custom NBT).

- Developers can now register their own variables using `CustomTooltipApi.registerPlaceholder("%mana%", stack -> ...);`.

- Heavily added Javadoc documentation to all relevant methods a developer may call when registering tooltips.

## 2.0.0
**Big update, especially for the config screen!
This completely removes Cloth Config as dependency in favor of YACL (Yet Another Config Lib) and implements a lot of QOL fixes.**

### BREAKING: YOUR OLD CONFIG WILL NOT WORK ANYMORE!!!

### Changes:
- Added YACL as the config manager and completely rewrote the tooltip config screen, as Cloth Config will no longer be used
- The config changed location, from `/config/custom_tooltips.json5`
  to `/config/custom_tooltip_api/config.json5`
- The `&` character can be used in the custom text field to allow for advanced formatting with legacy color codes (only with Solid style)
- Added better descriptions for several entries and added some color to them
- Implemented a keybind to open the config (unbound by default)
    - A toast pops up in the mod's config to show the player a config key exists (shows only once per session, and only if the key is unbound)
- Added a search bar to the Tooltip List screen
- Added a small horizontal text scrolling feature for item ids/tags that are too long to be displayed in the config menu
- Added a Double click to select all text in a textbox feature, can be toggled on/off in the config
- Added a proper custom text list that can be reordered instead of the old one
- Added 4 color pickers, 2 visual and 2 advanced: visual ones use a visual color picker, while advanced uses the old logic of either legacy codes, minecraft color names, and hex codes, this overrides the visual picker
- Changed default primary color from gray to `#FFFFFF` (white)
- Loosened structure of color hex codes, now accepts prefixes (`0x`, `0X`, `x`, `X`, `#` and none)

### Fixes:
- The config gets automatically regenerated in case the json5 file exists but is of length 0 (nothing inside of it)
- The mod automatically handles an edge case where users may have malformed the json5 file (removing a bracket for example) by making a config backup in `/config/custom_tooltip_api/config_backup.json5`

## 1.2.2

### Additions:

- Added compatibility with Eldritch End's icons
- Removed the default tooltip as I figured people might not like it / find it annoying

## 1.2.1

### Fixes:

- There is now larger Unicode compat so more icon packs will work with the mod

- Now supports formatted icons (icons that are assigned a different color than white)

- Fixed tooltips in the same line as icons not having animation when using modes prepend and append

## 1.2.0

**This update focuses on improving performance, and adding a new option to align tooltip icons! (Thanks Afterlyte for requesting this!)**

### Additions:

- Implemented logic to align tooltip icons from resource packs to the start of the line so they can stay aligned
Added a small tooltip to indicate the player to press shift when a tooltip is available
- 
### Upgrades:

- Completely rewrote most of the internal logic to improve performance
- Implemented heavy caching to improve performance further 

### Fixes:

- Fixed bug that made custom tooltips show up above the hotbar with position modes APPEND and PREPEND and line offsets != 0

## 1.1.0

**This update adds an API for developers, some QOL additions, and an important bug fix.**

### Additions:

- Added an actual API for developers, no need to edit tooltips in-game or by using the JSON5 file anymore

- The custom tooltip now shows up above your hotbar if it replaces the item's name

- Added a confirmation screen to the delete tooltip button

- Added a duplicate tooltip button

### Fixes:

- Default config (the sword tooltip) does not regenerate anymore if all entries are deleted, only if file is deleted

## 1.0.0

### Additions:

- **Advanced Text Rendering:** Integrated Necronomicon TextAPI to handle advanced gradients, custom text positioning, and all vanilla in-game text formatting types.

- **Full Mod Menu Integration:** Complete in-game configuration support via ModMenu, including support for localization/language files.

- **Live Tooltip Previews:** Added the actual rendered tooltip inside the tooltip selection screen for faster and easier selection.

- **More Placement Options:** The mod supports adding a tooltip at the top, bottom, prepend, append, replace the item's name, or entirely replace the item's original tooltip.

- **User-Friendly Configs:** Added detailed config descriptions, helpful hints, and a default tooltip example for first-time users.
