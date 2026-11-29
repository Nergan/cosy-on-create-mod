# Cosy on Create

Мод для Minecraft **1.21.1** и **NeoForge**. Частицы [Cosy Critters](https://modrinth.com/mod/cosy-critters) не садятся на механизмы Create: птица снимается с блока Create или рядом с летящей конструкцией, а мотыльки и пауки на таких блоках не появляются.

Код мода под лицензией [MPL-2.0](LICENSE). Cosy Critters и Create в jar не входят.

## Почему только NeoForge

У Create 6 для Minecraft 1.21.1 нет Fabric-версии. Ломается связка частиц Cosy Critters с механизмами Create, поэтому мод тоже только NeoForge. Это осознанное отступление от обычного правила «сразу NeoForge и Fabric».

Нужны:

- NeoForge **21.1.228** или новее. Сборка Aeronautics стоит на этой версии. Каталожный пин мастерской 21.1.209 для этого мода мал.
- [Cosy Critters & Creepy Crawlies](https://github.com/PigCart/cosy-critters) ([Modrinth](https://modrinth.com/mod/cosy-critters)), иначе частиц нет и патчить нечего. Без него миксины не применяются и сервер не падает. Страницы этого мода на Nexus нет.
- [Create](https://github.com/Creators-of-Create/Create) ([Modrinth](https://modrinth.com/mod/create)), иначе нет механизмов, с которых частицы надо снимать. Create Aeronautics и соседние аддоны Create попадают под ту же проверку по имени мода. Для сборки этого патча они не нужны. Страницы Create на Nexus нет.

Книги в моде нет. Книги других модов уже собирает Patchouli Button Rework.
