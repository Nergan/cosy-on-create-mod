# Cosy on Create

**[English](README.md)** · **[Русский](README.ru.md)**

A **Minecraft 1.21.1** mod for **NeoForge**. [Cosy Critters](https://modrinth.com/mod/cosy-critters) particles do not land on Create machines: a bird is removed from a Create block or from beside a flying contraption, and moths and spiders do not spawn on those blocks.

The mod's own code is [MPL-2.0](LICENSE). Cosy Critters and Create are not inside the jar.

## Why NeoForge only

Create 6 for Minecraft 1.21.1 has no Fabric build. The broken pairing is Cosy Critters particles on Create machines, so this mod is NeoForge only. That is a deliberate exception to the usual rule of shipping NeoForge and Fabric together.

The [GitHub Release](https://github.com/Nergan/cosy-on-create-mod/releases/tag/minecraft-1.21.1-neoforge) carries three jars. The other two are official builds, the same pins as the Aeronautics pack. They are not shaded into this mod.

| File | Required | Where it comes from |
| --- | --- | --- |
| `cosyoncreate-neoforge-1.21.1-1.0.0.jar` | Yes | this mod |
| `cosycritters-0.3.3+1.21.1-neoforge.jar` | Yes, or there are no particles | [Cosy Critters 0.3.3](https://github.com/PigCart/cosy-critters), [Modrinth](https://modrinth.com/mod/cosy-critters). There is no Nexus page |
| `create-1.21.1-6.0.10.jar` | Yes, or there are no machines | [Create 6.0.10](https://github.com/Creators-of-Create/Create), [Modrinth](https://modrinth.com/mod/create). There is no Nexus page |

NeoForge **21.1.228** or newer is also required. The Aeronautics pack uses that version. The workshop catalog pin 21.1.209 is too old for this mod. Without Cosy Critters the mixins do not apply and the server does not crash. Create Aeronautics and the nearby Create addons match the same namespace check. They are not needed to compile this patch.

This mod has no book. Patchouli Button Rework already gathers the other mods' books.
