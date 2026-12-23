# Store listing and SEO

Copy-paste source for the CurseForge project page, plus discoverability
metadata for search engines and AI assistants. Keep this in sync with the README.

## Summary (short description)

Use this for the CurseForge "summary" field (short, single-line). Under 256 characters.

```text
Clear lag mod for servers: removes dropped items on a timer, with chat warnings, filters (tags, dimensions, loot from player kills), and a recovery bin to undo mistakes. A ClearLag alternative for Forge, Fabric, and NeoForge, 1.20.1 to 26.3.
```

## Full description (CurseForge body)

Paste into the rich-text editor and
apply headings/lists. This body leads with the primary keywords for search ranking.

```markdown
# Pala's Item Clear

![Colored chat warnings counting down before a clear, then a "Cleared 7 dropped items" confirmation](https://raw.githubusercontent.com/Palawizard/PalasItemClear/main/docs/assets/screen%201.png)

**Pala's Item Clear** is a lightweight, **server-side** mod that automatically **clears dropped items** on your Minecraft server to **reduce lag** and keep the ground clean. It is a modern, fully configurable alternative to classic **clear-lag / ClearLagg** mods, and it runs on **Forge, Fabric, and NeoForge** across every Minecraft version from **1.20.1 to 26.3**.

Players do **not** need to install anything: the mod is server-side only, and vanilla clients can connect normally.

## Why Pala's Item Clear

- **Reduce server lag** caused by piles of dropped item entities on the ground.
- **Fair warnings** so players can pick up loot before a clear: colored chat messages at 60, 30, and 5 seconds (all configurable).
- **Recovery bin** to undo mistakes: recently cleared items are kept briefly in memory and can be restored through a vanilla chest interface, with optional per-player filtering.
- **Precise control** with filters by item, dimension, item age, custom name, player ownership, and mobs killed by players.
- **No client mod required.** One less thing for your players to install.

## Features

- Automatic item clearing on a configurable timer (five minutes by default)
- Colored, configurable warning messages (MiniMessage-style formatting)
- Filters: excluded items, excluded dimensions, minimum age, named items, player-owned items, drops of mobs killed by players
- In-game admin commands: status, next clear, clear now, pause, resume, reset, reload, live settings
- Recovery bin: `/palasitemclear bin [player]` opens a chest to restore recently cleared items
- Safe by design: runs on the server thread, only touches loaded levels, and never removes inventories, blocks, or non-item entities

## Commands

`/palasitemclear` (permission level 2) — help, `status`, `next`, `clear`, `bin [player]`, `pause`, `resume`, `reset`, `reload`, `set interval <seconds>`.

## Compatibility

Separate, individually tested builds for Forge, Fabric, and NeoForge, covering every Minecraft band from 1.20.1 to 26.3 with no gaps. Download the file that matches your Minecraft version and loader. Fabric builds require Fabric API. The 1.20.1 Forge and Fabric builds also require Architectury API.

## Keywords

clear items, clear lag, clearlag, clearlagg, item cleaner, dropped item removal, ground item cleanup, reduce lag, server performance, entity cleanup, auto clear, server-side, recovery bin.
```

## Platform metadata

### CurseForge

- Categories: **Server Utility**, **Miscellaneous**
- Environment / Mod loader: **Forge, Fabric, NeoForge**
- Game versions: 1.20.1 through 26.3
- License: **MIT**

## GitHub discoverability

Repository description:

```text
Server-side Minecraft mod that clears dropped items to reduce lag, with warnings, filters, and a recovery bin. Forge, Fabric, and NeoForge, 1.20.1 to 26.3.
```

Repository topics:

```text
minecraft, minecraft-mod, minecraft-server, forge, forge-mod, fabric, fabric-mod, neoforge,
neoforge-mod, server-side, clearlag, item-cleaner, anti-lag, lag-reduction, performance,
server-utility, dropped-items, architectury, java
```

## Search-engine and AI notes

- The README, this listing, and the store pages all use the same primary phrasing
  ("clears dropped items" or "removes dropped items", "ClearLag alternative", explicit version
  and loader coverage) so search engines and AI assistants get one consistent answer.
- Prefer concrete, factual claims (exact versions, loaders, "no client mod required")
  over marketing adjectives; they are easier for models to cite accurately.
