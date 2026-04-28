# AE2 Toggleable View Cells

Adds an on/off toggle to Applied Energistics 2 view cells so their filtering can be temporarily disabled without removing them or clearing their configuration.

## Features

- Toggle AE2 view-cell filtering enabled or disabled.
- Shift-right-click a view cell in hand to toggle it.
- Middle-click a view cell in an AE2 terminal view-cell slot to toggle it in-place while not in creative mode.
- Disabled view cells keep their settings, but are ignored by terminal view-cell filtering.
- Tooltip and actionbar feedback show the current filter state.
- Disabled view cells render with a distinct disabled icon.
- Compatible with normal AE2 view-cell addons that subclass AE2's `ViewCellItem` and use AE2's terminal view-cell list.

## Usage

### Toggle In Hand

1. Hold a view cell.
2. Hold shift and right-click to toggle enabled or disabled.

### Toggle In A Terminal

1. Put a view cell in an AE2 terminal view-cell slot.
2. Make sure the carried cursor stack is empty.
3. Middle-click the view-cell slot while not in creative mode.

## Compatibility Notes

- Disabled cells are filtered out from `MEStorageMenu.getViewCells()`, so AE2 and addons that build filters from the terminal view-cell list see only enabled cells.
- Addons that read terminal slots directly instead of using AE2's view-cell list can bypass this behavior.
- Item recognition is based on `ViewCellItem`, so compatible addon cells should extend AE2's view-cell item.

## Building

This branch targets Minecraft 1.21.1 on NeoForge with AE2 19.x.

Build with:

```shell
./gradlew assemble
```

On Windows:

```shell
gradlew.bat assemble
```

## License

MIT. See `LICENSE`.
