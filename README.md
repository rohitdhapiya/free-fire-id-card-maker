# Game ID Maker

An Android app for creating stylish gaming profile ID cards from screenshots.

## Game modes
- Free Fire ID Card
- BGMI ID Card

## Current implementation
- Native Kotlin Android project structure
- Custom dark gaming-style home screen
- Free Fire and BGMI mode cards
- Scrollable layout for smaller screens
- Android build workflow configured with GitHub Actions

## Planned creation flow
1. Choose Free Fire or BGMI.
2. Select a profile screenshot using Android Photo Picker.
3. Detect visible profile details on-device with ML Kit OCR.
4. Review and correct the extracted player name, UID, level, likes and rank.
5. Choose a built-in card template.
6. Render the card locally with Android Canvas/Bitmap.
7. Save as PNG/JPG and share.

## Technology and privacy
- Kotlin and native Android views
- On-device ML Kit Text Recognition
- Android Canvas and Bitmap rendering
- Android Photo Picker and MediaStore
- No game login/password collection
- No paid image-generation API or mandatory card-generation server

OCR accuracy can vary with screenshot quality. Users will be able to correct extracted details before exporting.

## Build status
The initial Android project and home screen are in place. The APK has not yet been built or tested. The next implementation stages are screenshot selection, OCR review, card templates, image export and build verification.

## Disclaimer
Game ID Maker is an independent fan-made utility and is not affiliated with, endorsed by, or sponsored by Garena or KRAFTON. Free Fire, BGMI and related marks belong to their respective owners.
