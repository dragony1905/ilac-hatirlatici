<p align="center">
  <img src="docs/banner.svg" alt="İlaç Hatırlatıcı" width="100%">
</p>

<p align="center">
  <a href="../../releases/latest"><img src="https://img.shields.io/badge/APK-indir-0D9488?style=for-the-badge&logo=android&logoColor=white" alt="APK indir"></a>
  <a href="../../actions"><img src="https://img.shields.io/github/actions/workflow/status/dragony1905/ilac-hatirlatici/build.yml?style=for-the-badge&label=derleme" alt="Derleme"></a>
  <img src="https://img.shields.io/badge/Android-8.0%2B-3DDC84?style=for-the-badge&logo=android&logoColor=white" alt="Android 8+">
  <img src="https://img.shields.io/badge/Kotlin-Material%203-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin">
</p>

<p align="center">
  <b>İlacını saatinde al, aldığını tek dokunuşla işaretle, kaçırırsan aileni haberdar et.</b><br>
  Reklam yok, hesap yok, internet yok. Verilerin sadece senin telefonunda kalır.
</p>

---

## ✨ Özellikler

| | |
|---|---|
| ⏰ **Saatinde bildirim** | Her ilaç için istediğin kadar saat ve gün. Bildirim alarm sesiyle çalar, telefon uykudayken bile gelir. |
| ✅ **Tek dokunuşla işaretle** | Bildirimdeki **Aldım**, **10 dk sonra** ve **Atla** butonları. Uygulamayı açmana gerek yok. |
| 📊 **Bugün ekranı** | Günün dozları, ilerleme halkası, sıradaki doz ve son 7 günün uyum yüzdesi. |
| 🔔 **Kaçırılan doz uyarısı** | Belirlediğin süre içinde işaretlenmeyen doz "kaçırıldı" sayılır ve seni uyarır. |
| 👨‍👩‍👧 **Aileye haber ver** | Kaçırılan dozda "Haber ver" butonu, hazır bir mesajla WhatsApp gibi uygulamaları açar. Sen göndermeden hiçbir şey gitmez. |
| 💊 **Stok takibi** | Kalan hap sayısını gir, her aldığında azalsın, bitmek üzereyken haber versin. |
| 🗓️ **Geçmiş** | Gün gün alınan, atlanan ve kaçırılan dozlar. |
| 🌍 **Türkçe ve İngilizce** | Telefon diline göre açılır, ayarlardan değiştirilebilir. |
| 🌙 **Koyu tema** | Telefonun temasına uyar. |

## 🔒 Gizlilik ve izinler

Uygulama sadece hatırlatma için gereken izinleri ister. **SMS, rehber, konum, erişilebilirlik ya da internet izni yok**, bu yüzden Play Protect'e takılmaması gerekir.

| İzin | Neden |
|---|---|
| Bildirim göstermek | Hatırlatmaları göstermek için |
| Tam zamanlı alarm | Bildirimin tam saatinde gelmesi için |
| Açılışta başlat | Telefon yeniden başlayınca alarmları tekrar kurmak için |
| Titreşim | Hatırlatmada titremek için |

## 📲 Kurulum

1. Bu sayfada **[Releases → son sürüm](../../releases/latest)** bölümüne gir.
2. **`IlacHatirlatici.apk`** dosyasını telefonuna indir.
3. Dosyayı aç. "Bilinmeyen kaynaklardan yükleme" sorulursa izin ver.
4. Uygulamayı açınca bildirim iznine **İzin ver** de.
5. **İlaç ekle** ile ilk ilacını ekle. Ayarlardaki **Deneme hatırlatması gönder** ile bildirimi deneyebilirsin.

> 💡 Xiaomi, Huawei, Oppo gibi telefonlarda hatırlatmalar gecikirse: Ayarlar → Uygulamalar → İlaç Hatırlatıcı → Pil → **Kısıtlama yok**.

## 🛠️ Nasıl derleniyor?

Her `main` dalına gönderimde GitHub Actions APK'yı derler ve **Releases** bölümüne `son-surum` olarak koyar. APK her seferinde aynı anahtarla imzalanır, böylece yeni sürümü eskisinin üstüne kurabilirsin.

```
app/src/main/java/com/dragony/ilachatirlatici/
├── data/      İlaç ve doz kayıtları (telefonda JSON)
├── alarm/     Alarm kurma, bildirimler, butonlar, yeniden başlatma
└── ui/        Bugün, İlaçlarım, Geçmiş, İlaç düzenleme, Ayarlar
```

Kendin derlemek istersen: JDK 17 ve Android SDK ile `gradle assembleDebug`.

---

<details>
<summary>🇬🇧 English</summary>

**Pill Reminder** reminds you to take your medicines on time.

- Reminders at any times and days you choose, with alarm sound, even in sleep mode
- **Taken / Snooze / Skip** buttons right in the notification
- Today screen with a progress ring, next dose and your 7-day score
- Missed dose alerts, with an optional "Tell family" button that opens your messaging apps with a ready text (nothing is sent automatically)
- Pill stock tracking with low stock warnings
- History, dark theme, Turkish and English

No ads, no account, no internet permission. All data stays on your phone.

**Install:** download `IlacHatirlatici.apk` from [Releases](../../releases/latest) and open it on your phone.

</details>

<p align="center"><sub>Kotlin · Material 3 · Android 8.0+</sub></p>
