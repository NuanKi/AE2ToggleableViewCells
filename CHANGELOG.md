# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

## [1.0.0] - 2026-04-26

### Added

- Initial 1.21.1 rewrite of AE2 Toggleable View Cells for NeoForge and AE2 19.x.
- Persistent, network-synced enabled state for AE2 View Cells and compatible View Cell subclasses.
- Shift-right-click hand toggle for View Cells in survival or creative inventories.
- Non-creative middle-click toggle for AE2 terminal View Cell slots.
- Tooltip and action bar feedback for whether a View Cell filter is enabled or disabled.
- Translatable tooltip and status text.
- Disabled View Cell model and texture.
- AE2 terminal integration that removes disabled View Cells before AE2 and compatible addons build their filters.
- Compatibility with Mod ID View Cells and other addons that extend AE2's View Cell item and read the terminal View Cell list.

### Changed

- Rebuilt 1.12.2 behavior around modern AE2 APIs, NeoForge item data components, and current screen/menu code.
- Changed terminal slot toggling from right-click to non-creative middle-click.
- Kept the mod ID as `ae2toggleableviewcells` for compatibility with the existing project identity.

[Unreleased]: https://github.com/NuanKi/AE2ToggleableViewCells/compare/mc1.21.1-v1.0.0...1.21.1-neoforge
[1.0.0]: https://github.com/NuanKi/AE2ToggleableViewCells/tree/mc1.21.1-v1.0.0
