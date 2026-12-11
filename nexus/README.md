# Nexus (decompiled dump)

Decompiled / extracted contents of the Android app package `org.vekendian.nexus`
(app label: "Nexus", versionName 1.0.0, versionCode 1).

## Layout

| Path | Contents |
|---|---|
| `AndroidManifest.xml` | Decoded manifest (plain XML) |
| `info.json` | Dump metadata (package, timestamps, source size) |
| `icon.png` | App icon (640x640) |
| `src/java/` | 210 Java sources: obfuscated packages `a`..`g`, `lasm`, `luaj` (LuaJ), `org/vekendian/nexus` |
| `src/resources/package_1/res/` | Decoded resources: layouts, drawables, ~179 XML files (values + ~80 locales), `raw/` native payloads |

## Notable manifest entries

- `org.vekendian.nexus.ActivityMain` (launcher), `ModulePicker`, `AnalyticsService`, `FileProvider`
- Requests `ACCESS_SUPERUSER`, `SYSTEM_ALERT_WINDOW`, `READ_LOGS`, `GET_TASKS`,
  `INTERACT_ACROSS_USERS_FULL`, `REQUEST_INSTALL_PACKAGES`, storage + clipboard access
- `raw/ydw0`, `ydw2`, `ydw5`, `ydw7`, `ydw8` — ELF shared objects (Android 21, NDK r27, stripped)
- `raw/ydwhe` — ZIP archive payload

## Notes

- Extracted with a decompiler; Java sources are largely obfuscated and may not
  recompile cleanly as-is. Strings/resources are intact.
- Restoring the ELF payloads into a working build requires the original native
  loader/libs; this dump is for reference/analysis only.
