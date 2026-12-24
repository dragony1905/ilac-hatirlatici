<p align="center">
  <img src="docs/banner.svg" alt="İlaç Hatırlatıcı — İlacını saatinde al, gerisini bize bırak." width="100%">
</p>

<p align="center">
  <a href="https://github.com/dragony1905/ilac-hatirlatici/releases/latest/download/IlacHatirlatici.apk">
    <img src="docs/download.svg" alt="APK'yı indir — Android 8.0+ · ücretsiz" width="420">
  </a>
  <br>
  <a href="https://github.com/dragony1905/ilac-hatirlatici/releases/latest/download/IlacHatirlatici.apk"><b>⬇️ IlacHatirlatici.apk dosyasını indir</b></a>
  &nbsp;·&nbsp;
  <a href="https://github.com/dragony1905/ilac-hatirlatici/releases/latest">Tüm sürümler</a>
</p>

<p align="center">
  <a href="https://github.com/dragony1905/ilac-hatirlatici/actions/workflows/build.yml"><img src="https://img.shields.io/github/actions/workflow/status/dragony1905/ilac-hatirlatici/build.yml?branch=main&style=flat-square&label=derleme" alt="Derleme durumu"></a>
  <img src="https://img.shields.io/badge/Android-8.0%2B-3DDC84?style=flat-square&logo=android&logoColor=white" alt="Android 8.0+">
  <img src="https://img.shields.io/badge/Kotlin-Material%203-7F52FF?style=flat-square&logo=kotlin&logoColor=white" alt="Kotlin · Material 3">
  <img src="https://img.shields.io/badge/internet%20izni-yok-0D9488?style=flat-square" alt="İnternet izni yok">
</p>

<p align="center">
  İlacını saatinde al, aldığını tek dokunuşla işaretle, kaçırırsan istersen aileni haberdar et.<br>
  <sub>Reklam yok · hesap yok · internet yok · veriler sadece telefonunda</sub>
</p>

---

## ✨ Özellikler

<p align="center">
  <img src="docs/features.svg" alt="Özellikler: saatinde hatırlatma, bildirimden işaretleme, Bugün ekranı, aileye haber ver, stok ve geçmiş, veriler telefonda" width="100%">
</p>

| | |
|---|---|
| ⏰ **Saatinde hatırlatma** | Her ilaç için istediğin saatler ve günler. Bildirim alarm sesiyle çalar, telefon uykudayken bile gelir. |
| ✅ **Bildirimden işaretle** | Bildirimdeki **Aldım**, **10 dk sonra** (erteleme süresi ayarlardan değişir) ve **Atla** butonları. Uygulamayı açmana gerek yok. |
| 📊 **Bugün ekranı** | Günün dozları, ilerleme halkası, sıradaki doz ve son 7 günün uyum yüzdesi. |
| 🔔 **Kaçırılan doz uyarısı** | Ayarladığın süre içinde işaretlenmeyen doz "kaçırıldı" sayılır ve seni uyarır. |
| 👨‍👩‍👧 **Aileye haber ver** *(isteğe bağlı)* | Kaçırılan dozda telefonun paylaşım menüsünü hazır bir mesajla açar. Sen göndermeden hiçbir şey gitmez, SMS izni gerekmez. |
| 💊 **Stok takibi** | Kalan hap sayısını gir, her aldığında azalsın, bitmek üzereyken uyarsın. |
| 🗓️ **Geçmiş** | Gün gün alınan, atlanan ve kaçırılan dozlar. |
| 🌍 **Türkçe ve İngilizce** | Ayarlardan dil değiştirilebilir. |
| 🌙 **Koyu tema** ve **cam görünüm** | Yavaşça hareket eden renkli arka plan üstünde buzlu cam kartlar ve yüzen cam alt menü. |
| 🎨 **Tema seçimi** | Sistem, Açık, Koyu, düz Siyah (AMOLED) ve düz Beyaz mod; 5 renk teması: Turkuaz, Okyanus, Lavanta, Gül, Gün batımı. |
| 💊 **İlaç türleri** | Tablet, kapsül, şurup, damla, iğne, krem, inhaler ve vitamin için ayrı ince çizgili simgeler. |
| ✍️ **Modern görünüm** | Inter yazı tipi, iOS tarzı anahtar ve segment seçiciler, basınca hafif titreşim ve küçülme efekti. |

> Yukarıdaki görsel bir tanıtım çizimidir, uygulamadan alınmış ekran görüntüsü değildir.

## 🔒 Gizlilik ve izinler

Uygulama sadece hatırlatma için gereken izinleri ister. **SMS, rehber, konum, erişilebilirlik ve internet izni yoktur.** Tüm veriler telefonunda kalır.

| İzin | Neden |
|---|---|
| Bildirim göstermek | Hatırlatmaları göstermek için |
| Tam zamanlı alarm | Bildirimin tam saatinde gelmesi için |
| Açılışta başlat | Telefon yeniden başlayınca alarmları tekrar kurmak için |
| Titreşim | Hatırlatmada titremek için |

## 📲 Kurulum

1. **[APK'yı indir](https://github.com/dragony1905/ilac-hatirlatici/releases/latest/download/IlacHatirlatici.apk)** (ya da [son sürüm sayfasından](https://github.com/dragony1905/ilac-hatirlatici/releases/latest) `IlacHatirlatici.apk` dosyasını seç).
2. İnen dosyayı aç. "Bilinmeyen kaynaklardan yükleme" sorulursa izin ver.
3. Uygulamayı açınca bildirim iznine **İzin ver** de.
4. **İlaç ekle** ile ilk ilacını ekle.
5. Ayarlardaki **Deneme hatırlatması gönder** ile bildirimin geldiğini kontrol et.

> 💡 Xiaomi, Huawei, Oppo gibi telefonlarda hatırlatmalar gecikirse: Ayarlar → Uygulamalar → İlaç Hatırlatıcı → Pil → **Kısıtlama yok**.

## 🛠️ Geliştirme

`main` dalına her gönderimde GitHub Actions APK'yı derler ve [Releases](https://github.com/dragony1905/ilac-hatirlatici/releases/latest) bölümüne `son-surum` etiketiyle koyar.

```
app/src/main/java/com/dragony/ilachatirlatici/
├── data/    İlaç ve doz kayıtları
├── alarm/   Alarm kurma, bildirimler, butonlar, yeniden başlatma
└── ui/      Ekranlar ve arayüz
```

Kendin derlemek için JDK 17 ve Android SDK kurulu olsun:

```bash
gradle assembleDebug
```

---

<details>
<summary><b>🇬🇧 English</b></summary>

<br>

**Pill Reminder** reminds you to take your medicines on time.

**[⬇️ Download the APK](https://github.com/dragony1905/ilac-hatirlatici/releases/latest/download/IlacHatirlatici.apk)** · [All releases](https://github.com/dragony1905/ilac-hatirlatici/releases/latest) · Android 8.0+ · free

**Features**

- Reminders at the times and days you choose, with alarm sound, even when the phone is asleep
- **Taken / 10 min later (snooze, adjustable) / Skip** buttons right in the notification
- Today screen with a progress ring, next dose and your last-7-days adherence %
- Missed-dose alert after a delay you set
- Optional "Tell family" button on missed doses: opens your phone's share sheet with a ready text. Nothing is sent automatically and no SMS permission is needed
- Pill stock tracking with low-stock warning
- History, Turkish and English (switch in Settings)
- Theme picker: System / Light / Dark / pure Black (AMOLED) / pure White, and 5 color themes
- Medicine types with their own line icons (tablet, capsule, syrup, drops, injection, cream, inhaler, vitamin)
- Inter font, iOS-style switches and segmented controls with haptics
- Frosted glass cards over a slowly moving colorful background, with a floating glass bottom bar

**Privacy:** only notification, exact alarm, start at boot and vibrate permissions. No SMS, contacts, location, accessibility or internet. Your data stays on your phone.

**Install**

1. Download `IlacHatirlatici.apk` and open it.
2. Allow installing from unknown sources if asked.
3. Allow notifications.
4. Add your first medicine.
5. Use **Send a test reminder** in Settings to check that notifications arrive.

On Xiaomi, Huawei or Oppo phones, set the app's battery option to **No restrictions** if reminders are late.

**Build:** JDK 17 + Android SDK, then `gradle assembleDebug`. GitHub Actions builds every push to `main` and publishes the APK as the latest release.

</details>

<p align="center"><sub>Kotlin · Material 3 · Android 8.0+</sub></p>

<p align="center"><sub>Yazı tipi: <a href="docs/INTER-FONT-LICENSE.txt">Inter</a> (SIL Open Font License 1.1)</sub></p>
