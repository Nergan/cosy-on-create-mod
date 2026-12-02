# Cosy on Create

**[English](README.md)** · **[Русский](README.ru.md)**

Мод для Minecraft **1.21.1** и **NeoForge**. Частицы [Cosy Critters](https://modrinth.com/mod/cosy-critters) не садятся на механизмы Create: птица снимается с блока Create или рядом с летящей конструкцией, а мотыльки и пауки на таких блоках не появляются.

Код мода под лицензией [MPL-2.0](LICENSE). Cosy Critters и Create в jar не входят.

## Почему только NeoForge

У Create 6 для Minecraft 1.21.1 нет Fabric-версии. Ломается связка частиц Cosy Critters с механизмами Create, поэтому мод тоже только NeoForge. Это осознанное отступление от обычного правила «сразу NeoForge и Fabric».

На [GitHub Release](https://github.com/Nergan/cosy-on-create-mod/releases/tag/minecraft-1.21.1-neoforge) лежат три jar. Чужие сборки официальные, те же, что в паке Aeronautics. В этот мод они не вшиты.

| Файл | Нужен | Откуда |
| --- | --- | --- |
| `cosyoncreate-neoforge-1.21.1-1.0.1.jar` | Да | этот мод |
| `cosycritters-0.3.3+1.21.1-neoforge.jar` | Да, иначе частиц нет | [Cosy Critters 0.3.3](https://github.com/PigCart/cosy-critters), [Modrinth](https://modrinth.com/mod/cosy-critters). Страницы на Nexus нет |
| `create-1.21.1-6.0.10.jar` | Да, иначе нет механизмов | [Create 6.0.10](https://github.com/Creators-of-Create/Create), [Modrinth](https://modrinth.com/mod/create). Страницы на Nexus нет |

Ещё нужен NeoForge **21.1.228** или новее. Сборка Aeronautics стоит на этой версии. Каталожный пин мастерской 21.1.209 для этого мода мал. Без Cosy Critters миксины не применяются и сервер не падает. Create Aeronautics и соседние аддоны Create попадают под ту же проверку по имени мода. Для сборки этого патча они не нужны.

Книги в моде нет. Книги других модов уже собирает Patchouli Button Rework.
