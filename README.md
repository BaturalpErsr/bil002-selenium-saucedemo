# BIL 002 Kısım 2: Selenium + Cucumber

[saucedemo.com](https://www.saucedemo.com) üzerinde uçtan uca arayüz testleri.

**Neden bu site?** Otomasyon alıştırması için yayımlanmış, demo hesaplarını giriş sayfasında kendisi veriyor ve öğelerinde kararlı `data-test` öznitelikleri var. Gerçek hesap ya da ödeme gerekmiyor.

## Test edilen akışlar

| Dosya | Akış | Senaryo (örneklerle) |
|---|---|---|
| `giris.feature` | Giriş, hatalı giriş, yetkisiz erişim, çıkış | 7 |
| `sepet.feature` | Sepete ekleme, çıkarma, sıralama | 5 |
| `odeme.feature` | Sipariş tamamlama, tutar denetimi, eksik bilgi | 4 |

## Çalıştırma

Gerekenler: JDK 17, Maven 3.8+, Chrome. Sürücüyü Selenium Manager kendisi bulur.

```bash
mvn test                      # tarayıcı penceresi açılmadan
mvn test -Dheadless=false     # tarayıcıyı izleyerek
```

Chrome standart konumda değilse `CHROME_BIN` ortam değişkeniyle yolu verin. Rapor `target/cucumber.html` dosyasına yazılır; başarısız senaryoların ekran görüntüsü rapora eklenir.

## Yapı

- `pages/`: sayfa nesneleri. Öğe konumları ve beklemeler yalnızca burada.
- `stepdefs/`: Gherkin adımları. Sayfa metotlarını çağırır, doğrulama yapar.
- `destek/Tarayici`: senaryo başına tarayıcı açar, kapatır.
- `runner/CucumberTestRunner`: JUnit 5 koşucusu.
