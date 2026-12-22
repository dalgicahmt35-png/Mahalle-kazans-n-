# Mahalle Kazansın

Mahalle esnafını yakın çevresindeki kullanıcılarla buluşturan Android uygulaması.

## İlk Android prototipi
- Yakındaki kampanyalar için 1–3 km mesafe seçimi
- Normal fiyat / indirimli fiyat kampanya kartları
- Öğrenciye özel kampanya seçeneği
- Çarkıfelek ödül akışı (demo)
- Reklam sonrası kupon açma akışı (demo)
- Esnaf için ücretsiz kampanya oluşturma formu
- Ödül ve QR ekranı (demo)

## APK derleme
GitHub Actions içindeki **Android Debug APK** iş akışı, push ile veya Actions sayfasından manuel başlatıldığında debug APK üretir. Çıktı, ilgili çalışmanın **Artifacts** bölümünde `mahalle-kazansin-debug-apk` adıyla bulunur.

## Henüz demo olan / bağlanması gereken servisler
Gerçek GPS ve Android konum izin akışı, kullanıcı ve işletme hesapları, sunucu/veritabanı, gerçek ödüllü reklam SDK'sı, güvenli tek kullanımlık QR/kupon doğrulaması ve canlı kampanya verileri sonraki geliştirme aşamalarıdır.

## Teknoloji
- Kotlin
- Jetpack Compose
- Material 3
- Gradle / Android Gradle Plugin
