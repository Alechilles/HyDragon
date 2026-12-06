# Tamework Mounted Flight Integration

## Contract

- Primary mod: Alec's Tamework `>=6.0.0` (Hytale 0.8)
- External mod: HyDragon `2.0.0`
- Dependency: HyDragon requires the same Tamework range declared by its manifest, Maven build, and `TameworkBridge`.
- Exposed hooks: `MountMode=TameworkMountedFlight`, `MountedFlightConfig=HyDragonNordicDrake`, and `HyDragonIntDragon`'s ordinary `Mount` entry.
- Nordic Drake progression: `Server/Tamework/Leveling/HyDragonNordicDrake.json` defines the level curve and XP sources, while `Server/Tamework/Talents/HyDragonNordicDrake.json` defines its role-scoped talent tree. Both configs target only `Tamed_NordicDrake`.
- Fast-flight XP: qualified time is measured server-side while the mounted flight controller is in fast flight. Awards are batched to the flown companion, never calculated from distance, travel speed, client input, or idle time.
- Failure behavior: Tamework hides the prompt and rejects activation when the config/model or required participant state is unavailable. Other HyDragon dragons retain their existing mounted-glide defaults.
- Rider visual contract: `NordicDrake_MountedFlight` is the model the dragon wears while flown. It namespaces the dragon's nodes with `AF_` (root `AF_Origin`), and every copied animation track uses the namespaced names, so the stand-in rider's standard player skeleton does not collide with them. The rider's skin, cosmetics and armour attach to the stand-in rider.
- Validation cases: Nordic Drake assets parse with the integration enabled; the source and flight models map all grounded crouch states to their matching crouch clips; Tamework without HyDragon continues to load because no HyDragon id is referenced by Tamework assets or Java.

## Compatibility matrix

| Tamework version | HyDragon version | Status | Notes |
| --- | --- | --- | --- |
| `6.0.x` | `2.0.0` | Source implemented; live validation pending | `Tamed_NordicDrake`, `Tamed_GhoulDragon` and `Tamed_Hydra_Toxic` use their `Server/Tamework/MountedFlight` configs through the standard mount interaction. The high-altitude encounter additionally requires a confirmed active bonded full-dragon lease and the Flightmaster's Talisman. |
