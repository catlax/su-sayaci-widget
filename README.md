# Su Sayacı Android Widget

Android ana ekranında o gün içilen su bardak sayısını gösteren ve `+` / `−` butonlarıyla hızlıca güncelleyebileceğiniz sade bir widget uygulaması.

## Özellikler

- Günlük bardak sayısını büyük ve okunaklı gösterme
- `+` ve `−` butonlarıyla anlık artırma/azaltma (minimum `0`)
- Tarih değiştiğinde otomatik sıfırlama (arka plan servisi/alarmı gerektirmez)
- Açık/koyu tema ve Material You dinamik renk desteği (`GlanceTheme`)
- `4×1` (standart) ve `2×2` (kompakt) widget boyutlarına duyarlı düzen

## Teknoloji Yığını

- Kotlin 2.0.21
- Jetpack Glance (`androidx.glance:glance-appwidget:1.1.1`, `androidx.glance:glance-material3:1.1.1`)
- DataStore Preferences (`androidx.datastore:datastore-preferences:1.1.1`)
- JUnit 4 (`junit:junit:4.13.2`)
- Android `minSdk = 21`, `compileSdk = 35`, `targetSdk = 35`

## Proje Yapısı

```text
water-widget/
├── settings.gradle.kts
├── build.gradle.kts
└── app/
    ├── build.gradle.kts
    └── src/
        ├── main/
        │   ├── AndroidManifest.xml
        │   ├── java/com/example/waterwidget/
        │   │   ├── WaterState.kt            # Günlük sıfırlama ve +/- mantığı
        │   │   ├── WaterWidgetStore.kt      # DataStore anahtarları ve tarih yardımcısı
        │   │   ├── WaterActions.kt          # + ve − ActionCallback işleyicileri
        │   │   ├── WaterWidget.kt           # 4×1 ve 2×2 Glance widget arayüzü
        │   │   └── WaterWidgetReceiver.kt   # AppWidget alıcısı
        │   └── res/
        │       ├── values/strings.xml
        │       └── xml/water_widget_info.xml
        └── test/
            └── java/com/example/waterwidget/
                └── WaterStateTest.kt        # Birim testler
```

## Kurulum ve Çalıştırma

1. Android Studio'da **`water-widget/`** klasörünü açın.
2. Gradle senkronizasyonunun tamamlanmasını bekleyin.
3. Bir Android cihaz veya emülatöre yükleyip çalıştırın.
4. Ana ekrana uzun basıp **Widget'lar → Su Sayacı** seçeneğini sürükleyip bırakın.
