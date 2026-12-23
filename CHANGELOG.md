# Changelog

All notable player-facing changes to HyDragon are documented here.

## 2.0.1 - World Crash Fix - 2026-12-23

### Fixed

- A world no longer crashes with "Invalid entity reference!" when a projectile or deployable deals damage after the one who used it is gone, for example after they died or left.

## 2.0.0 - Update 8 and Mounted Flight - 2026-12-08

- Needs Hytale Update 8 (0.8) and Alec's Tamework! 6.0.0 or newer. HyDragon 1.5.0 stays the version for Hytale 0.7.
- Flying a dragon or Hydra uses Tamework's mounted flight: you ride the real creature instead of turning into it, with a follow camera and rebindable flight keys. Hold the Flightmaster's Talisman when you mount.
- The Hydra and Rock Drake models have the rider seat point that Hytale 0.8 uses.
- Attack knockback uses Hytale 0.8's knockback types. A target in front of the attacker is pushed as before; one off to the side can be pushed a little differently.

## 1.5.0 - Companion Inspect - 2026-11-10

### Added

- Dragons, Hydras, Rock Drakes and Miniwyverns support Tamework's Companion Inspect: **Ride** and **Pet** are buttons on the panel. Riding from it does not need crouching, but still needs the Flightmaster's Talisman in hand where riding does. With Inspect chosen for F, F with an empty hand opens Companion Inspect instead of petting; use its **Pet** button.

### Changed

- Requires Alec's Tamework! 5.10.0 or newer.

### Fixed

- Wild dragons, Hydras, and Miniwyverns no longer heal back up as soon as a fight pauses. Natural regeneration now resumes two minutes after they leave combat, and wild dragons and Hydras no longer heal to full on returning home.

## 1.4.0 - Ghoul Dragon and Tamework 5 - 2026-10-04

Requires Alec's Tamework 5.0.0 or later.

### Added

- Added Ghoul Dragon with four skins, day and night Zone 2 spawns, mixed ground/air roaming, and ground and aerial bite and claw combat. It supports capture, Dragon Flute commands, revival, leveling, talents, and mounted flight without ranged attacks.

- Fire Hydras spawn on volcanic ground in Zone 4 overworld volcanoes. They use fireballs and burning rain, wear a fire skin, and support capture, ground riding, breeding, leveling, and fire-themed talents.

- Added Hytale Update 7 compatibility, including the `0.7.0-pre.4` pre-release, while retaining Update 6 support.

- Kept the Dragon Horn's E/R shortcuts available through Tamework's temporary control runes on Update 7.

### Changed

- Updated for Tamework public API 3.0.0 (the companion store rewrite). `/hydragon status` now reports unreadable Tamework companion records in place of the removed resilience state.

- All dragons and Miniwyverns, both wild and tamed, no longer naturally regenerate health while fighting. Normal regeneration resumes after disengaging.

- Wild Miniwyverns now use distant beacon encounters with a 50% chance of an empty round and 30-60 minute real-time cooldowns. Successful rounds spawn one single-variant flock of 3-6; beacons do not assign players as combat targets.

- Moved Ghoul Dragons, Nordic Drakes, and all Hydra variants to native spawn beacons for rarer encounters: one dragon per beacon, a 1-3 minute initial delay, and a 15-25 minute real-time respawn cooldown. Fire and Winged Toxic Hydras share one beacon limit. Ghoul Dragons retain day and night Zone 2 spawning. Existing wild dragons remain until normal despawn.

- Ghoul Dragons now pursue airborne targets with melee attacks and land for grounded targets.

- Wild Miniwyverns now spawn in flocks of three to six, weighted 10% / 20% / 35% / 35% toward larger groups.

### Fixed

- Fixed aerial Ghoul Dragon pursuit taking priority over melee aiming and preventing attacks from starting.

- Wild Miniwyvern followers now descend in formation with their leader, then land nearby after its touchdown, matching Animal Husbandry birds.

- Fixed duplicate Miniwyvern spawn entries that caused volcanic and muddy spawn surfaces to be ignored.

- Wild Fire Hydras consistently use fire projectiles for their three-shot burst and rain barrage.

## 1.3.0 - Wild Miniwyvern Flocks - 2026-09-23

### Added

- Wild Miniwyverns now spawn in hostile flocks of one to five, with one variant per flock and 40 health each.
- Added normal, Fire, Ice, Lightning, Nature, Toxic, and Void encounters across the base game's habitats. Nature flocks appear in autumn forests, azure forests, and jungles; Void flocks appear at night and despawn during the day.
- Flocks fly in loose formations, circle in thermals, and alternate slow ground walks with rests between flights.
- Wild Miniwyverns fight from the air with aimed projectiles and swooping bites. Nearby flockmates join attacks, then regroup when pursuit ends.
- Elemental variants use their matching projectile effects and drop matching elemental essence. Wild Miniwyverns cannot be tamed; Soulbound companions still come from the Mysterious Egg.

### Fixed

- Soulbound Miniwyverns in Defend mode now retaliate instead of proactively acquiring hostile targets.
- Set the Dragon Flute command cooldown to 0.25 seconds.
- Corrected base Miniwyvern projectile aiming metadata so the engine can calculate ballistic aim.

## 1.2.0 - Companion Portraits and Localization - 2026-09-14

### Added

- Added shared companion portraits for every dragon and Miniwyvern appearance, including all three Nordic Drake skins, in capture items and both command panels.
- Added pet interactions for tamed dragons and Miniwyverns.

### Changed

- Requires Alec's Tamework 4.0.0 or later.
- Completed all six language catalogs, including Canadian French, and localized command feedback, diagnostic explanations, credits, and Nordic Drake appearance labels.
- Reframed all seven Miniwyvern portraits to show their full silhouettes and elemental colors more clearly.
- Removed companion level requirements from dragon and Miniwyvern talents. Talent point costs and prerequisite talents still apply.

## 1.1.7 - Texture Atlas Hotfix - 2026-09-02

### Changed

- Reduced texture atlas space used by dragons and Miniwyverns without
  downscaling their artwork. Shared repeated scale, hand, claw, and wing
  surfaces, and removed unused texture areas.
- Kept Nordic Drake and Winged Hydra texture layouts mostly aligned to make
  custom skins easier to share.
- Standardized model and skin asset names and folders. Existing NPC Role IDs
  and skin-selection keys remain unchanged.

### Fixed

- Cleared unused texture pixels and added spacing around transparent surfaces
  to prevent stray edges and seams.
- Corrected misplaced belly, scale, and claw textures and missing pixels on
  dragon skins.
- Fixed Miniwyvern attack animation paths.

## 1.1.6 - Beacon Integration - 2026-09-01

### Changed

- Replaced the optional Alec's Telemetry integration with Beacon 2.x.
- Moved the passive project descriptor to `Server/Beacon/project.json`.

## 1.1.5 - Stable 0.6 Compatibility Hotfix - 2026-08-27

### Changed

- Standardized the Hytale server compatibility range on `>=0.5.0 <0.7.0`.
- Updated the embedded Creditor library to 1.1.1 for stable Hytale 0.6 support.

### Fixed

- Added the HyDragon icon to Alec's Telemetry consent screens.

## 1.1.4 - Flightmaster's Talisman Recipe Hotfix - 2026-08-23

### Fixed

- HyDragon now adds the Flightmaster's Talisman recipe only at the Draconic
  Altar. Animal Husbandry provides the Tier 6 Farming Bench recipe.
- When both mods are installed, the Draconic Altar option is added to Animal
  Husbandry's recipe without replacing its Farming Bench option.

## 1.1.3 - Hydra Combat and Crafting Hotfix - 2026-08-19

### Changed

- Refreshed Nordic Drake and Hydra appearances and removed unused skins.
- Added `/hydragon status` output to the server log for easier diagnostics.

### Fixed

- Fixed Hydras failing to use ranged attacks reliably. Hydras now open ranged
  combat correctly, aim ballistic projectiles, and continue chasing targets.
- Fixed the Revitalizing Essence recipe requiring an unavailable ingredient.
  It now uses 3 Draconic Essences and 30 regular Life Essence.

## 1.1.2 - Update 5 and 6 Compatibility Hotfix - 2026-08-18

### Changed

- Added compatibility with Hytale 0.5.7 and the Update 6 pre-release.

### Fixed

- Fixed the Dragon Horn depending on Tamework's disabled optional examples.
  The horn now declares its command interactions and config directly.
- Fixed Miniwyvern combat targeting and tranquilized dragon grounding after
  Update 6 moved NPC role data.
- Fixed invalid Miniwyvern, Rock Drake, and Draconic Scale texture dimensions
  that caused asset validation errors.

## 1.1.1 - Dragon Flight Mount Notice - 2026-08-11

### Added

- Added a floating notice when crouch-interacting with Nordic Drakes or Winged
  Toxic Hydras without a Flightmaster's Talisman.

### Changed

- Refreshed dragon, Miniwyvern, and Rock Drake appearances and the Rock Drake
  sleep animation.

## 1.1.0 - Dragon Commands and Behavior Polish - 2026-08-08

### Added

- Added assignable command hotswaps to the Dragon Horn and a flute-playing
  animation when the horn is used.
- Embedded Creditor 1.1.0 so `/credits` includes HyDragon and its authors
  without requiring a separate Creditor installation.
- Added descriptor-based Alec's Telemetry reporting while keeping telemetry an
  optional dependency controlled by the server owner.
- Added a subtle element-colored glow to every Miniwyvern form.

### Changed

- Retuned Rock Drake cave progression, wake behavior, mounted movement, and
  environmental survivability.
- Moved volcanic-cave Rock Drake encounters slightly farther from players and
  refreshed their shared appearance.
- Refreshed dragon and Miniwyvern textures and adjusted dragon drop balance.
- Updated the required Alec's Tamework version to `>=3.1.0 <4.0.0`.

### Fixed

- Fixed Toxic Hydra aerial combat and projectile audio, Winged Hydra idle
  flight animation, and wild-dragon sleep and targeting behavior.
- Fixed supported dragons failing to target hostile Void Grubs.
- Fixed companion-expiry effects lasting too long and newly bonded Miniwyverns
  receiving an unintended name.
- Fixed Fire Miniwyverns failing to inherit their bond's burn particles.
- Fixed Toxic Miniwyvern weakness effects not showing their intended toxic
  debuff visuals.
- Fixed mounted run and Avatar Flight animation speeds for Nordic Drakes, Rock
  Drakes, and Winged Toxic Hydras.
- Fixed tamed Rock Drakes taking lava or other environmental damage.

## 1.0.1 - Dragon Tranquilizer and Spawn Hotfix - Unreleased

### Changed

- Increased Toxic Hydra encounter availability and removed the initial delay
  from dedicated Rock Drake beacon spawns.

### Fixed

- Fixed tranquilized dragons remaining suspended in midair; they now leave
  flight immediately and fall to the ground.
- Fixed tranquilized dragons leaving their sleep animation when hit again,
  including by zero-damage tranquilizer arrows.

## 1.0.0 - Unreleased

### Added

- Added a complete dragon content roster: Hydras, including the Toxic Hydra variant; Nordic Drakes; three Rock Drake tiers; and Miniwyverns.
- Added dragon world spawns and encounters, including volcanic-cave Rock Drakes, forest Nordic Drakes, volcanic Dark Green Moss Toxic Hydras, and lunar Hydra spawns.
- Added the Draconic Stone capture loop for eligible full dragons, with capture effects, energy tethers, homing motes, and Dragon Horn roster integration.
- Added the Dragon Horn as the shared companion interface for summoning, dismissing, commanding, and reviving captured dragons and Soul Bond Miniwyverns.
- Added an Aggressive Dragon Horn command for full dragons and Miniwyverns,
  including autonomous ground and aerial engagement of nearby hostile mobs.
- Added a confirmation warning before the Dragon Horn dismisses an active
  dragon.
- Added the once-per-player Wyvern Egg Soul Bond: it creates a persistent Miniwyvern companion that can be summoned and managed through the Dragon Horn.
- Added a six-form Miniwyvern attunement system: Fire, Ice, Lightning, Nature, Toxic, and Void. Each form has its own appearance, combat identity, talent tree, and Essence Bond effects.
- Added Miniwyvern talent progression, elemental projectile and swoop combat routes, owner auras, wards, debuffs, impact effects, and combat audio.
- Added dragon progression content, including Nordic Drake flight talents, Rock Drake progression, dragon stat growth, and summon-duration talents.
- Added tameable dragon mounts, Dragon Horn flight-mode controls, Nordic Drake Avatar Flight, Winged Toxic Hydra Avatar Flight, and mounted combat abilities.
- Added distinct combat kits for the dragon roster: Hydra ice and rain attacks, Toxic Hydra poison clouds and aerial attacks, Nordic Drake fireball and flame-breath attacks, and Rock Drake boulder attacks.
- Added the draconic crafting economy: Draconic Stones by tier, Draconic Essences, Revitalizing Essence, Draconic Altar recipes, Dragon Horn crafting, and Dragon-related drops.
- Added localized player-facing text for English, German, Spanish, French, and Brazilian Portuguese.

### Changed

- Finalized dragon companion lifecycle behavior around durable bonded rosters. Captured dragons and Soul Bond Miniwyverns retain their identity through storage, summoning, logout, transfer, and revival.
- Finalized full-dragon capture as a tranquilizer-only process and kept Miniwyverns exclusive to the Soul Bond system.
- Finalized Miniwyvern combat and progression around the current elemental forms; removed superseded attunement, controller-item, and backpack designs from the shipped feature set.
- Refined dragon spawning, follow behavior, cooldowns, active limits, session durations, health growth, drops, recipes, and companion balance for the final release.
- Moved Rock Drakes into volcanic caves, reduced wild Hydra and Nordic Drake
  damage, reduced Toxic Hydra poison stacking, and expanded each Hydra form
  with a themed talent tree.
- Moved Rock Drakes from vanilla cave spawn pools to rare, solitary HyDragon beacons so their encounters no longer consume or alter vanilla beacon population slots.
- Polished mount anchors, rider placement, flight animations, attack timing, hitboxes, sounds, visual effects, and Dragon Stone presentation across the dragon roster.
- Migrated dragon and Miniwyvern following, flying Hold, airborne transitions,
  and favorite-item pursuit to the shared Tamework 3.0 companion components
  while preserving species-specific tuning.
- Autonomous flying dragons now steer around nearby obstacles and return toward
  their owner or combat target when they wander beyond their configured range.
- Updated HyDragon to the Gradle workspace build and required Alec's Tamework `>=3.0.0 <4.0.0` for its bonded-companion and Patchwork integrations.

### Fixed

- Fixed flying dragon and Miniwyvern roles failing Hytale validation after the
  shared Tamework aerial-component migration.
- Fixed Nordic Drake grounded and aerial combat recovery, mounted flight transitions, landing behavior, Avatar Flight visuals, and attack feedback.
- Fixed Toxic Hydra and Hydra attack origins, mounted combat, animations, follow behavior, and ranged-combat presentation.
- Fixed oversized Toxic Hydra flight effects and rebalanced full-dragon revival
  costs across the progression tiers.
- Fixed Rock Drake tier assets, cave spawns, mount anchors, projectile presentation, drops, and targeting behavior.
- Fixed Miniwyvern summoning, flight-mode transitions, projectile aiming and impacts, swoop recovery, elemental aura cleanup, and localized combat guidance.
- Fixed Miniwyvern Aggressive mode failing to enter or remain in aerial combat,
  restored its intended follow speed and Essence Bond buffs, and preserved
  Defend or Aggressive after hard-leash recovery returns it to its owner.
- Fixed hostile mobs overlooking tamed dragons and broadened Aggressive-mode
  targeting to use the intended hostile creature groups.
- Fixed invalid animation and asset wiring that could cause visual, movement, or validation failures.
- Fixed the Toxic Hydra using the standard Hydra drop table; it now rewards Toxic Draconic Essence instead of Ice Draconic Essence.
