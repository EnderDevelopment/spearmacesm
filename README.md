# SpearMaceSM - Minecraft Plugin

SpearMaceSM is a Minecraft server plugin for SMP gameplay that turns a simple admin command into a full server-wide mace and spear battle event. When the owner runs `/spearmace start`, every online player receives an unbreakable mace and spear kit, and a coloured broadcast announces that the SpearMace SMP has started. New players who join and players who die automatically get their spear and mace kit back, so the fight never stops. Each weapon carries a tier level with configurable Custom Model Data values, letting you map custom resource pack textures per tier, and all messages are fully colour-customisable with legacy codes and hex colours.

## Install

1. Build the plugin with Maven (`mvn package`) or download the pre-built JAR from the releases page. The resulting file is `plugin.jar`.
2. Make sure your server runs Paper (or a compatible fork) for Minecraft 1.21 or newer, with Java 21 or higher.
3. Place `plugin.jar` into your server's `plugins` folder.
4. Restart the server. A default `config.yml` is generated in `plugins/SpearMace/` on first start.
5. Optionally edit `config.yml` to customise broadcast messages, join and death messages, and the tier-to-Custom-Model-Data mappings, then restart the server again.

## Use

1. Give yourself the `spearmace.admin` permission (server operators have it by default).
2. Run `/spearmace start` in-game or from the console. The game starts, every online player receives an unbreakable mace and a spear at the default tier, and a coloured broadcast is sent to everyone.
3. When a new player joins the server while the game is running, they are added to the game at the default tier and receive their kit automatically with a configurable join message.
4. When an active player dies, they receive a fresh mace and spear on respawn along with a configurable death message. Duplicate kit items are not stacked; missing items are replenished.
5. Kit items are identified with persistent data, so they are unbreakable, show their tier in the lore, and can be re-issued correctly after death.
6. To change weapon textures per tier, set the `kit.mace.tiers` and `kit.spear.tiers` entries in `config.yml` (for example `1: 1001`, `2: 1002`) and map those Custom Model Data values to models in your resource pack.

---

More Minecraft plugin projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/f999ffaa-a6d4-4b82-826d-b5021c6520c6?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=f999ffaa-a6d4-4b82-826d-b5021c6520c6
