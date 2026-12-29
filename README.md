# Corpse × Entity Model Features (EMF) | 修复遗体跟随玩家动作 · Fix Corpses Mirroring Player Animations

修复同时使用 Corpse 和 Entity Model Features（EMF）时，重生后遗体跟着玩家走路、潜行和跳跃的问题。保留玩家动作和遗物取回功能。

Fixes a Corpse and Entity Model Features (EMF) conflict that makes corpses copy your movements after respawn. Player animations and loot recovery still work.

[下载补丁 / Download JAR](https://github.com/mysward114514-create/Corpse-EMF-Fix-Corpses-Mirroring-Player-Animations/releases/latest)

Tested on Minecraft 26.3, NeoForge 26.3.0.119, Corpse 1.1.22+26.3, EMF 3.3.17 and ETF 7.2.11. Install the built JAR in the client mods directory with these dependencies.

## Build

Requires Python 3, JDK 25 and a local NeoForge installation with the listed mods. Set the NEW environment variable to the instance directory under .minecraft/versions and run `python build.py`. The JAR appears in dist/.

MIT license applies to this patch only. Third-party mods and game files are not included.

## 中文说明

修复玩家重生后，地上的遗体跟着玩家走路、潜行或跳跃的问题。仅调整遗体和遗体骷髅的渲染，保留玩家动作、装备显示和遗物取回功能。

从 [Releases](https://github.com/mysward114514-create/Corpse-EMF-Fix-Corpses-Mirroring-Player-Animations/releases/latest) 下载 JAR，放入客户端 mods 文件夹，重新启动游戏。需保留 Corpse、Entity Model Features 和 Entity Texture Features。移出补丁即可卸载。

单人世界实测中，修复前 239 帧内遗体与玩家姿势完全一致。修复后采样 240 帧，遗体始终保持静止，玩家动画正常，成功取回钻石和胸甲。尚未测试多人服务器。
