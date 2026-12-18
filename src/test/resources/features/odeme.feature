# language: tr
Özellik: Ödeme adımı
  Müşteri teslimat bilgilerini tamamlayınca siparişini onaylayabilir

  Geçmiş:
    Diyelim ki "standard_user" kullanıcısıyla mağazaya girdim
    Ve sepetime şu ürünleri ekledim:
      | Sauce Labs Backpack     |
      | Sauce Labs Bolt T-Shirt |
    Eğer ki ödeme adımına geçersem

  Senaryo: Sipariş doğru tutarla tamamlanır
    Eğer ki teslimat bilgisi olarak ad "Deneme", soyad "Müşteri", posta kodu "54000" girersem
    O zaman ara toplam "45.98" dolar olmalı
    Ve genel toplam ara toplam ile verginin toplamına eşit olmalı
    Eğer ki siparişi onaylarsam
    O zaman "Thank you for your order!" onayını görmeliyim

  Senaryo taslağı: Eksik teslimat bilgisiyle devam edilemez
    Eğer ki teslimat bilgisi olarak ad "<ad>", soyad "<soyad>", posta kodu "<posta kodu>" girersem
    O zaman ödemede "<uyarı>" uyarısını görmeliyim

    Örnekler:
      | ad     | soyad   | posta kodu | uyarı                          |
      |        | Müşteri | 54000      | Error: First Name is required  |
      | Deneme |         | 54000      | Error: Last Name is required   |
      | Deneme | Müşteri |            | Error: Postal Code is required |
