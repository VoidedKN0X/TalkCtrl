# Changelog

What changed in each TalkCtrl release. Every release on the [Releases page](https://github.com/VoidedKN0X/TalkCtrl/releases) also lists the exact changes in that build.

To publish a new version: bump `versionCode` and `versionName` in `app/build.gradle.kts`, add a section here, and push to `main`. Pushes without a version bump only build; they don't make a release.

## v0.11.6 (2027-01-01)

Checked before this release was published, without an intercom, with builds that can't use the network and are shrunk like the released one, and without a crash. **On a Samsung Galaxy S9:** updated from 0.11.5 with the app lock on, where a wrong PIN was refused and the right one opened the app. Also there: the list "Lock again" of the app lock, in six text sizes on its side and in three upright: opened, an entry tapped, scrolled to its last line and closed with Back. Not tried: a real intercom and a real fingerprint.

### Fixed
- **A panel that fills almost the whole screen reacts to taps.** In two of the Ctrl apps, such a panel took no tap and didn't close with Back, with the phone on its side or with large text. TalkCtrl has the same kind of panel; a narrow strip above it stays free now.

## v0.11.5 (2026-12-31)

Checked before this release was published, with builds shrunk like the released one that had no network permission, and without a crash. **On a Samsung Galaxy S9:** updated from 0.11.4 with the app lock on, where a wrong PIN was refused, the right one opened the app and the settings were kept; "Forgot PIN?" read to its end in German with the largest text, upright and on its side, and left with "Cancel"; and the app lock turned off and on again, with a restart after each. **On an Android emulator:** "Forgot PIN?" in German, English, Dutch and French with the largest text, upright and on its side, to its last word; a question with a field and the keyboard open: the typed text stayed in sight with normal and with the largest text, upright and on its side, also when the phone was turned, and "Save" saved it; the panel of a sound profile, which one of these builds opened without a unit, to its last button; all settings changed and still there after a new start; the settings file saved and read into a new installation; and the file with its Bluetooth log saved. **Not tried:** a real intercom unit.

### Fixed
- **With large text or the phone on its side, a question uses more of the screen and scrolls as a whole,** so that a long one can be read to its end. Buttons that don't fit beside each other stand under each other.
- With large text, titles get more lines instead of ending in dots.
- **While you type in a question, the field stays in sight and the buttons come right after it.** Before, they were behind the keyboard, with large text and with the phone on its side.
- While a list is open at the bottom of the screen, the letters of the status bar follow a change between light and dark.

## v0.11.4 (2026-12-27)

Checked before this release was published. On a Samsung Galaxy S9 with a build like the released one: updated from 0.11.3 with the app lock on, where the PIN and the settings were kept and a wrong PIN was refused; Back pressed twice while a new PIN was being saved; the lock turned off, and on again after a restart; the PIN page on its side in German at the largest text, also turned in the middle of a PIN; the main pages opened; the settings saved to a file and taken back. On an Android emulator with a test build: settings saved after Android had ended TalkCtrl behind its file page; settings that can't be read, where no file was written and an earlier one stayed as it was; damaged settings with "Try again" and "Start over"; a damaged lock file, where the PIN still worked, and its copy damaged as well, where TalkCtrl stayed locked; a setting that couldn't be saved; a pretended fingerprint in Android's own prompt, where the switch asked for the PIN first; and "Forgot PIN?" with a real screen lock, which changed nothing until the screen lock was given. **Not tried:** a real finger, "Forgot PIN?" on a phone with a screen lock, a phone with full storage, a connection to a real unit.

### Changed
- **Turning on fingerprint unlock asks for your PIN first.** That way nobody can add their own finger while the app happens to be open. If it is on already, nothing changes.

### Fixed
- **A damaged settings file no longer silently turns your settings back to the standard ones.** TalkCtrl now says that it can't read them, with "Try again" and "Start over", and changes nothing meanwhile. Until then "Hide in screenshots" and "Hide in recent apps" count as on, and the app locks at once when you leave it. TalkCtrl doesn't connect to your unit by itself until they can be read.
- No export is written while the settings can't be read, and one made after Android ended TalkCtrl while you chose the place has your own settings in it, not the standard ones. It also still knows then whether you chose the profiles or the settings.
- "Forgot PIN?" only turns the lock off when the settings are really deleted. When that fails, it says so and the lock stays on.
- A setting that can't be saved, for example because the phone's storage is full, says so. Before, the switch only jumped back.
- Turning the lock off is refused when the app locks at that same moment.
- Back and Cancel no longer leave a PIN page while your PIN is being checked or saved. The page says "Saving…" meanwhile.
- The PIN keys no longer move when a longer message comes or goes.
- After a wrong PIN, some of the keys you had pressed lost their background.
- An export that can't be made leaves no empty file behind.
- The log is only kept while TalkCtrl runs. When Android ended the app while you chose a place for it, a file with only the first line was left. Now nothing is saved then.

### Security
- **A damaged lock file no longer opens the app.** Android reads such a file as an empty one, so TalkCtrl took it for "no app lock". The lock is now saved in two places with a checksum. If one is damaged, the other counts and your PIN keeps working. If both are, the app stays locked.

## v0.11.3 (2026-12-24)

Checked before this release was published, with test builds on a Samsung Galaxy S9: updating from 0.11.2 with the app lock on, the right PIN and a second start, in builds shrunk like the released ones, without a unit. In a debug build: a wrong PIN, the page for a lost key, that trying the PIN there doesn't count as a wrong try, and the digits with the phone on its side. The way back in with a fingerprint or by resetting the lock is the same code as in the other apps of the series; it was not tried in this app itself.

### Fixed
- **"Wrong PIN" for the right PIN after a phone update.** The PIN is checked with a key in the phone's secure hardware, and after a system update some phones can't use that key any more. TalkCtrl now asks the hardware itself. If the key is lost, the lock screen says so, your fingerprint opens it, and you choose a PIN again; your units and settings stay. Without a fingerprint, the phone's screen lock lets you reset the lock and keep everything. If the secure storage only didn't answer, it says that instead, and it doesn't count as a wrong try.
- With the phone on its side, the PIN digits are next to the dots instead of below the edge of the screen.

### Security
- New keys are no longer made in the separate security chip but in the phone's ordinary secure hardware, and a key that still works moves over by itself at the next unlock with the PIN. This gives up some protection against someone who takes the phone apart, for keys that survive a phone update.
- The PIN's key is only replaced after the new copy was read back and opened, and nothing is deleted before that.

## v0.11.2 (2026-12-23)

Checked before this release was published, with test builds on a Samsung Galaxy S9 without a unit: updating from 0.11.1 with a changed setting kept, the button below in four languages at the largest text size, and the search with a made-up unit in place of real Bluetooth: the app's own log shows it stopping when you leave the app, starting again when you come back and stopping when the page is closed. Not tried: a real search and a real unit.

### Fixed
- **"Allow nearby devices" is readable in full at the largest text sizes.** In French the button's text was cut off; it now goes on to a second line.

## v0.11.1 (2026-12-23)

Seen on a Galaxy S9 with the code of this version, without a unit: the update from 0.11.0 with a changed setting kept, and all four tabs opening. That the search stops was only checked in the code, not on a phone.

### Fixed
- **The Bluetooth search kept running after you left the app** from the "Find units" page, which costs battery. It now stops when you leave and starts again when you come back to that page.

## v0.11.0 (2026-12-23)

Seen on a Galaxy S9 with the code of this version, without a unit: the update from 0.10.2 with a changed setting kept, tapping the Unit tab again to go to the top, turning the Bluetooth log on, "Save the log" opening Android's file picker, and the Unit and Settings pages in English dark, German light, French large text and Dutch landscape. Not tried: anything with a unit connected (so also messages in the log and a saved log file), the Radio page's buttons, and turning the phone in the middle of something.

### Added
- **A Bluetooth log for bug reports** (Settings › Help with a problem, off until you turn it on). It keeps the last 500 messages between TalkCtrl and the unit in memory, and saves them to a file you choose. The unit's serial number, name, Bluetooth address and speed-dial number are left out. Nothing is sent, and the log is gone when you turn it off or TalkCtrl closes.
- **Tap the tab you're on to go back to the top** of its page (the side rail in landscape does the same).

### Fixed
- **Largest text sizes:** the names of settings are no longer cut after two lines.
- **Turning the phone** no longer starts the page you were on again.
- **The selected tab's name** in the bottom bar could stay hidden after it hadn't fit once; it now shows whenever there is room.
- **Side rail (landscape, tablets):** tab names keep a margin and end in an ellipsis instead of touching the edge.
- **Radio:** "Turn off" and "Tune to…" are the same height.
- **Settings rows:** a switch's icon has the same tile as the rows around it, and rows that only tell you something show their whole text.
- Text fields ask the keyboard not to learn from what you type.

### Behind the scenes
- Releases are now signed with APK Signature Scheme v3 as well as v2 (same key: installs as an update). Every release build is checked for unexpected permissions, libraries with known vulnerabilities and logging, and the unit tests run before a release is built.

## v0.10.2 (2026-12-15)

Checked on a phone with a debug build before this release was published: Back, the bottom bar, landscape, large text and Dutch. The fix for opening the app from a notification after Android closed it is covered by unit tests only, and the settings switch change is checked in code only.

### Fixed
- **Back tapped twice quickly** on a screen could also close the screen under it and leave an empty screen. Back is now ignored while a screen is still closing, and never closes the first screen.
- **Opening the app from a notification, link, share or shortcut after Android had closed it in the background** could do nothing; the app now takes it. Rotating the screen no longer takes the same one twice.
- **Large text and larger display size:** every tab of the bottom bar stays whole and tappable. The selected tab's name shows only when it fits; the tab keeps its name for TalkBack either way.
- **Landscape:** screens keep clear of the navigation buttons and the camera cutout at the side of the screen; the background still runs edge to edge.
- **Empty and error messages** stay clear of the bottom bar and scroll when large text doesn't fit them on screen, so their button is always reachable.
- **Settings switches** show their whole explanation instead of cutting it after three lines.

## v0.10.1 (2026-12-15)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed
- **The floating tab bar sits lower.** It is now 12 dp above the navigation bar instead of 28 dp, so it sits closer to the bottom edge and covers less of the screen. Everything that floats above it (buttons and pop-up messages) and the room left at the end of lists move down with it, so the gaps stay the same.

### Documentation
- README: the Ctrl series table now lists DiagCtrl, the new offline phone test and report app. Docs only; the app itself is unchanged.
- README: the Ctrl series table now lists AuthCtrl, the new offline two-factor authenticator (TOTP, HOTP, Steam, Yandex and mOTP codes in an encrypted vault, with Aegis-compatible backups). Docs only; the app itself is unchanged.

## v0.10.0 (2026-12-04)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New
- **A hidden easter egg.** Leave the Intercom tab open for two minutes and the crickets come out.

### Changed
- **System fonts only.** The app no longer bundles its own fonts: numbers, IDs and other fixed-width text now use your phone's built-in monospace font, and everything else uses the system font as before. The app is a little smaller too.

## v0.9.0 (2026-12-04)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed
- **New look: Ctrl Tonal.** The background glows are gone. Every screen is built from deep, dark tones in one colour family (soft light ones in light mode), with cards as solid rounded blocks one tone above the background instead of glass.
- **Colours follow your wallpaper.** With "Colour from wallpaper" on (the default), the background, cards, text tones and accent all come from your wallpaper. Turn it off in Settings and the same tones are worked out from the app's own colour instead.
- **Buttons and the selected tab** use the accent: main buttons are filled with it, and the selected tab sits on a soft pill of a deeper accent tone instead of a white (or black) pill.
- **Stronger blur** on the floating tab bar: what scrolls under it is blurred more, and the bar is more see-through. "Reduce transparency" in Settings still makes it solid.
- **Switches** are one solid accent colour when on (no more two-colour gradient).

## v0.8.0 (2026-12-03)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New
- **New look: Ctrl Island.** Cards and settings lists now sit in frosted-glass islands with rounded corners and a thin edge, over a true-black (or light) background with soft glows in two colours. Text inside cards keeps clear of the edges.
- **New app icon.** A drawn headset on a tile that follows your phone's theme: light in light mode, dark graphite in dark mode. With themed icons turned on, it takes your system colours like the other icons.
- **Reduce transparency** (Settings): turns the glass into solid panels and switches off the blur, if you find it easier to read or want to save a little battery.

### Changed
- **Colours from your wallpaper are now on by default.** The accent and the second glow colour come from your wallpaper (Material You). To keep the app's own yellow, turn off "Colour from wallpaper" in Settings; if you had turned it off before, it stays off.
- **Switches** run from the accent into the second colour when on, the knob is white and springs across, and the phone gives a light tick when you flip one.
- **Tab bar**: the floating tab bar is frosted glass that blurs whatever scrolls under it, and the selected tab is a soft tint of the accent instead of a solid white (or black) pill.

## v0.7.2 (2026-12-03)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Fixed

- **Text and icons are readable again.** The previous version made screen backgrounds see-through to show the glow, and on those screens text and icons without their own colour, such as screen titles, list names and top-bar icons, fell back to black on the dark background. They use the theme's text colour again.
- **No more bright blocks in lists.** Every row drew its glow past its own edges, so the rows stacked their glow on top of each other and the top of a list showed a bright, hard-edged block of colour. Each row now draws only its own part of the glow, so the glow looks the same as on the rest of the screen.
- **Labels above the big number are no longer cut off.** The first and last letters of the small labels at the top of the main card (for example the label on the left and the sort order on the right) were clipped by the card's rounded corners, left over from when the card had a box.

## v0.7.1 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Fixed

- **The status bar is no longer black.** The app asked Android to paint the status bar (and the navigation bar) a solid colour, which your phone draws over the app. Both are now see-through, so the accent glow carries on behind the clock and icons, and the gesture bar sits over the app instead of a black strip.
- **The glow on every screen.** Screens, top bars, tab rows and the lock screen used to paint a plain background over the accent glow, so it only showed on some screens, or only behind the status bar. They now draw the same glow, lined up with the rest of the app, so it looks the same everywhere and nothing shows through when a list scrolls under a top bar.
- **A softer status bar over pictures.** The layer behind the clock is now slightly see-through (92%), so over a backdrop or artwork it reads as a soft shade rather than a solid band, while text that scrolls under it stays hidden.

## v0.7.0 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed

- **The Pulse ring on the main screen.** The unit screen now shows its battery inside a glowing ring, with the link status under it.
- **The status bar follows the theme.** The strip behind the clock and icons now shows the app's soft accent glow over its background instead of plain black (or white), and lists scroll softly under it instead of stopping at a hard edge.

## v0.6.0 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed

- **Your phone's own font.** All text now uses your phone's system font (Roboto, or the font your phone maker uses) instead of the bundled Instrument Sans, so the app matches the rest of your phone. Numbers and code keep JetBrains Mono. The app is a little smaller because it no longer carries its own font.
- **A floating tab bar.** The tab bar at the bottom is now a rounded pill only as wide as its tabs, centred, slightly see-through with a soft shadow and no outline. The selected tab is a round white pill (black in light mode) with its name; the others show just their icon.
- **A smaller tab title.** Each tab's title is now 24-point semibold instead of the big bold heading, and sits right under "TalkCtrl", so lists start higher on the screen.
- **Icons in small tiles.** Icons in lists and settings sit in small rounded grey tiles, and grey icons are drawn in the text colour so they're easier to see.

## v0.5.1 (2026-12-02)

Built and checked by CI only: not yet run on a phone when it was published.

### Fixed

- **"Colour from wallpaper" now reaches every control.** With the switch on, standard controls such as loading spinners, text cursors and selections, sliders and date or time pickers also take your wallpaper's colour instead of staying in TalkCtrl's own colour.

## v0.5.0 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New

- **Colour from wallpaper.** A new switch in Settings, "Colour from wallpaper", lets TalkCtrl use your wallpaper's colour (Material You) as its accent instead of its own, for the glow, switches, highlights and anything else in the accent colour. It's off by default; black, white and the rest of the look stay the same.

### Changed

- **No more boxes.** Lists, settings groups, cards and stat tiles no longer sit in grey boxes: everything is straight on the background, separated by spacing and thin lines, like AdCtrl.
- **The big card at the top is no longer a coloured box.** Its big number and text now sit straight on the background in white (black in light mode), with the accent kept for highlights.
- **A simpler header.** The top of each tab shows "TalkCtrl" small and grey instead of the capitalised wordmark.
- **Main buttons are white pills** (black in light mode), like in the other Ctrl apps.

## v0.4.0 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed

- **A new look: Pulse.** TalkCtrl gets the calmer, more modern design that AdCtrl got first, replacing the violet "Signal" look. Dark mode is now pure black with deeper, borderless cards; light mode is a soft cool white. Dark or light still follows your phone.
- **A colour of its own.** TalkCtrl's accent is now yellow instead of violet, so each Ctrl app is easy to tell apart while they all share the same look.
- **A soft glow.** A faint yellow glow sits behind the top of the screen.
- **The selected tab is a white pill** (black in light mode) in the tab bar, instead of a violet one.
- **Main buttons are white pills** (black in light mode) instead of violet rounded rectangles.
- **Rounder controls.** Switches, chips, small buttons and the profile picture are now fully round.
- **A new font.** Text uses Instrument Sans instead of Space Grotesk, and small labels use it too instead of a monospaced font, so the app reads more calmly.
- **Cards no longer have outlines**; they stand out from the background by their colour alone.

## v0.3.2 (2026-11-22)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Fixed

- **A firmware update no longer hangs at the same percentage when a Bluetooth packet doesn't go out.** When Android refused to send one of the update's packets (the Bluetooth stack was still busy, or the link hiccupped), TalkCtrl dropped that packet without noticing and then waited forever for the unit's answer, so the progress stood still until you pressed **Abort**. TalkCtrl now sends the same packet again after half a second, as it already did for the normal control link; if that is refused too, it closes the update link and reports it as lost, so the usual reconnect-and-resume takes over (up to 5 tries, and the unit continues from its own resume point). **This needs a test on a real Cardo unit** (a complete update) before it can be trusted: nothing in it has run on a phone or a unit yet.
- **Starting a firmware update can no longer make TalkCtrl crash or run two transfers at once.** If the update service was started without its details, or a second time while an update was running, Android could close TalkCtrl with a "did not call startForeground" error, and a second start also reset the progress on screen and started a second transfer next to the first. A second start is now ignored while one runs (its notification stays as it was), and a start without details ends cleanly.
- **Loading a large firmware file no longer freezes the screen.** The firmware file (a few MB, at most 64 MB) was read on the main thread when the transfer started; it is now read in the background.

### Security

- **"Forgot PIN?" now asks for your phone's own screen lock first.** Before, anyone holding your unlocked phone could tap **Forgot PIN?** on TalkCtrl's lock screen and reset it to get past the app lock. Now, after you confirm in the dialog, Android shows its own screen-lock prompt (your phone PIN, pattern or password, or a strong fingerprint) and the reset only happens once that succeeds. Cancelling the prompt changes nothing. If your phone has no screen lock, the reset works as before, straight after the confirmation. The dialog text says so in all four languages.
- **Importing a settings file can no longer make the app lock wait longer.** Hide in screenshots and Hide in recent apps could already only be turned on by an import, but the lock timeout was taken from the file as it was, so a file could change "Immediately" into "When TalkCtrl restarts". An import now only uses the file's timeout when it is shorter than yours. The text under the settings file section says so.

## v0.3.1 (2026-11-22)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Removed

- **Export diagnostics.** The "Export diagnostics" row under Unit > Maintenance is gone, with its explanation dialog and the text file it saved (versions, phone model, connection, settings records and the last messages between phone and unit). TalkCtrl also no longer keeps the in-memory list of the last 200 messages to and from the unit that the file was built from. Nothing else changes: firmware update, factory reset, forget unit, the low-battery warning and every other control work as before.
- **Leftover log lines stripped from release builds.** The release build now also removes warning, error and other system-log calls from the code it ships (TalkCtrl itself had none), so nothing ends up in the phone's system log.

## v0.3.0 (2026-11-21)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New

- **TalkCtrl in French and German, following the phone's language.** When your phone is set to French, TalkCtrl now shows in French (polite "vous"); set to German, it shows in German (informal "du"). Every screen, notification and message is translated, including the firmware update, the app lock and the You page. Cardo model names and technical terms (BLE, RFCOMM, VOX, RDS, DMC, Intercom, mesh) stay as they are. Android's per-app language setting (Settings > Apps > TalkCtrl > Language) now lists English, Dutch, French and German, so you can also pick a language for TalkCtrl alone. Not yet tried on a phone.

## v0.2.0 (2026-11-21)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New

- **TalkCtrl in Dutch.** When your phone is set to Dutch, TalkCtrl now shows in Dutch (Belgian Dutch, informal "je"), all screens including the new features above; otherwise it stays in English. There is no language setting in the app: it follows the phone. Cardo model names and technical terms (BLE, RFCOMM, VOX, RDS, DMC) stay as they are.
- **Riding mode.** The Unit tab has a *Riding mode* button while your unit is connected. It opens a screen of eight big buttons you can hit with gloves on: FM on/off, next saved preset, seek down and up, music quieter and louder, mute or unmute your mesh microphone, and end all intercom calls, with a short vibration on each press. The top shows the battery (or that the unit isn't connected), and the FM station with its name if you gave it one. The screen stays on while riding mode is open; Exit or Back leaves it. It only sends the same commands the Radio, Audio and Intercom tabs already send; nothing new is sent to the unit. As on the Intercom tab, the unit doesn't report whether the mesh mic is muted, so the button shows what you last chose here. Not yet tried with a real Cardo unit.
- **Low battery warning.** Settings → Notifications → *Low battery warning* (off until you choose a level: 10, 15, 20 or 30 %) posts a notification "Unit battery at 15 %" when the battery level your unit reports reaches that level and it isn't charging. It warns once per drop, and again only after the unit has charged or come back 5 % above the level, so a level that wobbles doesn't keep warning. It uses the battery reports the unit already sends while TalkCtrl is connected (the app open or in the background, as long as Android keeps TalkCtrl running): it adds no connection of its own and sends nothing to the unit. TalkCtrl asks for permission to show notifications when you turn it on. Not yet tried with a real Cardo unit.
- **Export diagnostics.** Unit tab → Maintenance → *Export diagnostics* saves a text file, where you choose, with what TalkCtrl sees of your unit: TalkCtrl and Android versions and the phone model, the link (BLE or RFCOMM, CAIP version), firmware versions, the USER_CONFIG and VOLUMES records and capabilities as bytes, supported languages and EQ profiles, battery, FM presets and state, and the last 200 messages between phone and unit since connecting (kept in memory only, gone when TalkCtrl closes). It is the quickest way to check on a real unit that TalkCtrl reads it correctly. Personal details are left out: the unit's name, serial number and Bluetooth address, your speed-dial number and your FM station names; messages that carry the name, serial or speed-dial number are stored as just their type and length, before they are even kept in memory. Only the model folder the serial's two-letter prefix points to is included. Nothing is sent anywhere. Not yet tried with a real Cardo unit.
- **Export and import profiles and settings.** Settings → Profiles and settings file. *Export profiles* saves your Solo, Duo and Group profiles in a small JSON file; *Export settings* saves TalkCtrl's own settings (classic Bluetooth fallback, the model picked for firmware updates, the app lock's "lock again" time, Hide in screenshots / Hide in recent apps) and your FM station names. *Import profiles or settings* reads either kind of file, lists exactly what would be replaced, and changes nothing until you tap Replace. The files never hold your unit's Bluetooth address, its name or serial number, or the app lock's PIN or keys. Imported profiles are only stored in TalkCtrl: nothing is sent to the unit until you apply a profile, as before, and a profile that isn't a valid USER_CONFIG + VOLUMES record is skipped. An import can turn Hide in screenshots and Hide in recent apps on but never off, and never changes whether the app lock is on. Not yet tried on a phone.
- **Names for FM presets.** The pencil next to a preset on the Radio tab now also takes a name ("Studio Brussel", "Radio 2"). The preset then shows under that name, and the Radio card shows the name of the station you are listening to when it has one. Names are kept on the phone only, the unit has no place for them, and belong to the frequency: a name follows the station, not the preset number. Changing only the name sends nothing to the unit. Not yet tried with a real Cardo unit.

## v0.1.3 (2026-11-21)

Built and checked by CI only: nothing in this release had been run on a phone when it was published. It is the first release built with the new build tools (Android Gradle Plugin 9, stricter code shrinking), so update over your installed version and check that your data and settings are still there. It has also never been tried with a real Cardo unit.

### Changed

- **Newer build tools; nothing changes in how TalkCtrl looks or works.** TalkCtrl is now built with the current stable toolchain: Android Gradle Plugin 8.13.2 → 9.5.1, Gradle 8.14.3 → 9.9.2 and Compose BOM 2026.06.01 → 2026.09.00 (Compose 1.12.1, Material 3 1.4.0). Kotlin stays at 2.4.21, and every library stays at the version it had (TalkCtrl was already on the versions the newest Ctrl apps use). No library was added, and the app is still Google-free (CI checks it).
- **Compiled against the Android 17 SDK.** Compose 1.12 needs `compileSdk` 37, so that goes from 36 to 37. The Android versions TalkCtrl runs on and targets are unchanged (`minSdk` 35, `targetSdk` 36), so Android treats the app exactly as before.
- **The app is shrunk by a newer R8.** Android Gradle Plugin 9 compiles Kotlin itself (the separate Kotlin Android plugin is gone from the build files) and brings the R8 version that understands Kotlin 2.4. TalkCtrl's own keep rules are unchanged. The newer R8 has stricter defaults than the old one, so the release build needs a check on a phone before the next version is published.
- The checksums Gradle verifies every download against (`gradle/verification-metadata.xml`) were regenerated on CI for the new versions. Built and checked by CI only; not yet run on a phone.

### Security

- **The signing key is no longer available to the build.** Until now the release key and its passwords were present in the same GitHub Actions job that runs Gradle, so any build plugin or library could in principle have read them. The build job now has no secrets at all and produces an unsigned APK. A separate job, which checks out no code and runs no Gradle, signs it with `apksigner`, and then refuses to hand it on unless it is signed by exactly the certificate published in SECURITY.md and README.md and its contents are identical to what the build job made. Releases are signed with the same key and the same signature scheme (v2) as before, so updates install as usual. The app itself is unchanged by this. The release step of the new workflow has not run yet for TalkCtrl: it runs for the first time with the next version.
- **The build checks that the published fingerprint and the enforced one are the same.** If `build.yml`, SECURITY.md and README.md ever disagree about the signing certificate, the build fails.

### Project

- **Builds no longer use a saved Gradle cache, and the Gradle plugin portal is no longer a plugin source.** Other Ctrl apps had builds fail with "Dependency verification failed ... from repository Gradle Central Plugin Repository", and keep failing until the caches were deleted by hand. The cause (found on DateCtrl): with a restored cache Gradle still fetches the plugin files from Maven Central on every build; when Maven Central can't be reached for a moment, Gradle takes the Kotlin plugin "marker" file from the Gradle plugin portal instead, the portal serves a different file under the same name, verification rightly refuses it, and the failed run then saved that state as the cache for every later run. Now every build and the code scan start from a clean Gradle home (a build takes a minute or two longer), and `settings.gradle.kts` lists only Google's Maven and Maven Central for plugins. Dependency verification itself is unchanged and as strict as before. Nothing in the app changed.

## v0.1.2 (2026-11-20)

Built and checked by CI only: nothing in this release had been run on a phone when it was published. It has also never been tried with a real Cardo unit.

### Privacy

- **The app is hidden from screenshots from its very first frame when it opens locked.** The "not in screenshots or screen recordings" protection was switched on a moment after the first frame was drawn, so the very first frame of the lock screen was not covered. It is now set before anything is drawn when the app lock is on (and when "Hide in screenshots" is already known to be on). Nothing changes while the app is open.

### Not changed

- TalkCtrl has no home-screen widgets and no Quick Settings tiles, so there was nothing to remove.
- Nothing in the Bluetooth code, the protocol or the firmware update was touched.

## Project updates (2026-11-19)

### Project

- **The weekly code scan builds again.** The scan on 17 November stopped before compiling anything: the build checks every download against the checksums in `gradle/verification-metadata.xml`, and six small build-description files (the parent files of Guava, JUnit and the Kotlin coroutines and serialization libraries) were missing from that list. They are only fetched when nothing is cached, which is why earlier builds passed. Their checksums, taken from a fresh run of the dependency verification workflow, are now in the list; nothing was removed and verification is as strict as before. No app changes, so no new version.

## v0.1.1 (2026-11-13)

A security and maintenance release. Nothing changes in how you use TalkCtrl.

### Security

- **Firmware transfer:** an unusual request from the unit during an update (asking to skip a huge amount of data) can no longer derail the transfer; TalkCtrl keeps sending from the right place in the file.
- **Firmware files you load are limited to 64 MB**, like downloads from Cardo's server, so picking a huge file by mistake can't fill the phone's storage.
- **Temporary firmware copies are cleaned up:** a failed or cancelled download leaves nothing behind, the copy is removed after a successful update, and leftovers are removed the next time TalkCtrl starts.
- The firmware transfer only ever reads TalkCtrl's own temporary copy of the file.
- The build tool download is now checked against its published checksum.

### Performance

- Updated Jetpack Compose, AndroidX and Kotlin libraries to their current versions.
- Release builds drop debug logging.
## v0.1.0 (2026-11-12)

The first release of TalkCtrl: a private app for Cardo motorcycle intercoms (Packtalk, Freecom X, Spirit), without a Cardo account. **Not yet tested on a real unit**; features that couldn't be confirmed from the Cardo app's code are shown greyed out as "Needs confirming on your unit".

### New

- **Find and connect** to your unit over Bluetooth LE (classic Bluetooth as a fallback in Settings); TalkCtrl remembers it and reconnects when you open the app.
- **Unit tab:** battery and charging, firmware version, rename the unit, serial number (shown on the phone only, after a tap), factory reset with a confirmation.
- **Profiles:** save the unit's volumes and settings as Solo, Duo and Group, and apply one with a tap.
- **Audio tab:** volumes for speaker, intercom, music, phone and FM, music level during intercom, automatic volume, audio profile (EQ), music sharing, phone and intercom together, voice prompts and their language, voice commands, VOX sensitivity and noise gate.
- **Radio tab:** FM on/off, tune to a frequency, seek, scan, auto tune, six presets you can play and edit, region and RDS.
- **Intercom tab:** mesh groups (create, join, add riders, stop, mute, bridge to Bluetooth intercom, delete), Bluetooth intercom channels A, B and C (pair, call, conference, end, reset riders), and the speed dial number.
- **Firmware update:** check Cardo's update server for your model (one anonymous request sending only the model name), read what's new, download the firmware or load a `.bin`, `.fot` or `.tar.gz` file, and install it with Qualcomm's standard GAIA upgrade, with progress, Abort and resume. Only firmware newer than the unit's is accepted, and the unit needs at least 50 % battery. The transfer has not yet been tested on a real unit.
- **App lock** with its own PIN (at least 6 digits) and optional fingerprint unlock, **Hide in screenshots** and **Hide in recent apps**, all off by default.
- **Ctrl / Signal look** in dark and light, following your phone's theme, with layouts for phones, tablets and foldables.
