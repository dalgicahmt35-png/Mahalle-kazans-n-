# Mahalle Kazansın

Mahalle esnafını yakın çevresindeki kullanıcılarla buluşturan Android uygulaması.

## Sürüm 0.2.0 – arayüz ve etkileşim prototipi

- Premium lacivert / turuncu / sarı görsel dil
- Yenilenmiş keşfet ekranı, kampanya kartları ve mesafe seçimi
- Örnek kampanyalar ve öğrenciye özel fırsat etiketi
- Hafıza eşleştirme oyunu, hamle sayacı ve ilerleme göstergesi
- Oyun tamamlanınca demo reklam adımı ve örnek kupon ekranı
- Esnaf için ücretsiz kampanya oluşturma formu ve fiyat doğrulaması
- Alt gezinme: Keşfet, Oyunlar, Esnaf, Kuponlar

## APK derleme

GitHub Actions içindeki **Android Debug APK** iş akışı, `main` dalına push ile otomatik çalışır veya Actions sayfasından manuel başlatılabilir. Çıktı, ilgili çalışmanın **Artifacts** bölümünde `mahalle-kazansin-debug-apk` adıyla bulunur.

## Henüz prototip / entegrasyon bekleyenler

Bu sürüm, arayüz ve cihaz içi etkileşim prototipidir. Aşağıdakiler henüz canlı servis değildir:

- Gerçek GPS ve Android konum izni akışı
- Gerçek kullanıcı / işletme kaydı ve kimlik doğrulama
- Sunucu, veritabanı ve canlı kampanya yayını
- Gerçek ödüllü reklam SDK'sı
- Tek kullanımlık, sunucuda doğrulanan QR / kupon sistemi
- Harita, bildirimler ve analitik

Örnek kampanya adları, fiyatlar, mesafeler ve kupon kodu demo verileridir; gerçek işletme teklifi olarak değerlendirilmemelidir.

## Teknoloji

- Kotlin
- Jetpack Compose
- Material 3
- Gradle / Android Gradle Plugin
