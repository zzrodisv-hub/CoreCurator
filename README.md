# CoreCutrator

Чистый, написанный с нуля Paper/Spigot-плагин: команда `/curator <ник>` открывает
GUI-меню с привилегиями и выдаёт выбранную привилегию через LuckPerms
(добавляет игрока в соответствующую группу).

## Привилегии в меню
helper, ml.moder, moder, st.moder, gl.moder, yt+, yt, media, media+, admin, ml.admin, author

Названия групп в LuckPerms должны совпадать с этими строками (помимо `yt+`/`media+` —
при желании переименуйте группы в LuckPerms или поменяйте `groupName` в
`Privilege.java`, если у вас группы называются иначе).

## Как собрать
В этой среде нет доступа в интернет, поэтому собрать `.jar` здесь нельзя —
Maven не может скачать Paper API и LuckPerms API. Собери у себя локально:

1. Установи JDK 17+ и Maven.
2. Распакуй архив, перейди в папку `CoreCutrator`.
3. Выполни:
   ```
   mvn clean package
   ```
4. Готовый файл появится в `target/CoreCutrator.jar`.
5. Положи его в папку `plugins` сервера вместе с установленным LuckPerms.

## Права
- `corecutrator.use` — доступ к команде `/curator`
- `corecutrator.grant.*` — выдача любой привилегии
- `corecutrator.grant.<privilege>` — выдача конкретной привилегии (например, `corecutrator.grant.admin`)

Все права по умолчанию `op` — поменяй в `plugin.yml`, если нужно выдавать точечно через LuckPerms.

## Структура проекта
```
CoreCutrator/
├── pom.xml
├── src/main/resources/plugin.yml
├── src/main/resources/config.yml
└── src/main/java/com/corecutrator/plugin/
    ├── CoreCutrator.java      (главный класс)
    ├── CuratorCommand.java    (/curator <ник>)
    ├── MenuListener.java      (обработка кликов по меню, выдача прав)
    └── menu/
        ├── Privilege.java     (список привилегий, иконки, названия групп)
        ├── CuratorMenu.java   (построение GUI)
        └── CuratorHolder.java (идентификация своего инвентаря)
```

## Что можно доработать
- Заменить иконки (Material) на головы игроков (SkullMeta) для более красивого вида.
- Добавить логирование выдачи привилегий в файл/базу.
- Добавить подтверждение (повторный клик) перед выдачей, чтобы избежать случайных нажатий.
