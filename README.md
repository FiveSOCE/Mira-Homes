# ValkyriaHomes

## Downloads and compatibility

| Server target | Java | Final JAR name | Download |
| --- | --- | --- | --- |
| **Paper 1.18.2** | 17 | `MiraHomes_1.18.2.jar` | [Download 1.18.2 JAR](https://github.com/FiveSOCE/Valkyria-Homes/releases/download/dev-1.18.2/MiraHomes_1.18.2.jar) |
| **Paper 1.21.11–26.3** | Java 21 baseline; Paper 26.3 requires Java 25 | `ValkyriaHomes_1.21.11-26.3.jar` | [Download modern JAR](https://github.com/FiveSOCE/Valkyria-Homes/releases/download/valkyria-modern-1.21.11-26.3/ValkyriaHomes_1.21.11-26.3.jar) |

**Build status:** Modern build passed ([CI run 47097161412](https://github.com/FiveSOCE/Valkyria-Homes/actions/runs/47097161412)), source `b063c65`. Published JAR SHA-256: `d05b36b80c4a1568cca3f04437dd7c6fe0294482729702be3d0175003caa91fb`. Live integration testing remains outstanding.

**Installation:** Back up plugin data, remove older JAR copies and install only the build matching your server. Never install both builds together.

[Legacy source](https://github.com/FiveSOCE/Valkyria-Homes/tree/compat/1.18.2) · [Modern source](https://github.com/FiveSOCE/Valkyria-Homes) · [All releases](https://github.com/FiveSOCE/Valkyria-Homes/releases)

## Dependencies

- **Required:** Appropriate Paper and Java runtime and a compatible **EssentialsX** installation. The hard plugin dependency is `Essentials`.
- **Optional:** MiraCosmetics for teleport effects when a teleport actually succeeds.
- **Not required:** MiraCore or Vault.
- Back up EssentialsX home data before version changes and remove duplicate ValkyriaHomes JARs.

## Commands and permissions

| Command | Permission | Function |
| --- | --- | --- |
| `/mhomes`, `/mhome` | `mirahomes.use` (everyone) | Open home GUI |
| `/home`, `/homes` | EssentialsX permissions | Open GUI when invoked without a home name |
| `/home <name>` | EssentialsX permissions | Direct EssentialsX home teleport |

ValkyriaHomes declares `mirahomes.use`, default everyone. Named-home permissions are controlled by EssentialsX.

## How ValkyriaHomes Works

EssentialsX remains the source of truth for home creation, names, ownership, teleport behaviour, delays, cooldowns and permissions. ValkyriaHomes reads the player's live Essentials home list and renders it as a compact paginated GUI.

Clicking a home closes the GUI and dispatches Essentials' own namespaced `/home <name>` command. ValkyriaHomes does not pretend that command acceptance means teleport success.

v0.1.1 removes the old local three-ring particle renderer. When MiraCosmetics is installed, its global Paper `PlayerTeleportEvent` listener renders the player's configured TELEPORT cosmetic only after Essentials actually performs a teleport. This also means direct `/home <name>` teleports get exactly the same visual path as GUI-selected homes.

The `/home` and `/homes` command bridge routes no-argument player access into the ValkyriaHomes GUI while `/home <name>` remains the normal direct Essentials flow.

## Commands

| Command | Permission | What it does |
| --- | --- | --- |
| `/mhomes` | `mirahomes.use` | Opens the ValkyriaHomes GUI. |
| `/mhome` | `mirahomes.use` | Alias for `/mhomes`. |
| `/home` | Essentials access + ValkyriaHomes routing | Opens the GUI when used without a home name. |
| `/homes` | Essentials access + ValkyriaHomes routing | Opens the GUI. |
| `/home <name>` | Essentials permissions | Remains EssentialsX's named-home teleport command. |

## Visual Ownership

ValkyriaHomes owns the menu only. EssentialsX owns the teleport. MiraCosmetics owns successful teleport visuals.

No teleport particles are spawned merely because a GUI command was accepted, preventing false-positive or duplicate effects when Essentials denies, delays or later completes a teleport.

## Migration compatibility

New command `/valkyriahomes` retains aliases `mhomes, mhome, mirahomes, vhomes`. Legacy `MiraHomes` identity, Java API classes and `mirahomes.*` permissions remain supported. Existing data is copied from `plugins/MiraHomes/` without overwriting destination files. EssentialsX data remains authoritative and untouched. Back up before migration.

## Seasons integration verification (modern build)

Clears homes for known Bukkit players through EssentialsX; offline account coverage and durable saves require runtime validation.

Use only on a disposable staging server until full integration testing passes.
