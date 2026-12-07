# BPMusic (Android) HCI TA06 and TA07 Assignment

Jetpack Compose + Material 3 version of the BPMusic Figma design. It has all 11 frames, linked with Navigation Compose.

## Open and run
1. Unzip, then in Android Studio choose **File → Open** and select the `BPMusic` folder.
2. Let Gradle sync. If Android Studio offers to upgrade the Android Gradle Plugin, accepting is fine.
3. Pick a phone emulator or device and press **Run**. The design was drawn at 412 × 917, which is close to a Pixel 7/8.

Each screen file has `@Preview`s, so you can also see screens in the Split/Design view without running the app.

## Where things are
| File | What's in it |
|---|---|
| `ui/theme/Theme.kt` | Colours (M3 tokens from the Figma file), Inter font, text styles |
| `ui/components/Components.kt` | Top bar, heart shape, big button, cards, genre tab, BPM slider, run post |
| `ui/screens/HomeAndMenuScreens.kt` | Home, Run Menu |
| `ui/screens/RunSetupScreens.kt` | Run By Time / Distance, Intervals, Recent Runs |
| `ui/screens/RunScreens.kt` | Active Run (live timer), End of Run |
| `ui/screens/InfoScreens.kt` | My Stats, Friends, Music |
| `ui/navigation/BPMusicApp.kt` | Routes and the tap-through flow |

Images are in `res/drawable`, and Inter (SIL Open Font License) is in `res/font`.
