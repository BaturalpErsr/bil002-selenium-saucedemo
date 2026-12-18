# language: tr
Özellik: Ürün listesi ve sepet
  Müşteri ürünleri sıralar, sepetine ekler ve vazgeçtiklerini çıkarır

  Geçmiş:
    Diyelim ki "standard_user" kullanıcısıyla mağazaya girdim

  Senaryo: Eklenen ürünler sepette görünür
    Diyelim ki sepetime şu ürünleri ekledim:
      | Sauce Labs Backpack   |
      | Sauce Labs Bike Light |
    O zaman sepet rozetinde "2" yazmalı
    Eğer ki sepetime gidersem
    O zaman sepetimde yalnızca şu ürünler olmalı:
      | Sauce Labs Backpack   |
      | Sauce Labs Bike Light |

  Senaryo: Vazgeçilen ürün sepetten çıkarılır
    Diyelim ki sepetime şu ürünleri ekledim:
      | Sauce Labs Onesie        |
      | Sauce Labs Fleece Jacket |
    Eğer ki sepetime gidersem
    Ve sepetten "Sauce Labs Onesie" ürününü çıkarırsam
    O zaman sepetimde yalnızca şu ürünler olmalı:
      | Sauce Labs Fleece Jacket |
    Ve sepet rozetinde "1" yazmalı

  Senaryo taslağı: Ürünler fiyata göre sıralanır
    Eğer ki ürünleri "<seçenek>" seçeneğiyle sıralarsam
    O zaman fiyatlar <yön> sırada listelenmeli

    Örnekler:
      | seçenek             | yön    |
      | Price (low to high) | artan  |
      | Price (high to low) | azalan |

  Senaryo: Ürünler ada göre tersten sıralanır
    Eğer ki ürünleri "Name (Z to A)" seçeneğiyle sıralarsam
    O zaman ürün adları azalan sırada listelenmeli
