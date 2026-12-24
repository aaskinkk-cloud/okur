# Dersler — okur deposu

Kullanıcının düzelttiği hatalardan çıkan kurallar. Oturum başında okunur.

- **Hangi ekran?** "Pop-up", "notun devamı", "tam sayfa" = nota dokununca açılan not sayfası; ana sayfa/kartlar değil. Talep hangi ekrana ait belli değilse 1-2 seçenekle sor; beğenilen başka bir ekrana dokunma. (04.12.2026, 145 geri alındı)
- **Telefonun kendi menüsü** (Kopyala/Yapıştır/Tümünü seç) uygulamadan taşınamaz. Kullanıcı onu taşımak isterse bunu açıkça söyle; uygulamanın kendi çubuğunu yerinden oynatmayı önerme. (05.12.2026, 154 → 155)
- **"Her … için" ifadesi** (ör. "her konu için kapak resmi") tek bir genel öğe değil, öğe başına özellik demektir; kapsamı net değilse (not başına mı, konu başına mı) önce 1-2 ile sor. (11.12.2026, 157 → 158)
- **Mod değişince araç kaybolmasın:** Bir aracı bir modda (ör. kutucuk modu) gizlemek yerine o modda da çalışır hale getir; gizlemek "çalışmıyor" olarak algılanır. (05.12.2026)
- **Kapanışta yazı kaybolmasın:** Giriş kutusunda bekleyen yazı, pencere kapanınca/arka plana geçince kaydedilmeli; boş sayılıp not silinmemeli. (04.12.2026)
- **Kaydırma titremesi:** Yapışkan (sticky) öğenin yüksekliği kaydırmayla değişiyorsa akış yüksekliğini sabit tut (telafi boşluğu + histerezis); yoksa tarayıcının kaydırma sabitlemesi sayfayı geri çeker. (04.12.2026)
- **Doku/desen:** Ekran görüntüsündeki arka plan dokusunu birebir taklit etme; telefonda "çizik çizik" görünebilir. Düz renk varsayılan olsun, doku istenirse ayrı seçenek. (13.12.2026, 159 → 160)
- **Bütçe sırası:** Bütçe bölümlerinde ödenen (işaretli) kalemler üstte, ödenmeyenler daima altta. Diğer listelerde (Hedef, Fındık, Notlar) tamamlananlar altta kalır; Bütçe'yi bunlarla aynı kurala çekme. (15.12.2026, 149 → 164)
- **Satır içi kutu/girdi:** Genel `.inp` kuralının `min-height`/`padding` değerleri özel kutuların içinde de geçerlidir; yan yana kutularda bunları sıfırla, `align-items:stretch` kullan, bölüm kenarına iç boşluk ver. Yeni satırı 360 px + büyük yazıda ölç (kenara yapışma, taşma, kesilen yazı). (15.12.2026, 165 → 166)
- **Sabit büyük yazı:** Tutar gibi uzunluğu değişen alanlara sabit büyük yazı (ör. 30 px) verme; kutuya sığdır (ölç-küçült) ve her temada 360 px + büyük yazıyla uzun değerle dene. (15.12.2026, 167)
- **Kendiliğinden taşıma:** Bir sayfanın kayıtlarını başka bölüme otomatik getirirken neyin geleceğini (tek tek kayıt mı, toplam mı; hangi ay) 1-2 seçenekle önce sor. "Verileri taşı" çoğu zaman özet/toplam demek olabilir. (15.12.2026, 170 → 171)
- **Uzun içerikte düğme:** Uzunluğu değişen metnin (alıntı, zikir, not) işlem düğmeleri metnin altına konmaz; kartın başında, tek satır ve kaydırınca sabit (sticky) olur. Uzun metinle kaydırarak dene. (16.12.2026, 178)
- **Ayar varsayılanı:** Kayıtlı ayar yoksa (sıfırlama, yedekten dönüş) varsayılan, kullanıcının seçtiği/alışık olduğu davranış olmalı; geçiş (migration) bayrağıyla bir kez ayarlanıp varsayılanı eski değerde bırakmak, ayar kaybolunca davranışı geri çevirir. (22.12.2026, Okur üst bant)
- **"Tema" hangi tema?** Okur'da iki tema var: kitaplık/ana sayfa teması (Göl, Turkuaz, Kâğıt…) ve okuma sayfası teması (Sepya, Kindle…). Kullanıcı "ana sayfadaki tema" derse kitaplık temasıdır; emin değilsen 1/2 diye sor. (22.12.2026, 184 → 190)
- **Dokunma kuralı (touch-action) yan etkisi:** Kitap çerçevesinde `touch-action:pan-y` sürüklemeden sonraki dokunuşu ~1 sn yutuyor. Tarayıcı hareketini kapatmak için yatay touchmove'da preventDefault kullan; sürükleme değişince "sürükle + hemen dokun" sırasını eski sürümle karşılaştırarak dene. (23.12.2026, 195)
- **Kapak yerleşimi:** Kullanıcı bir pencereye kitap kapağı isterse küçük resim değil, başlığın üstünde büyük kapak bekler; pencere tam ekran olabilir. (23.12.2026, 197 → 198)
- **popstate sırası:** Window'da capture ile önce çalışmayı bekleme; popstate dinleyicileri kayıt sırasıyla çalışır. Geri tuşunu kesecek dinleyici okuyucununkinden önce kaydedilmeli. (23.12.2026, 198)
- **Klavye kendiliğinden açılmasın:** Bakıp geçilen (kapak, bilgi) ekranlarda yazı kutusuna otomatik odaklanma; klavye yalnız kutuya dokununca çıksın. Ahmet'in telefonunda klavye görünen alanı küçültmüyor, sayfayı itiyor; yalnız visualViewport'a güvenme. (24.12.2026, 199 → 200)
- **Yeni tasarım onayı:** Bir ekranın görünümü yenilenecekse önce örnek görsel gösterilir, onaydan sonra uygulanır. (24.12.2026)
- **Üst menü ve ön kamera:** Ahmet'in telefonunda ön kamera ortada ve üst menünün üstüne geliyor. Düğmeleri sığdırmak için sıkıştırma; ilk ve son düğme sabit, ortası kayan band olsun ve her genişlikte kayma payı kalsın. (24.12.2026, 200 → 202)
