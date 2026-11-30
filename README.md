# 📰 News Now

**News Now** is an Android application that fetches and displays the latest news using the News API.

---

## 📹 Demo




https://github.com/user-attachments/assets/38393635-6dff-47c6-a704-9a9e0e82cd3d

---

## 🏛️ Architecture & Project Structure

The project follows clean **Model-View-ViewModel (MVVM)** architectural principles:

```text
com.example.newsnow/
├── model/           # Data & Repository layer (NewsRepository, NewsRepositoryImpl)
├── view/            # Jetpack Compose UI (HomePage, NewsArticlePage, NewsUiState)
├── viewmodel/       # StateFlow and ViewModel state management (NewsViewModel)
├── navigation/      # Type-safe Compose navigation routes (Route.kt)
├── util/            # Constants & BuildConfig wrappers (Constant.kt)
└── MainActivity.kt  # Activity host
```

---

## 🚀 Getting started  

### Prerequisites  
- [Android Studio](https://developer.android.com/studio)
- Android SDK version 26 or higher
- Your own [API key](https://newsapi.org/account)

### Installation  

1. **Clone the Repository**:
   ```bash
   git clone https://github.com/taramenjakmaksimovic/news-now.git
   ```

2. **Open in Android Studio**:  
   Select "Open an Existing Project" and navigate to the cloned directory.

3. **Set your API key**:  
   Add your News API key to `local.properties` in the root folder of the project:
   ```properties
   NEWS_API_KEY=YOUR_API_KEY_HERE
   ```

4. **Run the app**:  
   Select your emulator or connected device and click the **Run** button.

---

## 👾 Technologies
- Kotlin
- Jetpack Compose
- [News API](https://newsapi.org/)
- [Coil library](https://github.com/coil-kt/coil)
- [Android Jetpack's Navigation](https://developer.android.com/guide/navigation)
- [Serialization library](https://kotlinlang.org/docs/serialization.html)
- [Android Studio](https://developer.android.com/studio)
