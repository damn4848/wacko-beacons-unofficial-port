# wacko beacons unofficial port

## About This Port

This repository is an **unofficial 26.3 port** of [getcmdrolled/wacko-beacons](https://github.com/getcmdrolled/wacko-beacons), released as **wacko beacons unofficial port**.

- **Original Author**: GetCmdRolled
- **Original Project**: https://github.com/getcmdrolled/wacko-beacons
- **Original License**: CC0 1.0 Universal
- **Port Author**: damn48
- **Changes in This Port**: Adapted the code to Minecraft 26.3 (developed with Fabric Loader 0.19.3), migrated mappings to Mojang official names, and extended the 0.1.1 interface as described below.

---

## What Is This

This is a proof-of-concept mod based on two server-side validation flaws in Minecraft's beacon effect handling, allowing players to obtain effects they shouldn't be able to get at low beacon levels.

### Flaw 1: Regeneration II

Beacons handle primary and secondary effects separately. The server only checks whether an effect is a *valid beacon effect*, not whether it's a *valid primary effect*, and only requires a 4-layer pyramid when primary and secondary are the same. As a result, Regeneration II can be selected without a full pyramid.

### Flaw 2: High-Tier Effects on a Low-Level Beacon

The server does not validate whether the chosen effect is *reachable* at the current beacon level. Therefore, a level-1 beacon (9 diamond blocks) can grant Strength I (normally requires level 4, 50 diamond blocks).

> ⚠️ **26.3 note**: `BeaconMenu.updateEffects` → `BeaconBlockEntity.validateEffects` validates the effects, and `applyEffects` only applies secondary powers at level 4. This port bypasses that validation and removes the level gate with client-side Mixins. Works in singleplayer (integrated server); on a dedicated server, the mod must be installed on the server as well.

### Changes in 0.1.1

- **Both slots offer all six effects**: Speed, Haste, Regeneration, Resistance, Jump Boost and Strength can each be chosen as the primary or the secondary effect.
- **Any beacon level**: every effect button is visible and clickable regardless of pyramid level.
- **Effect rules**: different primary and secondary effects are both applied; the same effect in both slots is applied at level II.
- **Layout**: the primary buttons stay in the upper-left panel and the six secondary buttons are arranged in the upper-right panel (2 columns × 3 rows each, aligned row by row). The redundant vanilla "upgrade to II" button is hidden.

---

## Installation

1. Install [Fabric Loader](https://fabricmc.net/use/) (any version; the mod declares `*`)
2. Place the mod `.jar` into `.minecraft/mods/`
3. Launch the game

### Requirements

- Minecraft 26.3 (`~26.3` in `fabric.mod.json`; other versions are not supported by this build)
- Fabric Loader: any version (`*` in `fabric.mod.json`; no minimum version)
- Java: 25 or later (the mod targets Java 25 and declares `>=25`)
- Fabric API: any version (`*` dependency; built against `0.160.0+26.3`)

---

## ⚠️ Disclaimer

This mod is intended for educational and research purposes only.

- **Do not use on public servers.** It may be detected by anti-cheat systems or violate server rules.
- The user assumes all consequences of using this mod.

---

## License

This port is released under the original project's **CC0 1.0 Universal** license. The original author has waived all copyright, and the modifications in this port are likewise contributed to the public domain.

See [LICENSE](LICENSE).

---

# 中文说明

## 关于本移植

本仓库是 [getcmdrolled/wacko-beacons](https://github.com/getcmdrolled/wacko-beacons) 的 **非官方 26.3 移植版**，以 **wacko beacons unofficial port** 之名发布。

- **原作者**：GetCmdRolled
- **原项目**：https://github.com/getcmdrolled/wacko-beacons
- **原项目许可证**：CC0 1.0 Universal
- **移植作者**：damn48
- **本移植版改动**：适配 Minecraft 26.3（开发时使用 Fabric Loader 0.19.3），更新映射至 Mojang 官方命名；0.1.1 起扩展了信标界面与效果规则，见下文。

---

## 这是什么

这是一个概念验证模组，基于 Minecraft 信标效果校验上的两个服务端漏洞，使低级信标也能获得原本不该在低等级获得的信标效果。

### 漏洞一：Regeneration II

信标的主效果和副效果分开处理。服务端只检查“效果是否为合法信标效果”，不检查“它是否可以作为主效果”，并且只在主副效果相同时才要求 4 层金字塔。因此，Regeneration II 可以在不建满金字塔的情况下被选中。

### 漏洞二：低级信标获取高级效果

服务端不校验“当前信标等级是否能获得该效果”。因此，1 级信标（9 个钻石块）即可选择 Strength I（正常需要 4 级、50 个钻石块）。

> ⚠️ **26.3 说明**：`BeaconMenu.updateEffects` → `BeaconBlockEntity.validateEffects` 已会校验效果，且 `applyEffects` 只在 4 级时施加副效果。本移植版通过客户端 Mixin 绕过该校验并取消等级门槛。单人游戏（集成服务端）直接生效；独立服务器需要同样安装本模组才生效。

### 0.1.1 的新增内容

- **两个槽位都提供全部 6 种效果**：速度、急迫、生命回复、抗性提升、跳跃提升、力量，都可以作为主效果或辅助效果。
- **任意信标等级可用**：无论金字塔等级高低，所有效果按钮都可见、可点击。
- **效果规则**：主、副效果不同 → 两个效果分别生效；主、副效果相同 → 该效果以 II 级生效。
- **界面布局**：主效果按钮保留在左上面板，6 个辅助效果按钮排在右上面板（两侧均为 2 列 × 3 行并逐行对齐）；冗余的原版“升级到 II 级”按钮被隐藏。

---

## 安装

1. 安装 [Fabric Loader](https://fabricmc.net/use/)（任意版本，模组声明为 `*`）
2. 将本模组的 `.jar` 文件放入 `.minecraft/mods/`
3. 启动游戏

### 依赖

- Minecraft 26.3（`fabric.mod.json` 中为 `~26.3`，本构建不支持其他版本）
- Fabric Loader：任意版本（`fabric.mod.json` 中声明为 `*`，不设最低版本）
- Java：25 或更高（模组针对 Java 25 构建，依赖声明为 `>=25`）
- Fabric API：任意版本（依赖写为 `*`，实际针对 `0.160.0+26.3` 编译）

---

## ⚠️ 免责声明

本模组仅供学习与研究使用。

- **请勿在公共服务器使用**，可能被反作弊系统检测或违反服务器规则
- 使用本模组导致的任何后果由使用者自行承担

---

## 许可证

本移植版沿用原项目的 **CC0 1.0 Universal** 许可证。原作者已放弃所有版权，本移植版的修改部分同样贡献至公共领域。

详见 [LICENSE](LICENSE)。
