# Compatibility and porting policy

## Supported matrix

Every row below is a separate release artifact. Install the JAR that matches both your Minecraft version band and server loader. Each line is built, unit-tested, then smoke-verified by installing the packaged JAR on a real dedicated server for that loader and confirming the item clearing scheduler starts and stops cleanly (see `scripts/prod-smoke-all.ps1`). Every row below passed this check.

| Minecraft band | Compile target | Loader | Java | Companion mods | Artifact suffix | Status |
|----------------|----------------|--------|------|----------------|-----------------|--------|
| 1.20.1 | 1.20.1 | Forge 47.4.x | 17 | Architectury API | `1.20.1-forge` | Supported |
| 1.20.1 | 1.20.1 | Fabric 0.19.x | 17 | Fabric API, Architectury API | `1.20.1-fabric` | Supported |
| 1.20.1 | 1.20.1 | NeoForge 47.1.x | 17 | none | `1.20.1-neoforge` | Supported |
| 1.20.2-1.20.4 | 1.20.4 | Forge 48.x-49.x | 17 | none | `1.20.4-forge` | Supported |
| 1.20.2-1.20.4 | 1.20.4 | Fabric 0.16.x | 17 | Fabric API | `1.20.4-fabric` | Supported |
| 1.20.2-1.20.4 | 1.20.4 | NeoForge 20.2.x-20.4.x | 17 | none | `1.20.4-neoforge` | Supported |
| 1.20.5-1.20.6 | 1.20.6 | Forge 50.x | 21 | none | `1.20.6-forge` | Supported |
| 1.20.5-1.20.6 | 1.20.6 | Fabric 0.16.x | 21 | Fabric API | `1.20.6-fabric` | Supported |
| 1.20.5-1.20.6 | 1.20.6 | NeoForge 20.5.x-20.6.x | 21 | none | `1.20.6-neoforge` | Supported |
| 1.21-1.21.4 | 1.21.1 | Forge 51.x-54.x | 21 | none | `1.21.1-forge` | Supported |
| 1.21-1.21.4 | 1.21.1 | Fabric 0.16.x | 21 | Fabric API | `1.21.1-fabric` | Supported |
| 1.21-1.21.4 | 1.21.1 | NeoForge 21.0.x-21.4.x | 21 | none | `1.21.1-neoforge` | Supported |
| 1.21.5 | 1.21.5 | Forge 55.x | 21 | none | `1.21.5-forge` | Supported |
| 1.21.6-1.21.8 | 1.21.8 | Forge 56.x-58.x | 21 | none | `1.21.8-forge` | Supported |
| 1.21.5-1.21.8 | 1.21.8 | Fabric 0.19.x | 21 | Fabric API | `1.21.8-fabric` | Supported |
| 1.21.5-1.21.8 | 1.21.8 | NeoForge 21.5.x-21.8.x | 21 | none | `1.21.8-neoforge` | Supported |
| 1.21.9-1.21.10 | 1.21.10 | Forge 59.x-60.x | 21 | none | `1.21.10-forge` | Supported |
| 1.21.9-1.21.10 | 1.21.10 | Fabric 0.19.x | 21 | Fabric API | `1.21.10-fabric` | Supported |
| 1.21.9-1.21.10 | 1.21.10 | NeoForge 21.9.x-21.10.x | 21 | none | `1.21.10-neoforge` | Supported |
| 1.21.11 | 1.21.11 | Forge 61.x | 21 | none | `1.21.11-forge` | Supported |
| 1.21.11 | 1.21.11 | Fabric 0.19.x | 21 | Fabric API | `1.21.11-fabric` | Supported |
| 1.21.11 | 1.21.11 | NeoForge 21.11.x | 21 | none | `1.21.11-neoforge` | Supported |
| 26.1-26.2 | 26.2 | Forge 62.x-65.x | 25 | none | `26.2-forge` | Supported |
| 26.1-26.2 | 26.2 | Fabric 0.19.x | 25 | Fabric API | `26.2-fabric` | Supported |
| 26.1-26.2 | 26.2 | NeoForge 26.1.x-26.2.x | 25 | none | `26.2-neoforge` | Supported |
| 26.3 | 26.3 | Forge 66.x | 25 | none | `26.3-forge` | Supported |
| 26.3 | 26.3 | Fabric 0.19.3+ | 25 | Fabric API | `26.3-fabric` | Supported |
| 26.3 | 26.3 | NeoForge 26.3.x | 25 | none | `26.3-neoforge` | Supported |

Metadata version ranges cover every patch inside each band. Forge splits 1.21.5-1.21.8 in two because Forge 56 (1.21.6) moved to EventBus 7, which is incompatible with Forge 55. Each loader's minimum version matches the oldest Minecraft patch of the band. A successful load outside these rows does not imply support.

NeoForge 20.4.0-20.4.247 cannot open any container for vanilla clients, vanilla chests included, so the recovery bin does not open for them either. NeoForge fixed this in 20.4.248; use that build or newer on 1.20.4 servers that accept vanilla clients.

## Artifact policy

- Every Minecraft band and loader combination receives a separate JAR.
- Artifact names use `palas-item-clear-<minecraft>-<loader>-<mod-version>.jar`.
- Forge JARs and the NeoForge `1.20.1` and `1.20.4` JARs ship a `pack.mcmeta` in the format of their compile target; without it, clients stop on a mod loading warning screen. Fabric and NeoForge 20.4.45 and newer generate this file themselves. The artifact check and the dedicated-server smoke test fail when it is missing.
- Source and development-shadow JARs are build outputs, not server release artifacts.
- Release JARs are built with stable file ordering and without source timestamps.
- A Git tag matching `v<mod-version>` triggers the release workflow after every band builds and the packaged JARs pass the artifact check. The dedicated-server smoke test runs on demand (`workflow_dispatch`, one job per band) and is part of the release checklist.

## Configuration reference

```json
{
  "configVersion": 1,
  "schedule": {
    "intervalSeconds": 300,
    "warningSeconds": [60, 30, 5]
  },
  "messages": {
    "warning": "<yellow>Items on the ground will be cleared in <gold>{seconds}</gold> seconds.",
    "cleared": "<gray>Cleared <white>{count}</white> dropped items."
  },
  "filters": {
    "excludedItems": ["minecraft:nether_star", "#minecraft:shulker_boxes"],
    "excludedDimensions": ["minecraft:the_end"],
    "minAgeTicks": 0,
    "minAgeTicksOverrides": { "minecraft:wheat_seeds": 1200, "#minecraft:logs": 2400 },
    "excludeNamedItems": false,
    "excludePlayerOwnedItems": false,
    "excludePlayerKillDrops": false
  },
  "bin": {
    "retentionSeconds": 120
  }
}
```

`excludedItems` and `excludedDimensions` require full `namespace:id` identifiers. Invalid configuration is backed up and safe defaults are loaded.

| Key | Meaning |
| --- | --- |
| `schedule.warningSeconds` | Seconds before each clear at which a chat warning is sent. `[30]` keeps only the 30-second warning; `[]` disables warnings. Each value must be lower than `intervalSeconds`. |
| `filters.excludedItems` | Items never cleared. Accepts item IDs (`minecraft:diamond`) and item tags prefixed with `#` (`#minecraft:logs`). |
| `filters.minAgeTicks` | Minimum age, in ticks (20 per second), before a dropped item can be cleared. `0` clears items of any age. |
| `filters.minAgeTicksOverrides` | Per-item or per-tag minimum age that replaces `minAgeTicks` for matching items, lower or higher. An item ID wins over tags; when several tags match, the longest age applies. |
| `filters.excludeNamedItems` | Keep items whose entity or stack has a custom name. |
| `filters.excludePlayerOwnedItems` | Keep items dropped by a player who is currently loaded in the world. Items thrown by mobs (piglin bartering, villagers, allays) are cleared. |
| `filters.excludePlayerKillDrops` | Keep the drops of mobs killed by players. Off by default. See below for what counts as a player kill. |

Tag names come from the game and the loader, so they differ between platforms: vanilla tags such as `#minecraft:logs` work everywhere, while shared tool tags are `#forge:tools` on Forge 1.20.1 and `#c:tools` on newer Forge, NeoForge, and Fabric lines. A tag that does not exist simply matches nothing.

With `excludePlayerKillDrops` on, the mod marks mob drops as they appear, so the option covers kills made after it is turned on. It follows Minecraft's own kill credit: melee, projectiles, tamed wolves, and mobs that die from something else (a fall, fire) within five seconds of a player's hit. Items dropped by players who die and the lead of a leashed mob are not covered. Fake players created by other mods count as players. Kept drops are never cleared, by the timer or by `/palasitemclear clear`, and still despawn on Minecraft's own timer (five minutes for most items). When two stacks merge on the ground, the larger one absorbs the other and keeps its own state, so a kept drop that merges into a larger unmarked stack can be cleared.

The recovery bin records the player who dropped each item, using only online players and the server's local user cache (`usercache.json`). It never queries Mojang's profile service during a clear.

## Porting policy

1. Keep every supported line buildable while developing newer ports.
2. Add a new version directory when Minecraft introduces binary or API incompatibilities; do not hide differences behind a falsely broad metadata range.
3. Preserve configuration keys and command behavior when practical. Document unavoidable behavior changes before release.
4. Require compilation, automated tests, artifact inspection, and a dedicated-server smoke test for every supported line.
5. Promote a new line to supported only after feature parity for clearing, configuration, commands, filters, and recovery-bin behavior.

## Maintenance

- Fix correctness, duplication, data-loss, and server-start failures on every supported line where the affected API exists.
- Dependency updates stay within the declared Minecraft band unless a dedicated port is created.
- Removing a line from support requires a documented release note; existing binaries remain available but receive no implied future fixes.
- NeoForge lines for Minecraft 1.20.5 and newer require Java 21. Minecraft 26.x lines require Java 25.

Official references:

- [NeoForge getting started](https://docs.neoforged.net/docs/1.21.1/gettingstarted/)
- [NeoForge versioning](https://docs.neoforged.net/docs/1.21.1/gettingstarted/versioning/)
- [NeoForge Java requirements](https://docs.neoforged.net/user/docs/)
