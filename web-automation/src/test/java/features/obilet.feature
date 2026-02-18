Feature: OBilet Test

  Background: Sayfayı aç
    * Obilet uygulamasını aç
    * "Anasayfa" sayfasını gör

  Scenario: Otobüs bileti Satın Alma
    * "Nereden" elementine tıkla
    * "Nereden" elementine "İstanbul Anadolu" değerini yaz
    * "İstanbul Anadolu" elementine tıkla
    * "Nereye" elementine tıkla
    * "Nereye" elementine "Ankara" değerini yaz
    * "Ankara" elementine tıkla
    * "Ara" elementine tıkla
    * "Popup Kapat" elementini 5 saniye içinde görürsen tıkla
    * "Listedeki İlk Sefer" elementine tıkla
    * "Erkek için boş koltuk" elementine tıkla
    * "Erkek" elementine tıkla
    * "Sefer Saati" elementine ait metni al ve "SeferSaati" key ile kaydet
    * "Sefer Ücreti" elementine ait metni al ve "SeferUcreti" key ile kaydet
    * "Onayla ve Devam Et" elementine tıkla
    * "Paket Seçmeden Devam Et" elementini 5 saniye içinde görürsen tıkla
    * "Sepet Total Ücret" elementinin değerinin "SeferUcreti" key değerini içerdiği kontrol edilir
    * "Sepet Sefet Saati" elementinin değerinin "SeferSaati" key değerini içerdiği kontrol edilir

  Scenario: Otel Filtreleme/Sıralama Kontrolü
    * "Otel" elementine tıkla
    * "Otel Arama" elementine tıkla
    * "Otel Arama" elementine "İstanbul" değerini yaz
    * "İstanbul" elementine tıkla
    * "Ara" elementine tıkla
    * "Yarım Pansiyon" elementine tıkla
    * "Yarım Pansiyon Filtreli" elementinin sayfada olduğunu kontrol et
    * "Sırala" elementine tıkla
    * "Fiyat (Düşükten Yükseğe)" elementine tıkla
    * "Modal Kapat" elementini 5 saniye içinde görürsen tıkla
    * Otel fiyatlarının sıralı geldiği kontrol edilir