# Free Fire ID Card Maker

An Android application for creating polished gaming profile ID cards from screenshots.

## Game modes

- **Free Fire ID Card**
- **BGMI ID Card**

## Planned user flow

1. Choose Free Fire or BGMI.
2. Select a profile screenshot with Android's system Photo Picker.
3. Read visible profile details on-device (player name, UID, level, likes, rank, when present).
4. Review and correct the extracted details.
5. Choose from multiple built-in card templates.
6. Render the card locally and save it as a PNG or JPG image.
7. Share the finished card.

## Technology

- Kotlin and native Android
- On-device OCR using ML Kit Text Recognition
- Android Canvas and Bitmap for template rendering
- Android Photo Picker for selected-image access
- MediaStore for saving exported images

## Privacy and cost

The intended design processes screenshots and renders cards on-device. No game login, password, paid image-generation API, or card-generation server is required. OCR accuracy depends on screenshot quality; users can edit extracted fields before export.

## Project status

Initial project setup. Source code and APK build are not complete yet.

## Disclaimer

This is an independent fan-made utility and is not affiliated with, endorsed by, or sponsored by Garena or KRAFTON. Free Fire, BGMI, and related marks belong to their respective owners.
