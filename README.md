# Okur & Bütçe








## 229 (30.12.2026) · Okur: alt menüde bütün simgeler tek satırda
- Yatay okuma ve Notlar düğmeleri kaydırma çubuğunun yanından alttaki simge satırına indi (dikey telefon görünümü). Üst satırda yalnız konum, kaydırma çubuğu ve yüzde kaldı; çubuk uzadı.
- Satır, görünen simge sayısına göre eşit aralıkla dağılır; ileride sığmazsa fazlası üst satıra alınabilir. Yatay ve bilgisayar görünümü değişmedi.

## 228 (29.12.2026) · Okur: okuma süresi sayacı yüzdenin üstüne binmiyor
- **Kök neden:** sayaç ekranın sağ alt köşesine sabitti; yüzde aynı yere sonradan eklenen alt bilgi satırındaydı.
- Sayaç artık o satırın parçası: yüzdenin hemen solunda, aynı yazı boyu ve hizada. Menü açıkken menünün, seslendirme çubuğu görünürken çubuğun üstünde durur. Bilgisayar görünümünde de alt satırdadır.
- Sayaca dokunmak sayfayı çevirmez; 3 sn basılı tutunca erken açma sürüyor. Yeni APK gerekmez.

## 227 (29.12.2026) · Gezinme tuşları açılınca alt menü yükselir (yeni APK gerekir)
- **Kök neden:** telefonun tuşları "geçici" kipte açılıyordu; Android bu kipte uygulamaya yer bildirmez, tuşlar alt menünün üstüne biniyordu.
- Tuşlar artık yer bildiren kipte açılır (`AltCubuk.java`). Yükseklik sayfaya `--altcubuk` olarak yazılır; Okur ve Bütçe'nin alt menüsü, alttan açılan pencereler ve seslendirme çubuğu o kadar yükselir. **Kitap sayfası ve metin kımıldamaz.**
- Tuşlar 3,5 sn kullanılmazsa ya da sayfaya dokununca kapanır. Simgeleri temaya göre koyu/açık olur. Menüyü kaydırırken yanlışlıkla açılırsa hemen kapanır.
- Android 11 öncesinde ve Chrome'da davranış değişmedi.

## 226 (28.12.2026) · Okur (bilgisayar): sekme değişince titreme ve kaybolma düzeldi
- **Kök neden:** Sekmeye dönünce yapılan "sayfa boş mu" denetimi ekranın tam ortasına bakıyordu; iki sayfalı görünümde orası cilt boşluğudur. Dolu sayfa boş sanılıp kitap baştan kuruluyordu. Artık sol ve sağ sayfaya da bakılır.
- "Sağ sayfada oku" görünümünde pencere boyu değişince bölüm silinip yeniden yüklenmez, yerinde düzenlenir.

## 225 (28.12.2026) · Okur (bilgisayar): iki sayfa arasında gidip gelme düzeldi
- **Kök neden:** "Sağ sayfada oku" düzeninde sayfa adımı bir sütun olmalıyken her yeniden ölçmede iki sütuna sıfırlanıyordu; iki farklı yer hesaplanıp sayfa gidip geliyordu. Adım ölçüldüğü anda sabitlenir.
- Her çevirişte bir sayfa ilerler (ikişer atlıyordu); bölüm sonundaki fazladan boş sayfa kalktı; "Bölüm 6/15" sayacı gerçek sayfa sayısını gösterir.
- Üstte sağda bölüm adı artık hiç gösterilmez.

## 224 (28.12.2026) · Okur: yatayda varsayılan tek sütun
- Yatay okuma tek sütunla açılır; iki sütun alt menüdeki düğmeden veya Ayarlar › "Yatayda sütun"dan seçilir. Önceki seçim bir kez tek sütuna alınır.

## 223 (28.12.2026) · Okur: yatayda tek sütun seçeneği
- Yatayda alt menüde döndürme düğmesinin yanında **tek / iki sütun** düğmesi; aynı seçenek Ayarlar'da "Yatayda sütun". Seçim hatırlanır, okunan kelime yerinde kalır. Varsayılan iki sütundur. Yalnız mobilde görünür; yeni APK gerekmez.

## 222 (28.12.2026) · Okur: yatay okuma (APK 1.19)
- **Yatay/dikey düğmesi:** Kitapta alt menüde yüzdenin sağında. Dokun → yatay, yeniden dokun → dikey. Son seçim kitap yeniden açılınca sürer; kitaplık ve Bütçe telefonun kendi yönünde açılır. Döndürme için APK 1.19 gerekir (`OkurAndroid.yon`).
- **Kindle düzeni:** Yatayda iki sütun; yazı çok büyükse kendiliğinden tek sütun. "İki sayfa yan yana: Kapalı" ise hep tek. Telefon yan tutulunca bilgisayar değil telefon düzeni kullanılır (dar kenar, dolu sayfa, ön kamera payı).
- **Okunan yer korunur:** Dönünce sayfanın ilk kelimesi yine ilk satırda kalır. Aynı düzeltme dikeyde yazı boyu değişimine de yarar.
- Dikeyde kaydırma çubuğu daralmasın diye alt menüdeki diğer simgeler bir alt sıraya geçti.
- PDF'te önceki EPUB'un alt bilgisi görünmez.

## 221 (27.12.2026) · Okur: çift dokununca sesli okuma, ses hatası düzeltmesi
- **Çift dokunma:** Kitabın herhangi bir yerine çift dokununca sesli okuma başlar, yeniden çift dokununca kapanır (EPUB ve PDF, dokunmatik). Ayarlar › Sesli okuma › "Çift dokununca sesli oku", varsayılan açık. Kenarda tek dokunuş sayfayı beklemeden çevirir; ortada menü 0,3 sn sonra açılır. Fareyle çift tık eskisi gibi kelime seçer.
- **Düzeltme:** Yeni APK'da, ses dosyaları telefona yerleştikten sonraki açılışlarda "Cannot access 'p' before initialization" uyarısı çıkıp ses başlamıyordu (219'da oluşmuştu).
- **Düzeltme:** Sesli okuma tam başlarken kapatılırsa kelime takibi arka planda sürüp sayfayı geri çekebiliyordu.

## 220 (27.12.2026) · Okur & Bütçe: yavaş internette de hemen açılır
- Açılış artık telefondaki kopyadan yapılır, internetin hızına bağlı değildir (`sw.js`). Eskiden sunucu yanıt verip yavaş indirdiğinde sayfanın tamamı beklenir, ekran boş kalırdı.
- Yeni sürüm arka planda iner; tüm sayfalar eksiksiz inmeden devreye girmez, yarım kalırsa eski sürüm çalışır. Hazır olunca "Yeni sürüm hazır · Yenile" çıkar; sayfa kendiliğinden zorla yenilenmez.
- Yazı tipleri her sürümde yeniden indirilmez.

## 219 (27.12.2026) · Okur: Anlatıcı modu
- **Anlatıcı modu** (Ses seç › Film sesleri, varsayılan açık): Çörtük Elmalar filmindeki ses ayarı — 16 adıma kadar üretim, 70 Hz altı süzme, düzey eşitleme, hafif doyurma, cümle sonlarında nefes payı. Kapatılınca önceki hızlı okuma.
- **Yerel motor (yeni APK):** Film sesleri tarayıcı yerine telefonun işlemcisinde çalışır (`FilmMotor.java`, `FilmKopru.java`; ONNX Runtime 1.24.3, MIT). Ses dosyaları bir kez uygulamanın alanına taşınır. Telefon yetişemezse adım kendiliğinden azalır. Tarayıcıda ve eski APK'da eski yol sürer.
- Film seslerinin okuma hızı ayrı hatırlanır (1.0x = filmdeki hız); diğer seslerin hızı değişmez.
- APK derlemesinde motor gerçek modelle sınanır (`FilmMotorTest`).

## 218 (27.12.2026) · Okur: sayfa yönü oku alt satırda
- Varsayılan yer alt bilgi satırı: geri oku "Bölümde … sayfa kaldı" yazısının solunda, ileri oku yüzdenin sağında. Kenar boşluğunda durur, satırı genişletmez.
- Ortadaki büyük ok seçenek olarak kaldı: Ayarlar › Sayfa düzeni › Okun yeri (Altta / Ortada).

## 217 (27.12.2026) · Okur: sayfa yönü oku daha uzun görünür
- Ok 0,3 sn yerine yaklaşık 1,8 sn görünür (1,3 sn sabit, 0,5 sn sönme). Arka arkaya çevirmede her seferinde yönü yenilenir; çevirmeyi bekletmez.

## 216 (27.12.2026) · Okur: raftaki kitaplar gerçek kitabı yansıtır
- Kalınlık gerçek sayfa sayısından: EPUB'da basılı sayfa listesi, yoksa metnin uzunluğu (1600 harf ≈ 1 sayfa); PDF'te gerçek sayfa. Bir kez hesaplanıp `b.syf`te saklanır; kitap menüsünde de yazar.
- Sırt, kapağın sol kenarının devamıdır; yazı rengi kapaktaki okunaklı renktir. Uydurma etiket, şerit ve kabartmalar kaldırıldı.
- Boylar roman boyunda (kapağın en-boy oranına göre 152–168 px); ad sırta sığan en büyük yazıyla yazılır.

## 215 (27.12.2026) · Okur: Raf görünümü ve kendi rafların
- Kitaplığım başlığının sağında üç görünüm: Kapak, Liste, Raf (ilk ikisi değişmedi; süzgeç satırındaki eski geçiş düğmesinin yerine geldi).
- Raf: ahşap raflarda kitap sırtları; sırt rengi kapaktan alınır, her rafın ilk kitabı yüzü dönük durur. Okuyorum, Favoriler, Başlanmamış, Okuduklarım kendiliğinden oluşur. Tahtaya dokun: rafın tamamı; kitaba dokun: aç; basılı tut: kitap menüsü.
- Kendi rafların: + Yeni raf; raftaki ⋮ ile kitap koy/çıkar, adını değiştir, taşı, sil (kitaplar silinmez); kitap menüsünde Rafa koy. Raflar yedeğe dahildir.

## 214 (25.12.2026) · Okur: Ses seç
- Bütün sesler (telefonun sesleri, film sesleri, önceki sesler) tek listede: ▶ dinletir, satıra dokununca seçilir, okuma kaldığı yerden sürer.
- Giriş: okurken alttaki çubukta sesin adı; Ayarlar › Sesli okuma başındaki "Ses seç" düğmesi. Eski ses ayarları yerinde.

## 213 (25.12.2026) · Okur (APK): telefonun kendi sesleri
- Ayarlar › Sesli okuma › Telefonun sesi: APK artık telefonda kurulu Türkçe sesleri (Google; telefon izin veriyorsa Samsung) kullanır. Kök neden: WebView'de speechSynthesis yok; `SesMotoru.java` Android'in resmi TextToSpeech yoluna köprü kurar, okur.html aynı arayüzü sağlar (kelime takibi dahil).
- Ses ayarları: Aç (Android metin okuma ayarları) ve Yenile düğmeleri. Samsung motoru kurulu ama kapalıysa nedeni yazılır.
- Sınır: One UI 7 ve sonrasında Samsung kendi seslerini yalnız Samsung uygulamalarına açar; bu engel aşılmaz.
- Yeni APK gerekir: releases/download/android/okur.apk

## 212 (25.12.2026) · Okur: "Çörtük Elmalar" film sesleri
- Ayarlar › Sesli okuma › Okur sesi › Ses: filmdeki Anlatıcı, Esnaf, Çocuk sesleri ve aynı motorun 5 kadın + 3 erkek sesi eklendi. Önceki sesler (Fahrettin, Fettah, DFKI) duruyor; seçili ses kendiliğinden değişmez.
- Motor: Supertonic 3 (kod MIT, model OpenRAIL-M), ONNX Runtime Web 1.31 ile cihazda çalışır. Bir kez ≈ 160 MB iner, sonra internetsiz; bütün film sesleri aynı dosyaları kullanır.
- Cümle bütün okunur, sonraki iki cümle önceden hazırlanır; kalite telefonun hızına göre ayarlanır (4–8 adım), MP3/WAV kaydında 12 adım.
- Sayı, saat, tarih, yüzde ve Roma rakamı okunuşuyla seslendirilir (Stüdyo `OkunusTr` ile aynı kurallar).

## 211 (24.12.2026) · Okur: yazı boyu değişince okunan yazı ekranda kalır
- Yazı boyu (sağ kenar, A+/A−, ayarlar) değişince okunan ilk satır sayfanın en üst satırında kalır; arada başka sayfa görünmez, bölüm yeniden yüklenmez. İlk boyuta dönünce sayfalar da ilk hâline döner; kapatıp açınca aynı sayfa gelir.
- "Cümleyi bölme" açıkken sayfa kırıkları yeni boya göre hemen hesaplanır.
- Sol kenardan parlaklık ayarı daha hassas: 3 px yerine 8 px kaydırma = %1.
- Kayıtlı konum bozuksa kitap artık "Kitap açılıyor" ekranında takılmaz.

## 210 (24.12.2026) · Okur: tema hafızası, alt bilgi, bütün Kindle temaları
- Her hazır tema kendi ayarını hatırlar (yazı boyu, satır aralığı, kenarlar, yazı tipi…); bir temadaki değişiklik ötekine taşmaz. **İlk hâline döndür** düğmesi, değişen temada Varsayılan temalar bölümünde çıkar.
- "Üst ve alt boşluk: Az" iken alttaki boş satırda silik bilgi: solda bölümde kalan sayfa, sağda kitabın yüzdesi. Kenar boşlukları › **Altta silik bilgi** ile kapanır.
- Bütün Kindle temaları (E-mürekkep, Beyaz, Sakız Beyazı, Sepya, Yeşil, Siyah) aynı kenar, boyut (%115) ve satır düzeninde.

## 209 (24.12.2026) · Okur: Kindle · E-mürekkep varsayılanları, üst/alt boşluk
- Kindle · E-mürekkep: kenar boşluğu 4, satır başı 18, satır sonu 18, çizgi–ekran kenarı 2, yazı boyutu %115.
- Yeni ayar (telefon): Kenar boşlukları › **Üst ve alt boşluk** (Normal / Az). Az: yazı sistem çubuğunun hemen altından başlar, altta yaklaşık bir satır kalana kadar sürer; "yarım cümle bırakma" bu düzende uygulanmaz. E-mürekkep temasında varsayılan Az, diğer temalarda Normal.

## 208 (24.12.2026) · Okur: sabit okuma noktası (son okunan sayfa ve yer imleri)
- Kitap **en son bıraktığın sayfada** açılır. Açılıştan sonra kendiliğinden "en ileri okuduğun yere" atlama kaldırıldı (Ayarlar › Yer imleri › Kaldığın yer: Son sayfa / En ileri / Sor).
- Kaldığın yer artık metindeki sabit bir harf (bölüm + bölüm başından kaçıncı harf; Moon+ Reader'ın bilinen kayıt biçimindeki mantık). Yalnız sayfa çevirince ya da bir yere gidince değişir; yazı boyu, ekran boyu, tema değişince kaymaz. Metin yolu bozulsa bile harf sırası ve metinden bulunur.
- Her sayfa çevirişte anında yazılır; uygulama aniden kapansa da kaybolmaz.
- Yer imi şeridi, işaretli harfin ekrandaki gerçek yerine bakar; sayfa sınırına denk gelince kaybolmaz. Listeden seçilen yer imine sormadan gidilir.
- Titreme: uygulamaya dönünce ekran boyu aynıysa sayfa yeniden çizilmez; başka bölümdeki yer imine giderken yalnız doğru sayfa görünür. Yeni açılan bölüm ilk karede sayfalanır.
- Kod: düzen değiştiren işlem `rendition.display` çağırmaz, `R.yerineOtur()` çağırır.

## 207 (24.12.2026) · Okur: konuşma çizgisi hep satır başında
- Bütün EPUB kitaplarda paragrafın içine gömülmüş konuşmalar ("— …") yeni satırdan, paragrafla aynı girintiyle başlar. Cümle ortasındaki ara söz çizgisine (— … —) dokunulmaz.
- Kitabın metni değişmez; vurgular, yer imleri ve kaldığın yer kaymaz. Ayarlar › Satır bölme › **Konuşma çizgisi satır başında** ile kapatılır.
- Düzeltme: satır bölme açıkken, bölünen yerden sonra gelen italik/kalın yazıdaki vurgu ve yer imleri bulunamayabiliyordu; konum çözme kökten düzeltildi.

## 206 (24.12.2026) · Okur: alıntıya dokununca kitaptaki yerine gider
- Kapak ekranındaki alıntıya dokununca kitap o cümlede açılır, cümle birkaç saniye parlar (PDF'te sayfası açılır). Kitaplıktan açılan kapak ekranında da çalışır.
- Kaldığın yer korunur: altta **Okuduğun yere dön** durur, geri tuşu da döndürür; uygulama kapansa bile kitap eski yerinden açılır. × ile ya da oradan 6 sayfa okuyunca yeni yer geçerli olur.

## 205 (24.12.2026) · Okur: kapak ekranı sade (paylaşım için)
- "Kapağı değiştir" ve "Dokununca kapansın" gizli açılır; çerçevenin altındaki küçük ok açar, bir daha dokununca gizler. Gizliyken kapak daha büyük.
- İşaretlenen cümlelerin altındaki "Senin işaretlediğin" yazısı kaldırıldı; bölüm adı varsa yalnız o yazar.

## 204 (24.12.2026) · Okur: kapak ekranında rastgele alıntı
- Yazar adının altında yatık yazıyla kitaptan bir alıntı durur; altında bölümü/yeri yazar. **Yenile** düğmesi başka alıntı getirir, ekran her açıldığında da yenisi gelir.
- Önce işaretlenen cümleler (tekrarsız), bitince kitabın içinden rastgele cümle. Konuşma satırları, künye ve çok kısa/uzun cümleler elenir. Her şey cihazda, internetsiz çalışır.
- Metni olmayan (taranmış) kitapta bölüm hiç görünmez, eski düzen gelir. Ayarlar › Ekran › **Kapak ekranında alıntı** ile kapatılır.

## 203 (24.12.2026) · Okur: kapağı değiştir
- Kapak ekranına **Kapağı değiştir** geldi: aynı kitabın farklı baskılarının kapakları Open Library'den (ücretsiz, anahtarsız) dizilir; arama kutusu düzenlenebilir. **Galeriden seç** ve **Google'da ara** da var.
- Seçilen kapak önce büyük gösterilir: **Kapak yap** ile kalır, **Vazgeç** ile hiçbir şey değişmez.
- Kitabın ilk kapağı hep saklanır (**Asıl kapağa dön**); son 6 seçilmiş kapak da listede durur. Kitap dosyası değişmez. Seçilen kapak çevrimdışı da görünür.
- Geri tuşu adım adım döner: onay → seçme → kapak.

## 202 (24.12.2026) · Okur: üst menünün ortası kayar
- Telefonda okuma ekranının üst menüsünde **geri** (solda) ve **ayarlar** (sağda) sabit; aradaki düğmeler sıkışmadan sağa sola kayar. Kameranın altında kalan düğme kaydırılıp açığa çıkarılır. Devamı olan kenar soluklaşır.

## 201 (24.12.2026) · Okur: kapak ekranı "Kitap sayfası" tasarımı
- Kitabın adına dokununca açılan ekran yenilendi: sakız beyazı zemin, ince çerçeve, büyük kapak, süs, ad ve yazar (EB Garamond). Koyu temada aynı düzen koyu zeminle gelir.
- Ada ya da yazara dokununca **aynı ekranda** ikisi birlikte düzenlenir; klavye yalnız o zaman çıkar.
- Altta **Dokununca kapansın** anahtarı. Kapalıyken boş yere dokunmak ekranı kapatmaz; geri tuşu ya da sağ üstteki × kapatır.
- Ayarlar › Ekran: **Kapak ekranı** (Kitap sayfası / Önceki) ve aynı anahtar. Önceki görünüm duruyor.
- Düzeltme: klavye açıkken Kaydet/Vazgeç'e basınca yerleşim kayıp dokunuşun boşa gitmesi önlendi.

## 200 (24.12.2026) · Okur: klavye yalnız dokununca, ayarlar düğmesi sağda
- Kapaklı Başlık/Yazar penceresi açılınca klavye çıkmaz; yalnız yazı kutusuna dokununca çıkar.
- Klavye açıkken kapak ekranın dışına taşmaz: pencere klavyenin üstünde kalan alana sığar, kapak küçülür.
- Okuma ekranının üst menüsünde **Görünüm ayarları** düğmesi en sola yakın yerinden **en sağa** alındı; simgeler ekrana sığmayıp kaysa da sağda sabit görünür.

## 199 (23.12.2026) · Okur: kapak penceresi dokununca kapanır
- Başlık/yazar penceresinde kapağa ya da boş herhangi bir yere dokununca pencere kapanır, okuma sayfasına dönülür (sayfa çevrilmez). Yazı değiştirildiyse kapanmaz, yalnız klavye iner; Kaydet / Vazgeç ile çıkılır.
- "Başlık" kaydedildikten sonra "Yazar" penceresinden çıkılırsa yeni başlık artık kaybolmaz.

## 198 (23.12.2026) · Okur: başlık/yazar penceresi tam ekran, büyük kapak
- Kapak **başlığın üstünde ve büyük**; pencere tam ekran. Kapak kendi oranıyla, kırpılmadan görünür. Klavye açılınca kapak küçülür, kutu ve düğmeler görünür kalır.
- Büyük kapak bulanık kalmasın diye kitabın dosyasından 1000 px genişlikte okunur (kaydedilmez; 80 MB üstü dosyada kitaplıktaki küçük kapak kalır).
- Bu pencere açıkken geri tuşu kitabı değil yalnız pencereyi kapatır.

## 197 (23.12.2026) · Okur: başlık/yazar penceresinde kapak
- Kitabın **Başlık** ve **Yazar** düzenleme pencerelerinde solda kitabın kapağı görünür (okuma ekranından da, kitaplık menüsünden de açılınca). Kapağı olmayan kitapta kitaplıktaki renkli kapak çıkar. Diğer pencereler değişmedi.

## 196 (23.12.2026) · Okur: Sakız Beyazı okuma teması
- Tema ve parlaklık'a **Sakız Beyazı** eklendi (Beyaz'ın yanında): sayfa #f5f3e6 (kullanıcının renk kartelasından ölçüldü), yazı #2b2822. Yalnız renkleri değiştirir. PDF'te beyaz sayfa da bu tona yaklaşır.
- Hazır görünümlere **Kindle · Sakız Beyazı** eklendi: Kindle dizgisi + bu renk. Diğer temalar değişmedi.

## 195 (23.12.2026) · Okur: sayfa yönü oku
- Sayfa çevrilince (dokunma, **sürükleme**, tuş) gidilen yönü gösteren büyük soluk ok yazının arkasında görünür: ileri → sağ ok, geri → sol ok. Ok dokunulan yeri değil **sayfanın gittiği yönü** gösterir ("Sol kenar da ileri" açıkken solda da sağ ok).
- Çevirmeyi bekletmez: sayfa anında değişir, ok 0,32 sn'de söner, dokunuşları engellemez. Açık temada koyu, koyu temada açık renk. Kitabın başında/sonunda sayfa değişmiyorsa çıkmaz; kaydırmalı okumada kapalı. PDF sayfa kipinde de çalışır.
- Ayarlar › **Sayfa yönü oku** ile kapatılır.
- Düzeltme: EPUB'da sağa sürükleme (geri) tarayıcının kendi "geri" hareketine dönüşüp kitabı kapatabiliyordu; yatay sürükleme artık yalnız sayfa çevirir.

## 194 (22.12.2026) · Okur: "Kaldığın yer" sessiz
- Kitap, en ileri okuduğun yerden geride açılırsa artık pencere çıkmaz: **sormadan en ileri yere geçer**, altta 4 saniye soluk şerit görünür — "Kaldığın yere geçildi · Konum … · %…  [Geri]". Geri'ye dokununca önceki konuma döner; dokunulmazsa kendiliğinden kaybolur.
- Ayarlar › Yer imleri › **Kaldığın yer: Sessiz / Sor** — eski seçenek penceresi "Sor" ile duruyor. "Kaldığın yeri takip et" kapatılırsa hiçbir şey yapılmaz.

## 193 (22.12.2026) · Okur: kullanıcının verdiği iki kitap sayfası stili hazır görünüm oldu
- **Garamond · Kitap** (yeni): verilen HTML/CSS birebir — kâğıt #f7f6f2, metin #202020, EB Garamond 400 (~16,8 px), satır aralığı 1,65, harf aralığı .012 em, iki yana yaslı, paragraflar boşluksuz ve 2,1 em girintili (bölüm başındaki girintisiz), 2 satırlık büyük ilk harf, bölüm numarası italik küçük harf, başlığın üstünde süs (fleuron), başlık büyük harf ve .22 em aralıklı, altında geniş boşluk; mobil kenar 20 px.
- **Baskerville · Bodoni**: verilen CSS birebir — sayfa #f5f4f1, yazı #292725, Libre Baskerville 700, satır 1,65, harf .005 em / kelime .035 em, iki yana yaslı, girintisiz paragraf ve 20 px boşluk, başlık Bodoni Moda 400 büyük harf .105 em aralıklı, bölüm numarası Bodoni italik; masaüstü 18 px, telefon 15 px.
- Yeni yazı tipleri (ücretsiz, SIL OFL, fonts/ ve çevrimdışı önbellek): **EB Garamond** (listede "Garamond (EB Garamond)"), **Bodoni Moda**.
- Girintili stillerde (Kindle, Garamond) satır bölmenin paragraf arası boşluğu kapatıldı; bu stillerde varsayılan başlık süsü gizli.

## 191 (22.12.2026) · Okur: Google Play · Sepya teması; menüler yine gri
- Hazır görünümlere **Google Play · Sepya** (yeni): ekran görüntüsünden ölçüldü — sayfa #ede2cd, yazı #51412a, Literata Normal, ~22 px yazı, satır aralığı 1,5, sola dayalı, heceleme yok, girintisiz paragraf ve paragraf arası ~0,4 satır, kenar boşlukları 28 px. Diğer hazırlar paragraf arası boşluğu varsayılana döndürür.
- Okuma sayfasındaki üst/alt menü yine **gri (Mevcut)** varsayılan; Kâğıt kart Ekran › Menü tasarımı'nda seçenek olarak duruyor.

## 190 (22.12.2026) · Okur: ayarlar yarım ekran; Kâğıt kart menüler kitaplık temasında
- Okurken **Görünüm ve okuma** ayarları yarım ekran açılır (en çok ekranın %56'sı): üstte kitap görünür, yapılan ayar anında izlenir. Başlıktaki ⤢ düğmesi tam ekran ⇄ yarım ekran yapar; tercih hatırlanır.
- **Kâğıt kart** üst/alt menü artık **kitaplık (ana sayfa) temasının** renklerini alır: Turkuaz'da turkuaz, Kâğıt'ta kahve-krem, Orman'da koyu yeşil, Göl'de açık yeşil… Simgeler ve ilerleme çubuğu temanın vurgu renginde. Ana sayfa teması değişince menüler de değişir. (189'da okuma sayfası temasına bağlanmıştı; düzeltildi.)

## 189 (22.12.2026) · Okur: Kindle e-mürekkep renkleri fotoğraftan; yazı tipi yükleyici daha sağlam
- Kindle · E-mürekkep: sayfa ve yazı rengi Kindle fotoğrafından ölçüldü — sayfa soğuk açık gri (#e2e1e5), yazı koyu gri (#36353b, siyah değil). Yapay kalınlaştırma (yazı konturu) kaldırıldı; Kindle'daki gibi daha ince ve gri. Satır aralığı 1,5, yazı boyutu %100.
- Yazı tipi yükleyici: dosya türü uzantıdan değil içerikten anlaşılır (telefonda dosya adları uzantısız gelebiliyordu, ZIP bu yüzden açılmıyordu); aile ve stil yazı tipinin kendi ad tablosundan okunur; aynı aileden tek tek yüklenen dosyalar birbirini silmez, birleşir.

## 188 (22.12.2026) · Okur: yazı tipi yükleyici ZIP ve çoklu dosya alır
- "Kendi yazı tipin › Yükle" artık birden çok dosya ya da **ZIP** kabul eder (en çok 25 MB). Dosya adlarından aile ve hâller çıkarılır; en eksiksiz aile seçilir (ör. Bookerly, Bookerly Display'den önce) ve **Normal, İtalik, Kalın, Kalın italik** tek adla kurulur. Her dosya denetlenir.
- Dosyalar bu cihazda Blob olarak saklanır, kitap sayfalarına kısa blob: adresleriyle aktarılır (büyük yazı tipleri sayfayı yavaşlatmaz). Eski tek dosyalı yüklemeler çalışmaya devam eder.
- Lisanslı yazı tipleri (ör. Bookerly) depoya konmaz; kullanıcı kendi cihazında yükler.

## 187 (22.12.2026) · Okur: kendi yazı tipini yükle; Kindle hissi iyileştirildi
- **Kendi yazı tipin:** Görünüm ayarları › Yazı tipi listesinin altında "Yükle" — TTF, OTF, WOFF, WOFF2 (en çok 8 MB). Dosya denetlenir, bu cihazda saklanır, listede dosya adıyla görünür ve hemen seçilir; kitap sayfasına da uygulanır. "Değiştir" ve "Kaldır" ile yönetilir. Her cihazda ayrı yüklenir.
- **Kindle dizgisi geliştirildi (Kindle temaları):** yazı e-mürekkep gibi biraz daha dolgun ve koyu (açık temalarda), daha düzgün heceleme sınırları, büyük ilk harf Kindle'daki gibi **2 satır** ve ince Baskerville, bölüm başlığı Kindle sayfasındaki gibi ince Baskerville, geniş harf aralıklı büyük harf, üstte ve altta geniş boşluk.

## 186 (22.12.2026) · Okur: alt menüde okuma kilidi
- Üst sağdaki saat simgesinin (Okuma kilidi) aynısı alt menüye de eklendi: notlar · bütçe · görünüm ayarlarının yanında, kitaplığa dön okunun solunda. Aynı pencereyi açar; üstteki de yerinde.

## 185 (22.12.2026) · Okur: sayfa imi menünün altında, Kindle sola dayalı ve Kindle dizgisi
- Üst menü açıkken sayfa imi kurdelesi menünün altında görünür (menü simgelerinin üstüne binmez).
- Kindle temaları varsayılan olarak **sola dayalı** (iki yana yaslamanın açtığı kelime boşlukları yok); Kindle teması kullananlarda bir kez sola çekildi.
- **Kindle dizgisi** (Kindle temalarında açık, Ayarlar › "Kindle dizgisi" ile açılıp kapanır): harf çifti aralığı (kerning) ve bitişik harfler, doğal kelime ve harf aralığı, 1,5 em paragraf girintisi, paragraflar arası boşluk yok, sayfa başında/sonunda tek kalan satır yok, satır aralığı 1,42, yazı boyutu Kindle telefon varsayılanına yakın. Diğer hazır görünümler bu dizgiyi kapatır.

## 184 (22.12.2026) · Okur: Kâğıt kart menü tasarımı (temaya göre)
- Üst ve alt menü için **Kâğıt kart** tasarımı (varsayılan): sayfa renginin biraz koyusu (koyu temada biraz açığı) yumuşak geçişli zemin, alt menüde yuvarlak üst köşe ve gölge, simgeler yazı renginden türeyen ton, ilerleme çubuğu tema vurgu renginde. Renkler okuma temasıyla kendiliğinden değişir (Sepya, E-mürekkep, Yosun, Beyaz, Gece, Siyah… denendi).
- Görünüm ayarları › Ekran › **Menü tasarımı: Mevcut / Kâğıt kart** — eski görünüm seçenek olarak duruyor.

## 183 (22.12.2026) · Okur: sol dokunuş tek elle okumada hep ileri
- "Sol kenar da ileri çevirsin" açıkken sol tarafa dokunmak bazen geri götürüyordu. İki kök neden düzeltildi: (1) sayfanın solundaki kenar boşluğuna dokunma bu ayarı dikkate almıyordu; (2) kalem/fare desteği bildiren telefonlar dokunmatik sayılmıyordu. Dokunmatik algısı artık "herhangi bir dokunmatik giriş" ile yapılıyor.
- Kaydırma daha kararlı: sayfa çevirmek için en az 80 px ve yatay hareketin dikeyin 2 katı olması gerekir; başparmak dokunuşundaki küçük kaymalar sayfayı geri çevirmez.

## 182 (22.12.2026) · Okur: Kindle tarzı temalar ve yeni yazı tipleri
- Hazır görünümlere 5 Kindle teması: **E-mürekkep** (açık gri e-kitap ekranı), **Beyaz**, **Sepya**, **Yeşil**, **Siyah**. Hepsi: Literata Normal (Bookerly benzeri), iki yana yaslı + heceleme, girintili paragraf (boşluksuz), bölüm başında büyük ilk harf, ince süslemeli ve ince/büyük harf/harf aralıklı bölüm başlığı. "Yeni" etiketi E-mürekkep'te.
- Yazı tiplerine eklendi (ücretsiz, SIL OFL, fonts/): **Kindle (Literata Normal)**, **Baskerville** (Libre Baskerville — Kindle'daki Baskerville), **Charter (Charis)**. "Modern serif" yığınına Charis eklendi: masaüstündeki Charter/Cambria yoksa (telefon) Charter karakterinde görünür.
- Ayarlar › "Bölüm başlığı: Kalın / Kindle tarzı" seçeneği.
- Yeni yazı tipleri çevrimdışı önbelleğe alındı (sw.js).

## 181 (22.12.2026) · Okur: üst menü yine kaybolan, ikonlar ve alt satır soluk
- Üst menü sürekli açık kalıyordu: "Üst bant" ayarı kayıtlı değilken varsayılan "Sabit" sayılıyordu (sıfırlama/yedekten dönüşte ayar kayboluyor). Varsayılan artık "Kaybolan"; mevcut ayar bir kez "Kaybolan"a çekildi. Üst ve alt menü ortaya dokununca birlikte açılıp kapanır. İstenirse Görünüm ayarları › Ekran › Üst bant › Sabit.
- Üst menü ikonları ve alttaki ‹ › okları alt menü ikonları gibi soluk.
- En alttaki satır (Bölüm … s. kaldı · kitap … s. · kalan süre) düzenli: parçalar ayrı, sığmazsa kesilmeden ikinci satıra geçer; ince ve soluk.

## 180 (22.12.2026) · Okur: alt menüde soluk künye (kitap adı · yazar)
- Okurken ekranın ortasına dokununca açılan alt menünün en üstünde soluk, ortalı künye: kitap adı (en çok 2 satır) ve altında italik yazar adı; menüyle birlikte kaybolur.
- Bozuk Türkçe karakterler gösterimde düzeltilir: UTF-8'in yanlış okunmuşu (Ã‡alÄ±kuÅŸu → Çalıkuşu), ISO-8859-9 bozukları (Reþat → Reşat) ve Türkçe karaktersiz yazılmış bilinen yazar/kitap adları (Bir Omur Boyunca → Bir Ömür Boyunca, Sait Faik Abasiyanik → Sait Faik Abasıyanık).
- Künyeye dokununca başlık ve yazar elle düzeltilip kaydedilir (kitaplıkta da düzelir).

## 179 (16.12.2026) · "Yeni" düğmesi simge oldu; yarım ve bölünmüş alıntılar düzelir (Bütçe & Hedef 5.39)
- Rastgele alıntı/zikir çubuğunda "Yeni … Getir" artık **Sil'in sağında simge**; sıra: ← · Sil · Yeni. Çubuk yine başta, tek satır ve sabit.
- **Cümle ortasından başlayan alıntı:** kök neden, kitapta işaretlenen yerin cümlenin ortasından başlaması. Küçük harfle başlayan, 4+ kelimelik alıntının eksik başı kitabın kendisinden tamamlanır (EPUB ve PDF). Kısa kelime/deyim seçimlerine dokunulmaz; yeri kesin bulunamazsa alıntı olduğu gibi kalır.
- **Bölünmüş kelime** ("ken dininkileri" → "kendininkileri"): kitabın dosyasından geliyordu; yalnız birleşik hali sözlükteyse ve parçalardan biri kelime değilse birleştirilir.
- Kitaptaki sarı işaret ve özgün metin (`a.text`) değişmez; düzeltilmişi `a.alinti` alanında. Eski alıntılar açılıştan sonra arka planda bir kez işlenir.

## 178 (16.12.2026) · Yeni Alıntı / Yeni Zikir düğmesi üstte ve sabit, yanında Sil (Bütçe & Hedef 5.38)
- "Yeni Alıntı Getir" ve "Yeni Zikir Getir" kartın **başında, tek satır**; uzun metinde aşağı kaydırınca ekranın üstünde sabit kalır. Alıntı ve Zikir sayfalarında, Bütçe sayfasındaki Zikir Çek ve Alıntı kartlarında aynı.
- Aynı satırda **Sil**: onay sorar, kaydı kendi listesinden (Alıntılar / Zikirler) siler, "Geri al" çıkar. Kitaptan gelen alıntı silinince listeye geri gelmez; kitaptaki vurgu durur.
- Zikir sayfası Alıntı sayfasıyla aynı düzende: üstte rastgele zikir kartı, Önceki (←) düğmesi.

## 177 (15.12.2026) · Bölümler arası boşluk arttı (Bütçe & Hedef 5.37)
- Bütçe ve Fındık bölümleri arasındaki boşluk 8-12 px'ten 20 px'e çıkarıldı (her iki görünümde).

## 176 (15.12.2026) · Alışveriş ve HEDEFLER'de sağdaki kalın çizgi alta (Bütçe & Hedef 5.36)
- "Σ dışı" bölümlerin sağındaki kalın çizgi Alışveriş ve HEDEFLER'de kaldırıldı, çizgi alt kenarda (koyu temada da). Diğer bölümler değişmedi.

## 175 (15.12.2026) · HEDEFLER kart görünümü (Bütçe & Hedef 5.35)
- Kullanıcının örnek görseline göre (alt sekmeler hariç) yeni **kart görünümü** varsayılan: simgeli özet kartları (Planlanan · Gerçekleşen · Kalan; Altın · Döviz · Borç), "… alınan altın" ve **Hedefe İlerleme** ayrı beyaz kartlar (yeşil çubuk, büyük yüzde, › Ay sonu toplam), satırlar sol renk şeritli ayrı kartlar (altın sarı, döviz turkuaz, borç kırmızı, ürün yeşil), tutar ile onay kutusu arasında ince çizgi.
- Eski görünüm seçenek olarak duruyor: bölümün altındaki görünüm düğmesi (kart ⇄ klasik).

## 174 (15.12.2026) · HEDEFLER satırları ince ve dar (Bütçe & Hedef 5.34)
- Satır yazıları inceltildi (başlık 600, alt yazı 400), satır yüksekliği daraltıldı; tutar, onay kutusu, tarih dairesi, simge ve yönlendirme etiketi küçültüldü.

## 173 (15.12.2026) · HEDEFLER: krediler her ay, altın adet ve hedef ilerlemesi (Bütçe & Hedef 5.33)
- **Borçlar ödenene kadar her ay görünür:** tek borç/kredi (tarihsiz ya da ileri tarihli de olsa) her dönemde listede; taksitlide o aya kadar vadesi gelen taksitler, yoksa sıradaki ilk taksit. Ödenen borç yalnız ödendiği ayda görünür.
- **Altın adet üzerinden:** "Aralık 2026'da alınan altın" kutusunda başlık "+2 gram · 1 çeyrek", satırlarda "1 adet Çeyrek" ve ödenen TL; yeni **Hedefe ilerleme** bölümü: her tür için "3 / 12 adet", ilerleme çubuğu ve yüzde, üstte genel yüzde (has ağırlıklı); hedef yoksa "hedef gir →". Ay sonu toplam adetle (2 gram · 3 çeyrek), altında has gr ve ≈ TL.
- Altın kutusu: hedef yüzdesi ve "bu ay +n adet". Borç kutusu "Borç · TL" (tutar sığar).
- Satırdaki yönlendirme etiketi kısa ve tek satır (Aylık Takip / Döviz / Borçlarım / Hedeflerim).

## 172 (15.12.2026) · HEDEFLER'de seçili ayın altın alımları ve ay sonu toplamı (Bütçe & Hedef 5.32)
- Bütçe'de dönem (ör. Aralık 2026) seçilince HEDEFLER'de **"Aralık 2026'da alınan altın"** kutusu: o ay Aylık Takip'te "Alındı" işaretli altınlar tek tek (adet × tür, tarih, birim fiyat, gram) ve **ay sonu toplam** (gr · ≈ TL). Kasım seçilince Kasım alımları ve Kasım sonu toplamı görünür.
- Altın kutusu da seçili ayın sonundaki toplamı gösterir (bu ay +… gr).
- Ay sonu toplamı = bugünkü kumbara − o aydan sonra alınanlar; kumbaradaki hızlı +/- ile girilenler tarihsiz olduğu için her ayın toplamında sayılır.

## 171 (15.12.2026) · HEDEFLER'de Altın · Döviz · Borç toplamları (Bütçe & Hedef 5.31)
- Bütçe › HEDEFLER'in üstünde her dönemde üç ayrı kutu: **Altın** (kumbaradaki toplam has gram, ≈ TL, o ay alınan), **Döviz** (toplam TL, $ € £ miktarları), **Borç** (kalan toplam borç, ödeme sayısı, o ay ödenecek + gecikmiş). Dokununca ilgili sayfa açılır.
- Aylık Takip'teki tek tek altın kayıtları artık HEDEFLER listesine kendiliğinden gelmez (elle eklenenler kalır). Borçlarım'daki o ayın ödemeleri gelmeye devam eder.

## 170 (15.12.2026) · HEDEFLER'e Birikimlerim ve Borçlarım kendiliğinden gelir (Bütçe & Hedef 5.30)
- Bütçe › HEDEFLER bölümü artık elle eklemeden doldurulur: **Aylık Takip'teki altın kayıtları** (Alacaklarım + Aldıklarım) ve **son ödeme tarihi o ayda olan borçlar** dönemin ayına göre (dönem adı "Aralık 2026" → Aralık) kendiliğinden görünür. İçinde bulunulan dönemde önceki aylardan **gecikmiş ödenmemiş borçlar** da gelir.
- Bu satırlar kayıtların kendisidir (ayrı kopya yok): ✓ ile Alındı / Ödendi olur, kendi sayfalarında yapılan değişiklik yansır. Aynı kayıt elle de eklendiyse bir kez görünür.
- Otomatik satırda menü "Bu dönemde gizle" der: yalnız bu dönemin listesinden gizler, kayıt kendi sayfasında kalır.
- Döviz'de tarihli kayıt olmadığı için döviz hedefleri yine "+ Hedef ekle" ile eklenir.

## 169 (15.12.2026) · Bütçe › HEDEFLER bağlantılı bölüm (Bütçe & Hedef 5.29)
- Bütçe'nin altında yeni **HEDEFLER** bölümü (açılır-kapanır): Planlanan · Gerçekleşen · Kalan özeti, **Tümü / Altın / Döviz / Borç / Ürün** süzgeci.
- **Tek kayıt, iki görünüm:** satırlar Birikimlerim, Borçlarım ve Hedeflerim kayıtlarına bağlı. ✓ işaretleyince ilgili yere işlenir: altın → Aylık Takip'te "Alındı", kumbaraya eklenir, o günün fiyatı yazılır; döviz → döviz miktarı artar; borç → Borçlarım'da "Ödendi"; ürün → Hedeflerim'de "Alındı". İşaret kaldırılınca hepsi geri alınır; oralarda yapılan değişiklik buraya yansır.
- **+ Hedef ekle** penceresi: Altın (tür, adet, ay; bugünkü kurla tutar), Döviz (cins, miktar; kurla tutar), Borç ödemesi (Borçlarım'daki ödenmemişlerden seç), Ürün (Hedeflerim'den seç ya da yeni ürün).
- Satıra dokununca: Düzenle · ilgili sayfaya git · HEDEFLER'den kaldır. Satırdaki renkli çip ilgili sayfayı açar.
- Varsayılan **Σ dışı** (genel toplama dahil değil, aynı borç Bütçe'de ayrıca kalem ise iki kez sayılmasın); alttaki Σ düğmesiyle dahil edilir.
- Tamamlananlar altta ve mat. Yeni dönem açılınca tamamlanmayan hedefler yeni döneme geçer, tamamlananlar eski dönemde kalır. Metin çıktısına da eklendi.

## 168 (15.12.2026) · Alışveriş kalemleri geniş, bağlantılar düzgün (Bütçe & Hedef 5.28)
- **Alışveriş bölümü:** kalem adı alanı genişledi ve **3 satıra kadar** kayar (uzun ürün adları tam okunur); bağlantı çipi ve bağlantı düğmesi adın altında. Tutar sütunu daraltıldı, iç boşluklar azaltıldı (400 px'te ad sütunu 165 → 213 px).
- **Kalın renk çizgisi** Alışveriş bölümünde soldan **alta** alındı.
- **Bağlantılar:** site koruma sayfasının başlığı ("Just a moment…", "Access Denied"…) artık ürün adı olarak yazılmaz; adres de ad olmaz. Paylaşılan metinde bağlantının yanındaki yazı (ör. "Kazak … https://ty.gl/x") ürün adı olur, yoksa site adı. Var olan bu tür bozuk adlar açılışta site adıyla düzeltilir.
- **Bölüm araç satırı** sığsın diye simge: Tümü · ☑ (hepsini işaretle) · ☐ (işaretleri kaldır) · Σ / Σ dışı · ⋯ (uzun basınca açıklama).

## 167 (15.12.2026) · Bütçe: maaş tutarı kesilmiyor (Bütçe & Hedef 5.27)
- **Kök neden:** Karadeniz temasında Gelir / Maaş tutarının yazısı sabit 30 px'ti; telefon yazı boyutu büyükken ya da tutar uzunken kutuya sığmayıp kesiliyordu ("85.70").
- Artık tutar **kutuya sığana kadar yazı küçülür** (en az 14 px); yazdıkça ve ekran döndükçe yeniden ölçülür. Dar ekranda "Gelir / Maaş" etiketi iki satıra iner, simge küçülür. Bütün temalarda geçerli.
- Ölçüldü: 360 px büyük yazıda 1.250.000 sığıyor (20 px), 85.700 → 28 px; 400 px'te 30 px.

## 166 (15.12.2026) · Bütçe: kredi kartı satırı ve araç satırı düzeni (Bütçe & Hedef 5.26)
- **Kök neden — limit/kalan kutuları kaymıştı:** genel giriş kutusu kuralı (en az 42 px yükseklik + iç boşluk) limit kutusunu uzatıyor, kutular alttan hizalandığı için "Kalan" aşağı kayıyordu; satırın kenar boşluğu da yoktu. Artık iki kutu aynı boyda, aynı hizada, bölüm kenarından içeride.
- **Bölüm araç satırı** (Tümü · ✓ Hepsi · ☐ Kaldır · Σ · ⋯) artık kaydırmalı değil: tek sıra, ekrana sığar; ⋯ dışarı taşmaz (büyük yazıda da). Bütün bölümlerde geçerli.
- 360 px büyük yazı ve 400 px'te ölçüldü: taşma yok, yazı kesilmiyor.

## 165 (15.12.2026) · Bütçe: kredi kartı limit / kalan (Bütçe & Hedef 5.25)
- **KREDİ KARTI** bölümünün başlığının altında tek satır: **Toplam limit** (yazılır) · **Kalan** (= limit − işaretlenen harcamalar). Kalem işaretlendikçe ya da tutar değiştikçe kalan anında güncellenir; limit aşılırsa kırmızı. Altında ince doluluk çubuğu.
- Limit bölümde saklanır ve yeni aya geçerken taşınır. Limit boşsa kalan "—".

## 164 (15.12.2026) · Bütçe: ödenmeyenler altta (Bütçe & Hedef 5.24)
- Bütçe bölümlerinde **ödenmeyen (işaretlenmeyen) kalemler daima altta**, ödenenler üstte (mat görünümü korunur). Yeni eklenen kalem en altta açılır ve odaklanır. Hedef, Fındık ve Notlar'da tamamlananlar eskisi gibi altta.

## 163 (15.12.2026) · Hedef › Birikimlerim (Altın + Döviz) · Borçlarım · Net durum (Bütçe & Hedef 5.23)
- Hedef sekmesinin üst seçicisi: **Hedeflerim · Birikimlerim · Borçlarım**. "Altın Kumbaram" artık **Birikimlerim**'in içinde: alt sekmeler **Altın · Döviz · Aylık Takip**.
- **Net durum kartı** (Birikimlerim ve Borçlarım'ın üstünde): **Birikim** (altın + döviz, TL) − **Borç** (ödenmemiş) = **Net**.
- **Döviz:** Dolar, Euro, Sterlin miktarı; her birinin TL karşılığı ve toplam. Kurlar altınla aynı ücretsiz kaynaktan (Truncgil, satış); gün değişince sayfa açılınca **kendiliğinden yenilenir** (altın kuru da). **Miktarlar** (miktar + kur, ⟳ güncel kurları çek, ✓ Kaydet) ve **⟳ Kurları yenile**.
- **Borçlarım:** üstte kalan borç, bu ay ödenecek (gecikenler dahil), bekleyen/geciken sayısı. **Borç / ödeme ekle:** kime/nereye, tutar, son ödeme tarihi, **taksit sayısı** (her ay aynı gün, 1/12 etiketli), not. Listeler: **Gecikenler** (kırmızı, kaç gün geçtiği), **Ödenecekler** (tarih sırası, 7 gün içindekiler vurgulu, kaç gün kaldığı), **Ödenenler** (soluk, varsayılan kapalı). Tek dokunuş **✓ Ödendi** (Geri al), satıra dokununca düzenle / sil (taksitliyse kalan taksitleri birlikte silme seçeneği).
- Bütçe sekmesindeki aylık ödemeler yerinde; Borçlarım bir defalık/taksitli borçlar için. Veri bu cihazda (D.doviz, D.borclar), yedeğe girer.

## 162 (15.12.2026) · Altın Kumbaram: alındığı günün fiyatı otomatik (Bütçe & Hedef 5.22)
- **✓ Alındı** ya da **Aldım ekle** yapılınca o anki **piyasa satış fiyatı** ücretsiz, anahtarsız kaynaktan (Truncgil Finans, finans.truncgil.com) çekilir: kayda **birim fiyat** ve **toplam TL** yazılır, **Kur** dört tür için güncellenir (kaynak saati tutulur). Önce doğrudan, olmazsa Android uygulamasının köprüsüyle okunur; 10 dk önbellek.
- Fiyat alınamazsa (internet yok / kaynak kapalı) kayıt yine yapılır, bildirim çıkar; kayda dokunup elle yazılır.
- Kayda dokununca düzenleme: adet, **birim fiyat** (otomatik mi elle mi yazıldığı görünür), tarih, not. Kuyumcu fiyatı farklıysa buradan düzeltilir.
- Kur düzenle'de **⟳ Güncel fiyatları çek** düğmesi. Ay özetinde o ay ödenen TL toplamı. Geri alınan kaydın otomatik fiyatı silinir.
- Sınır: kaynak yalnız bugünün fiyatını verir; geçmiş tarihli alımın fiyatı elle yazılır.

## 161 (15.12.2026) · Hedef › Altın Kumbaram (Bütçe & Hedef 5.21)
- Hedef sekmesinin üstünde sayfa seçici: **Hedeflerim · Altın Kumbaram** (seçim hatırlanır). Pastel krem / altın tema; koyu temada uyumlu.
- **Kumbara:** toplam **has altın** karşılığı (Gram 0,995 · Çeyrek 1,6066 · Yarım 3,2133 · Tam 6,4267 gr has), girilen kurlara göre **≈ TL değeri**, hedefe göre yüzde çubuğu. **Kur düzenle** (adet başı TL alış; elle girilir, internetten çekilmez, son güncelleme tarihi tutulur) ve **Hedefler** (her tür için Var / Hedef adet). **Hedeflerim** akordiyonunda 4 ilerleme kartı: has ve TL karşılığı, kalan adet, yüzde, hızlı **− / +**.
- **Aylık Takip:** ay hapları (6 ay geri – 6 ay ileri, kayıt sayısı rozetli, bu ay vurgulu), ay özeti (alınan / planlanan gr has), **Alacağım ekle** ve **Aldım ekle** (tür, adet, not). **Alacaklarım** listesinde tek dokunuş **✓ Alındı** → kayıt Aldıklarım'a geçer ve kumbaraya eklenir (Geri al ile döner). **Aldıklarım**'da ↶ geri al; silince kumbaradan da düşer (onay sorulur).
- Veri bu cihazda kalıcı (D.altin, localStorage) ve uygulamanın yedeğine girer.

## 160 (13.12.2026) · Okur: yazı rengi paleti, yazı ayarları bir arada
- **Gri · Literata** temasında çizgili arka plan kaldırıldı; sayfa düz açık gri (tema adı "Gri").
- Görünüm › **Yazı: boyut, renk, yazı tipi** bölümünde ilgili bütün ayarlar bir arada: **Yazı boyutu A− / % / A+** ve kaydırıcı, sayfaya göre otomatik boyut, sayfa yoğunluğu, **Yazı rengi** paleti ve yazı tipleri. (A−/A+ üstteki hızlı satırdan buraya taşındı; PDF'de "Yakınlık" yerinde kalır.)
- **Yazı rengi paleti:** Tema rengi · Mürekkep · Kömür · Koyu kahve · Kahve · Sütlü kahve · Bitter · Sepya · Lacivert mürekkep · Koyu zeytin. Seçilen renk açık temalarda kitap yazısına uygulanır ve hatırlanır; koyu temalarda (Gece, Siyah) okunabilirlik için tema rengi kalır.

## 159 (13.12.2026) · Okur: yeni tema "Gri çizgili · Literata"
- Görünüm › **Varsayılan temalar ve ayarlar**'a yeni hazır görünüm: **Gri çizgili · Literata** — açık gri sayfa (#EEEEEE), ince dikey çizgili kâğıt dokusu, #333333 yazı, **Literata İnce** (Kindle'daki Bookerly'ye benzeyen ücretsiz yazı tipi; Türkçe harflerin tamamı, uygulamanın içinde, internetsiz çalışır), büyük yazı (%125), satır aralığı 1,45. Tema listesine de "Gri çizgili" rengi eklendi; yazı tipi listesine "Kindle tarzı (Literata İnce)".
- En son eklenen temada kırmızı **YENİ** etiketi; "Okuma odası"ndaki "· yeni" kaldırıldı.
- Kâğıt dokusu yoğunluğu ayarı bu temada da çalışır.
- Depoya çalışma kuralları eklendi: `CLAUDE.md` (onaylı kural dosyası) ve `tasks/lessons.md` (düzeltmelerden çıkarılan dersler).

## 158 (11.12.2026) · Her notun kendi kapak resmi (Bütçe & Hedef 5.20)
- 157'deki tek, sayfa başı kapak resmi kaldırıldı; yerine **her not kendi kapak resmini** alır.
- Ekleme: not sayfası › **Araçlar › Kapak resmi › Resim ekle** (galeriden). Resim **not sayfasının en üstünde, ekran genişliğinde**; yükseklik resmin oranına göre (en çok ekranın %40'ı). Resmin üstündeki ✎ değiştir, × kaldır (Araçlar'da da Değiştir / Kaldır).
- Ana sayfada notun kartının üstünde küçük görünür (Kâğıt kartta satır çizgileri hizalı kalır; Kart görünümünde de).
- Resimler küçültülüp (en çok 1440 px) bu cihazda ayrı bir yerde (IndexedDB) saklanır; notların kaydını büyütmez, yedeğe girmez. Kalıcı silinen notun resmi bir sonraki açılışta temizlenir.

## 157 (11.12.2026) · Zikir ve Alıntı akordiyon · Notlarım kapak resmi (Bütçe & Hedef 5.19)
- **Zikir ve Alıntılar:** her kart akordiyon, **varsayılan kapalı**. Zikirde başlık, alıntıda metnin ilk satırı görünür; başlığa dokununca açılır (metin, kaynak, sayaç, Düzenle). Açılanlar oturum boyunca açık kalır. Üstteki rastgele zikir/alıntı kartı değişmedi.
- **Notlarım kapak resmi:** ana sayfanın en başında "Kapak resmi ekle" ile galeriden resim seç; **ekran genişliğinde**, yüksekliği resmin oranına göre. Sağ altta ✎ değiştir ve × kaldır. Resim küçültülüp (en çok 1440 px) bu cihazda ayrı bir yerde (IndexedDB) saklanır, notların kaydını büyütmez; yedeğe girmez. Arama açıkken gizlenir.

## 156 (05.12.2026) · Kutucuk maddeleri de biçimlenir (Bütçe & Hedef 5.18)
- Kutucuk modunda maddelere de **kalın, italik, altı/üstü çizili, renk, vurgu** uygulanır (madde içinde seçip biçim çubuğundan). Maddede Enter → "Madde ekle"ye geçer; Shift+Enter madde içinde yeni satır.
- Metin ↔ kutucuk geçişinde biçim korunur: satırların biçimi maddeye, maddelerin biçimi metne taşınır.
- Düzeltme: yalnız işaretten oluşan satır (ör. "**") kutucuğa çevrilirken boş madde oluşmaz.

## 155 (05.12.2026) · Biçim çubuğu yine başlığın altında (Bütçe & Hedef 5.17)
- 154'te alta taşınan biçim çubuğu, yeni haliyle (kutucuk modunda da açık) **başlığın altındaki eski yerine** döndü; seçenekler çubuğun altında açılır.
- Düzeltme: düğmeye basıldığında yazıda o an seçili olan kısım esas alınır (eskiden bazen bir önceki seçim kullanılabiliyordu).

## 154 (05.12.2026) · Biçim çubuğu altta; kutucuk modunda da açık (Bütçe & Hedef 5.16)
- **Biçim çubuğu alta taşındı:** Araçlar çubuğunun hemen üstünde (klavye açıkken klavyenin üstünde). Telefonun kendi Kopyala/Yapıştır/Tümünü seç menüsü seçili yazının üstünde açıldığı için artık çubuğun üstüne binmiyor. Renk, vurgu ve yazı stili seçenekleri çubuğun üstünde açılır.
- **Kök neden — kutucuk modunda Aa çubuğu açmıyordu:** çubuk kutucuk modunda tamamen gizleniyordu. Artık açılır: **yazı stili** ve geri al çalışır; kalın/renk gibi biçimler (yalnız metin modunda geçerli) soluk görünür, dokununca bilgi verir.

## 153 (05.12.2026) · Not sayfasında yazı biçimi ve yazı stilleri (Bütçe & Hedef 5.15)
- **Biçim düğmeleri** (varsayılan gizli): not sayfasının üstündeki **Aa** ile aç/kapat (tercih hatırlanır). Başlığın altında tek sıra küçük düğmeler: **Kalın · İtalik · Altı çizili · Üstü çizili · Yazı rengi · Vurgulayıcı · Madde imi (•) · Yazı stili · Biçimi temizle · Geri al**. Seçili kısma uygulanır; seçim yoksa yazacağın yazıya.
- Yazı rengi: 6 mürekkep rengi + varsayılan. Vurgulayıcı: sarı, yeşil, pembe, mavi fosforlu kalem + kaldır.
- **Yazı stilleri** (notun tamamı, başlık ve maddeler dahil): Klasik · Sade · **Kalem** · **El yazısı** · **Defter** (üçü kalemle yazılmış hissi veren el yazısı tipleri) · Daktilo. ✓ uygula, ✓✓ bütün notlara. Seçilen stil ana sayfadaki kartta da görünür. Yazı tipleri Türkçe harflerin tamamını içerir ve uygulamanın içinde (internetsiz çalışır; fonts/, SIL OFL lisanslı).
- Kayıt: notun düz metni eskisi gibi saklanır (arama, kartlar, yedek değişmez); biçim ayrıca saklanır. Not başka yerden değişirse (ör. kutucuğa çevirme) düz metin esas alınır, yazı kaybolmaz. Yapıştırılan metin biçimsiz girer.
- **Başlığın altındaki ilk satırın üstündeki çizgi kaldırıldı** (başlık çizgisiyle çift çizgi görünüyordu).

## 152 (05.12.2026) · Kâğıt kart başlığı yapışkan bant (Bütçe & Hedef 5.14)
- Notlar ana sayfası, Kâğıt kartlar: başlık bölümü **daha yüksek** (2 satır), başlık **ortada**. Arkasında yapışkan şerit gibi **üstten aşağı koyudan açığa** kâğıdın kendi renginde bant. Bant yüksekliği satır aralığının katı: alttaki çizgiler yazıyla hizalı kalır. Uzun başlık "…" ile kısalır; Tamamlananlar'da bant daha alçak.

## 151 (04.12.2026) · Kâğıt kartlarda etiket altta, üst etiket şeridi gizli (Bütçe & Hedef 5.13)
- Kâğıt kartın sağ üst köşesindeki renkli etiket rozeti kaldırıldı; etiketler kartın **altında, tarihin yanında** sade ve soluk yazıyla (Bugün · #Notlar #Okur). Uzunsa "…" ile kısalır; başlık artık tam genişlikte.
- Arama açıkken görünen **üstteki etiket şeridi gizlendi**. Etikete göre süzmek için: 🔍 › **Etiketler** sekmesi.

## 150 (04.12.2026) · Not sayfası yapılacaklar kâğıt tonunda, ince satır çizgileri (Bütçe & Hedef 5.12)
- Yapılacaklar listesinde **sil (×), taşıma tutamacı, kutucuk, "+ Madde ekle"** ve madde yazısı kâğıdın renk tonunda. Kutucuk artık beyaz kare değil: kâğıt tonunda ince çerçeve, işaretlenince koyu ton dolgu + beyaz tik. Araçlar çubuğundaki alt yazı da aynı tonda.
- **Çizgili açıkken** her maddenin altında ince (1 px), kâğıt tonunda satır çizgisi; çizgisizde çizgi yok.

## 149 (04.12.2026) · Tamamlananlar listenin altında ve mat (Bütçe & Hedef 5.11)
- İşaretlenen kayıtlar (ödendi / alındı / yapıldı / tahsil) **listenin altına iner, gri ve soluk** görünür; yapılmayanlar üstte, canlı. İşaret kaldırılınca yukarı döner.
- Geçerli yerler: **Bütçe** bölümlerindeki kalemler, **Fındık** kalemleri ve Teslim/Satış satırları, **Hedef**'in bütün görünümleri (Vitrin, Bölümler, Liste, Ayrı kart). Notlar'daki yapılacaklar zaten böyleydi.
- Yalnız ekrandaki sıra değişir; kayıtlı sıra korunur (elle sürükleyip sıralayınca ekrandaki sıra kaydedilir). Yeni eklenen kalem yapılmayanların sonuna gelir ve odaklanır.

## 148 (04.12.2026) · Not sayfasında yazılan madde kaybolmaz (Bütçe & Hedef 5.10)
- **Kök neden:** "Madde ekle" kutusuna yazıp Enter'a basmadan **Bitti / ×**'e dokununca madde eklenmiyordu; notun başka metni yoksa not boş sayılıp **siliniyordu** (ana sayfada hiçbir şey görünmüyordu). Düzenlenen maddenin son hali de pencere kapanırken kayboluyordu.
- Artık kapanışta ve uygulama arka plana geçince bekleyen yazı maddeye eklenir, düzenlenen maddeler kaydedilir. Denendi: yeni not → kutucuk → "2 masa 1 koltuk geldi" yaz → Bitti → not ana sayfada.
- Metni olmayan, yalnız maddeli notun kart başlığı artık "Boş not" değil, ilk madde.

## 147 (04.12.2026) · Menüde seçim yapınca başa atlamaz · Tamamlananlar gri ve küçük (Bütçe & Hedef 5.9)
- **Kök neden — Araçlar'da renk seçince panel başa dönüyordu:** her seçimde panel baştan çiziliyor, kaydırma yeri sıfırlanıyordu. Artık seçimden sonra panel aynı yerde kalır (kâğıt rengi, renk, konu, etiket). Aynı kural ortak pencerelere de uygulandı: aynı pencere yeniden çizilince kaydırma yeri korunur, başka bir pencereye geçilince baştan açılır.
- **Tamamlananlar (ana sayfanın altı):** gri (siyah-beyaz), daha küçük kutu; kalın renk çizgisi kutunun altında. Etiket rozetleri gizli. Kâğıt kartlarda da gri ve kısa.

## 146 (04.12.2026) · Notlar ana sayfası 144'e döndü · Not sayfasında renk uyumu (Bütçe & Hedef 5.8)
- **145 geri alındı:** ana sayfa (kartlar, etiketler, renkler) 144'teki haline döndü; "Yumuşak / Canlı renkler" seçeneği kaldırıldı.
- **Not sayfası (nota dokununca açılan tam sayfa):** yazı, başlık, tarih, çizgiler, Yapılacaklar, alt çubuk (Araçlar), Bitti ve üst düğmeler artık **kâğıdın kendi renk tonundan** türetiliyor: mavi kâğıtta lacivert-gri yazı ve mavi tonlu alt çubuk, pembe kâğıtta gül kurusu, sarı kâğıtta zeytin-kahve… Eskiden her kâğıtta kahverengi yazı, sarı alt çubuk ve turkuaz Bitti vardı.
- Araçlar panelinde konu simgeleri, etiket düğmeleri, + ve seçili kâğıt halkası da aynı tonda (tek renk ailesi). Kayıtlı veri değişmez.

## 145 (04.12.2026) · Notlar: yumuşak renk uyumu (Bütçe & Hedef 5.8)
- Mavi/mor gibi kahverengi yazıyla çatışan canlı renkler yerine **5 yumuşak toprak tonu**: kil, hardal, adaçayı, gri-yeşil, gül kurusu. Etiket rozetleri, konu simgeleri ve renk çizgileri, kâğıt ve not penceresi renkleri bu tonlarda; kâğıt renkleri Krem, Gül kurusu, Kül, Adaçayı, Kil, Leylak kurusu, Zeytin, Beyaz.
- Vurgu rengi (seçili düğme, + düğmesi, Bitti, işaretler) turkuaz yerine sıcak kakao; turuncu rozet ve sarı yıldız yumuşatıldı.
- Eski canlı renkler seçenek: Notlar › 🔍 › Aa › **Yumuşak renkler / Canlı renkler** (seçince sayfa bir kez yenilenir, Aa açık kalır). Kayıtlı veri değişmez. Karadeniz temasının yeşili aynen kalır.

## 144 (04.12.2026) · Notlar: klasik kart geri geldi, renk çizgisi üstte (Bütçe & Hedef 5.7)
- **Kart görünümü varsayılan olarak yine klasik:** beyaz kart, renkli simge kutusu (pembe, sarı, turkuaz…). 143'teki **Toz pastel** boyalı kartlar seçenek olarak duruyor: Notlar › 🔍 › Aa › Kart › **Klasik kart / Toz pastel** (tercih hatırlanır, `nt.kartRenk`).
- **Kalın renk çizgisi soldan kartın üst kenarına alındı** (iki seçenekte de; Karadeniz temasında da). "Yeni not yaz…" kartında sarı.

## 143 (04.12.2026) · Hedef Vitrin görünümü · Kaydırma titremesi giderildi · Linkler kendi uygulamasında · Ürün görseli ve fiyatı (Bütçe & Hedef 5.6 · Android 1.13)
**Kaydırma**
- **Kök neden — yavaş kaydırınca ekran titriyor, kaymıyordu (Hedef › Liste ve özet kartı olan bütün sekmeler):** üstteki yapışkan özet 90 px'ten sonra küçülüyor, sayfanın akıştaki yüksekliği ~30 px azalıyordu; tarayıcının kaydırma sabitlemesi sayfayı aynı miktar geri çekiyor, parmak yavaş ilerledikçe sayfa yerinde gidip geliyordu (yalnız hızlı kaydırmada eşik aşılabiliyordu). Artık küçülen yükseklik alt boşlukla telafi ediliyor (akış yüksekliği sabit) ve eşik histerezisli (90 px'te küçülür, 40 px altında büyür). Denendi: 3 px adımlarla aşağı-yukarı kaydırmada sapma 0.

**Hedef › Vitrin (yeni varsayılan görünüm)** — alışveriş uygulamalarındaki istek listesi düzeni
- Üstte ilerleme kartı: **Kalan**, Alınan / Toplam, yüzde çubuğu.
- Bölüm sekmeleri: Hedefler · Hedefteki · Yapılacaklar (bekleyen sayılarıyla).
- **+ Hedef ekle** ve **Linkten ekle** aynı satırda. Ürün kartı: görsel (yoksa baş harfli toz renk kutu), ad, site · adet · tarih, tutar, 🔗 (ürün sayfası) ve yuvarlak ✓.
- Karta dokununca **düzenleme penceresi**: ad, bölüm, Adet × Birim = Tutar (canlı hesap), işlem tarihi, Alındı + tarih, ürün linki/bilgileri, sil, ⋯ (taşı, bütçeye ekle, fiyat geçmişi). Satır içi giriş kutusu yok.
- Alınanlar altta açılır-kapanır **Alınanlar** bölümünde; ✓ sonrası "Geri al".
- Eski görünümler seçenek: **Bölümler · Liste · Ayrı kart**. Veri aynı, yeni alan yok.

**Notlar**
- **Çizgili/Çizgisiz** düğmesi üst simgelerin yanına taşındı (sayfa simgesi; çizgisizde üstü çizili).
- Ana sayfadaki **etiket şeridi gizlendi**; arama/filtre (🔍) açılınca görünür.
- **Kart görünümü:** sol kalın renk çizgisi kaldırıldı; her kart kendi **toz pastel** renginde hafif boyalı. Etiketsiz notlar da (not kimliğinden) kendi rengini alır, art arda iki kart aynı renk olmaz. Kâğıt kartlar ve not penceresi de aynı renkleri kullanır; elle seçilen kâğıt rengi önceliklidir. Toz renk paleti daha ayırt edilir 12 renk.

**Bağlantılar ve ürün bilgisi**
- **Kök neden — link uygulamanın içinde açılıyordu:** APK'nın WebView'i yeni sekme (target=_blank) bağlantısını aynı pencereye yüklüyordu. Artık bütün dış bağlantılar Android'e verilir: ürün sitesinin uygulaması kuruluysa (Trendyol, Hepsiburada, LCW, Decathlon…) **o uygulamada**, yoksa tarayıcıda açılır. Yeni APK (1.13) gerekir; eski APK'da Chrome'da açılır.
- **Alışveriş bölümü:** link kaydedilince ürün adı, **küçük görseli** ve fiyatı (tutar boşsa) siteden alınır; görsel kalemin solunda görünür, sonuç bildirilir.
- Ürün sayfası önce doğrudan okunur; site engellerse ya da fiyat sayfada sonradan yükleniyorsa **gizli tarayıcıda açılıp** okunur (Android 1.13). Hedef › Ürün linki de aynı yolu kullanır.
- Telefonda denenmedi; siteler zaman zaman bot korumasıyla okumayı engelleyebilir — o durumda bilgiler elle yazılır.

## 142 (04.12.2026) · Kutucuk ve çizgi simgeleri, paragraf maddeler (Bütçe & Hedef 5.5)
- Not penceresinin üstünde yazılı düğme yerine iki simge: **☑ onay kutuları** ve **≡ çizgili / çizgisiz** (bütün notlar; ana sayfadaki düğmeyle aynı ayar). Açıkken koyu zeminli.
- Kutucuk maddesi artık **paragrafın tamamını** gösterir (tek satıra kesilmez; madde yüksekliği yazıya göre büyür).
- **Kök neden — paragraf arası boşluk kayboluyordu:** metin maddelere çevrilirken boş satırlar atılıyor, geri dönüşte maddeler tek satır aralığıyla birleşiyordu. Artık paragraflar arasında boş satır varsa geri dönüşte aynen konur (denendi: gidiş-dönüş sonrası metin birebir aynı).

## 141 (04.12.2026) · Notlar düzeltmeleri (Bütçe & Hedef 5.4)
- **Kâğıt rengi ve çizgi bölümü yarım görünüyordu:** 8 sütunluk ızgaraya 9 düğme konmuş, yana kayan satırda sonuncusu taşıyordu. Artık 5×2 eşit ızgara: Oto + 8 renk + **Çizgisiz**.
- **☐ Kutucuk** (not penceresinin üstünde, yazılı düğme): notun satırları onay kutusuna döner, metin alanı gizlenir, liste tam boy. Tekrar dokun (≡ Metin) = maddeler metne döner (tamamlananlar "✓ " ile). İşaretlenen madde üstü çizili olarak alttaki **Tamamlananlar**'a iner.
- **Ana sayfada tamamlanan not en altta:** kartlardaki ✓ (kâğıt kartlara da eklendi) ile işaretlenen not **Tamamlananlar** bölümüne iner; işaret kaldırılınca geri döner.
- **Tek tuşla bütün notların çizgisi:** Notlar ana sayfasının üstünde **Çizgili / Çizgisiz** düğmesi (kartlarda ve yazma alanında; tercih hatırlanır). Not başına Çizgisiz ayrıca duruyor.

## 140 (03.12.2026) · Notlar: kâğıt kartlar, yapılacaklar, renkler, etiket menüsü · Hedef bölümleri · Alışveriş bağlantısı (Bütçe & Hedef 5.3)
**Notlar**
- **Defter çizgileri kesilmiyordu — kök neden [muhtemel]:** çizgiler yazı alanı boyunca tek parça dev bir degrade resim olarak çiziliyordu; telefonda bu resim ekran kartının doku sınırını aşınca belli satırdan sonra hiç çizilmiyordu. Artık çizgi tek satırlık küçük bir karo olarak tekrarlanır: içerik ne kadar uzarsa uzasın çizgi devam eder, metinle birlikte kayar, satır yüksekliğiyle hizalıdır (masaüstünde 700 satırla denendi; telefonda denenmedi).
- **Arama:** büyük/küçük harf duyarsız, Türkçe doğru (İ/i, I/ı, Ş/ş, Ğ/ğ, Ç/ç, Ö/ö, Ü/ü — cihazın yerel ayarına güvenmeden elle eşlenir). Aksan duyarsızlığı yok: "s" yazınca "ş" bulunmaz. Etiket adlarında ve yapılacak maddelerinde de arar.
- **Başlık:** kartta başlık ilk satırın ilk 3 kelimesi (en çok ~30 harf, fazlası "…"); satırın kalanı önizlemede devam eder. Düzenlerken 40 harften uzun ilk satır başlık alanına değil metne girer (başlık yerinde otomatik başlık soluk görünür). Kayıtlı metin değişmez.
- **Yapılacaklar (not penceresi):** üst sağdaki ✓ düğmesi listeyi açar. Onay kutusu işaretlenince madde üstü çizili olarak aynı sayfanın altındaki **Tamamlananlar**'a iner, işaret kaldırılınca geri döner. Solundaki tutamaçtan tutup parmakla yukarı/aşağı taşınır. Kartta ilk 3 açık madde ve "☑ 2/5" görünür.
- **Kâğıt kartlar (yeni ana görünüm):** her not ayrı çizgili kâğıt kart; Sabitlenenler / Diğer bölümleri korunur. Aa › **Tek sütun / İki sütun** (iki sütunda kartlar içerik kadar uzun, kısa sütuna dizilir). Eski **Kart** ve **Defter** görünümleri Aa menüsünde seçenek olarak duruyor.
- **Kâğıt rengi:** not penceresi › Araçlar › Kâğıt: Sarı, Pembe, Mavi, Yeşil, Turuncu, Lila, Nane, Beyaz; **Çizgisiz** seçeneği; "Oto" = otomatik.
- **Otomatik renk:** notun ilk etiketine, yoksa metindeki ilk #etikete, yoksa konusuna göre hafif toz (pastel) renk; aynı etiket hep aynı renk. Elle seçilen kâğıt rengi otomatiğe üstün gelir.
- **Etiketler menüsü:** Notlar ana sayfasının üstünde etiket şeridi (sayılarıyla); dokununca o etiketin notları süzülür, "Tümü" ile kalkar. Etiket seçiliyken yazılan yeni nota o etiket verilir. Kâğıt kartın sağ üst köşesinde etiket rozeti (#ev, birden fazlaysa "+1").
- Google ile giriş + Drive eşitleme (C9): **askıda**.

**Bütçe & Hedef**
- **Hedef sekmesi bölüm bölüm (yeni varsayılan görünüm):** Hedefler · Hedefteki · Yapılacaklar; her bölüm açılır-kapanır başlıklı, Düğün sekmesindeki gibi tablo (Ürün/İş · İşlem tarihi · Adet · Birim · Tutar · ✓ · ⋯), alınan/kalan toplamı. Eski "Liste" ve "Her hedef ayrı" görünümleri seçenek olarak duruyor.
- **Taşıma:** Bütçe'deki adı "HEDEF…" (HEDEFLEDİKLERİM, Hedefteki…) ve "YAPILACAK…" olan bölümler, bütün aylardan bir kez Hedef sekmesine taşındı; aynı adlı kalemler birleştirildi (en son aydaki kalır), ödendi işareti ✓ olarak geçti. Taşınan bölümlerin aslı veride `hedefGocYedek` olarak saklanır (yedek dosyasına da girer). Bu bölümler genel toplama zaten dahil değildi (plan), bütçe toplamı değişmez.
- **İşlem tarihi:** Hedef kayıtlarında yeni alan; yeni kayıtta bugün, tabloda düzenlenebilir sütun. Taşınan eski kayıtlarda boş (uydurma tarih yazılmadı).
- **Alışveriş bölümünde bağlantı:** her kalemin adının yanında küçük 🔗 düğmesi; bölüm altında "Link ekle". Kompakt pencere: **Yapıştır** düğmesi, alan adı önizlemesi (simgesiyle), Kaydet / Kaldır. Bağlantılı kalemin altında küçük alan adı rozeti, dokununca açılır. Android uygulamasında ürün adı/fiyatı siteden okunabilirse boş alanlara yazılır.

## 139 (27.11.2026) · 138 düzeltmesi
- 138'deki "yükseklik serbest" kuralı Okur'un kendi cümle arası boşluklarını (Cümle bitince yeni satır) da sıfırlıyordu; bu boşluk öğeleri (span.okb) kuraldan çıkarıldı, boşluklar eskisi gibi.
- Üst üste binen satırlar: örnek kitaplarla (2 yazı tipi × 2 boyut × paragraf/girinti × cümle bölme açık/kapalı) yeniden üretilemedi; kullanıcının kitabıyla incelenecek.

## 138 (27.11.2026) · Etkin ayarlar ✓ · Görünüm silmeden önce sorar · Üst üste binen kelimeler · Geri tuşu en sağda
- Ayarlar: seçili tema ✓ ile gösterilir ve başlıkta adı yazar ("Tema ve parlaklık · Kâğıt"); seçenek düğmelerinde etkin olan ✓; o an uygulanmış hazır görünüm / kayıtlı görünüm ✓ ve çerçeveyle işaretlenir.
- Kayıtlı görünümlerde × artık hemen silmez: "Görünüm silinsin mi?" onayı sorulur.
- **Üst üste binen kelimeler — kök neden [tahmin, örnek kitapla doğrulandı]:** Bazı kitaplarda (çoğu PDF'den EPUB'a çevrilmiş) kelimeler kitabın kendi stiliyle sabit konuma (position:absolute), sabit yüksekliğe, dar satır aralığına ya da eksi harf/kelime aralığına yerleştirilmiş; yazı boyutu Okur'da değişince birbirinin üstüne biniyordu. Yayıncı stili kapalıyken bu değerler etkisizleştirilir, metin normal akar. Okur'un kendi başlık, süs ve büyük ilk harf düzeni etkilenmez.
- Alt menüde Kitaplığa dön tuşu en sağa alındı (sıra: Notlar · Bütçe · Aa · Geri).

## 137 (27.11.2026) · Alt menüye Bütçe ve Ayarlar tuşu
- Kitap okurken alt menüde Geri ve Notlar'ın yanına **Bütçe** (cüzdan simgesi → Bütçe sekmesi) ve **Ayarlar** (Aa → görünüm ayarları) tuşları; dördü aynı silik görünümde, tek satırda.
- Soldaki konum yazısı kısaldı: "Konum 34" → "34" (PDF: "s. 12/300" → "12/300").
- 380 px ekranda tek satıra sığar, yatay taşma yok.

## 136 (23.11.2026) · Kısa alt menü · Not tuşu Notlar'ı açar · Aa solda
- Sayfanın altındaki "Bölümde N sayfa kaldı" yazısı kaldırıldı; bilgi yalnız alt menüde.
- Alt menü kısaltıldı: tek satır kısa yazı "Bölüm 19 s. kaldı · kitap 498 s. · 2 sa 14 dk"; kenar boşlukları azaltıldı, 380 px ekrana taşmadan sığar.
- Not tuşu doğrudan Bütçe › Notlar sayfasını açar (Okur tek başına açıksa eski not penceresi).
- Üst menüde Aa (görünüm ayarları) sabit olarak solda, "Kitaplığa dön"ün hemen yanında.

## 135 (23.11.2026) · Alt menü düzeni · Kalan sayfa yazısı görünür
- **Not tuşu alt satıra düşüyordu — kök neden:** alt çubuğun ızgarası 4 sütunluktu, 5. öğe (not) yeni satıra kayıyordu. Izgara 5 sütun yapıldı: Geri ve Not aynı satırda, kaydırıcının sağında; ikisi de zeminsiz, silik (göz tırmalamaz), dokununca belirginleşir.
- **Sayfadaki "Bölümde N sayfa kaldı" telefonda görünmüyordu:** yazı ekranın en dibindeydi (Android'de sistem çubuğu bölgesi). Artık son satırın hemen altında, ayrılmış alt payın içinde; satır sayısı yine değişmez.
- Alt çubuktaki "Bölüm 19 s." yazısı açık hâle getirildi: "Bölümde 19 sayfa kaldı · Kitapta ≈498 s.".

## 134 (23.11.2026) · Bölümde kalan sayfa · Okurken not · Seçince sarı vurgu · Sesli okuma hızlı başlar · Sayfalar arası seçim
**Sesli okuma geç başlıyordu (1–1,5 dk)**
- **Kök neden:** `sw.js` her sürüm güncellemesinde adı `okur-` ile başlayan tüm önbellekleri siliyordu; indirilen Okur sesi (`okur-ses-1`, ~100 MB) de gidiyor, güncellemeden sonraki ilk okumada ses dosyaları sessizce yeniden iniyordu.
- **Kalıcı çözüm:** `okur-ses*` önbelleği artık silinmez; ses dosyaları servis çalışanının önbelleğine ikinci kez yazılmaz; tarayıcıdan kalıcı depolama istenir.
- Kitap açılınca motor (ses indirilmişse) arka planda hazırlanır; uzun cümlede önce kısa ilk parça (≈20–70 harf) seslendirilir, kalanı o çalarken hazırlanır. İlk kurulumda ekranda "Okur sesi hazırlanıyor / indiriliyor %" görünür.
- Ayarlar › Sesli okuma: **Okur sesini kitap açılınca hazırla** (aç/kapa) ve son hazırlık ölçümü (süre, dosyalar cihazdan mı internetten mi).

**Bölümde kalan sayfa:** Sayfanın en altında küçük yazı "Bölümde N sayfa kaldı" (PDF: kitabın bitmesine). Mevcut alt payın içinde durur, satır sayısı değişmez. Ayarlar › Yer imleri › Bölümde kalan sayfa.

**Okurken not:** Alttaki menüde "Kitaplığa dön" tuşunun yanında not tuşu. Yazılan fikir Bütçe › Notlar'a kitap adı/bölümle ve kitaba bağlantıyla kaydedilir; yarım kalan yazı taslak olarak saklanır. "Notlarım" ile Notlar açılır.

**Seçince sarı vurgu:** Seçilen yer kendiliğinden sarı boyanır; açılan menüden renk değiştirilir, not eklenir, kopyalanır ya da silinir (iptal). Vurguya dokununca kopyalanır ve aynı menü hemen açılır (renk değiştir / sil). Ayarlar › Alıntılar › Seçince sarıya boya.

**Sayfalar arası seçim**
- **Kök neden:** Parmak son satırlara yaklaşınca geniş kenar bölgesine giriyor, 0,5 sn sonra istemeden sayfa çevriliyor; çevrilince parmağın altındaki (yeni sayfanın sonundaki) kelime seçildiği için tüm sayfa seçiliyor, parmak kenarda kaldıkça ardı ardına sayfa çevriliyordu.
- **Çözüm:** Geçiş yalnız parmak yazının altına/sağına taşınca (0,65 sn); geçişten sonra seçim yeni sayfanın ilk kelimesine uzar, parmak kenardan çıkmadan ikinci geçiş olmaz ve sayfa sonu seçilmez; parmağı istediğin kelimeye götürünce seçim orada biter.
- Yeni seçenek: seçim menüsünde **›** (Sonraki sayfaya uzat): sayfa çevrilir, bitireceğin kelimeye dokunursun, vurgu oraya kadar uzar.
- Test (412×915 dokunmatik): kalan sayfa yazısı çerçevenin altında, metinle çakışmıyor; not kaydı Notlar'da bağlantılı; seçim → sarı, renk → yeşil, tek vurgu; Ayarlar'da üç yeni anahtar; konsol hatası yok.

## 133 (19.11.2026) · Defter görünümü · Titremeden açılış · Alıntıdan doğru yere gitme · Açılışta son kitap
**Kitaba dönüşte yanıp sönme (EPUB)**
- **Kök neden:** Kitap ilk kez ekrana çizildikten *sonra* sayfa payı (menü/kenar boşluğu) hesaplanıyor, "cümleyi bölme" düzeni ve yazı tipleri sonradan oturuyordu. epub.js bu boyut değişiminde bir önceki sayfaya atlıyor, 0,6–3,6 sn arasındaki düzeltmeler de geri getiriyordu: açılışta art arda 4–6 sayfa değişimi.
- **Kalıcı çözüm (açılış perdesi):** Sayfa payı ilk çizimden önce hesaplanır; kitap "Kitap açılıyor" örtüsünün arkasında çizilir, yazı tipleri ve düzen sakinleşip kayıtlı harf sayfada görünene kadar beklenir, örtü tek seferde yumuşakça kalkar. Açılış sırasında boyut/tam ekran düzeltmeleri ara sayfayı değil kayıtlı konumu esas alır. Eski zamanlayıcılı düzeltmeler kaldırıldı.
- Test (412×915 ve 1280×800 sağ sayfa, sayfalı ve kaydırmalı): örtü kalktıktan sonra yeniden çizim **0** (eskisi 5–6); 3 kez kapat-aç → hep aynı ilk satır, konum kayması yok (eskisi her açılışta birkaç paragraf geri kayıyordu).

**Alıntılar › Kitapta göster**
- **Kök neden:** Kitap kapalıyken önce kaldığın yer açılıyor, ardından alıntıya gidiliyordu; açılış düzeltmeleri 3,6 sn boyunca kayıtlı konumu yeniden göstererek alıntıdan geri götürüyordu (yanlış sayfa).
- **Çözüm:** Kitap doğrudan alıntının yerinde (CFI) açılır; kitap açıksa o yere gidip doğrulanır. Varınca alıntı ~3,5 sn turuncu nabızla parlar ve altı çizilir. Alıntılar sayfası, Rastgele alıntı, Bütçe › Alıntılar › Kitapta ve Notlar'daki bağlantılar aynı yolu kullanır.
- Bütçe'den gelen "Kitapta" isteği Okur henüz yüklenmeden gelirse kitaplık hazır olunca işlenir (önceden "Bu vurgu kitapta bulunamadı" diyordu).
- Test: kitap açık / kapalı / Alıntılar sayfasından / Okur & Bütçe'de Bütçe sekmesinden → alıntı her seferinde ekranda; eski sürüm kapalı kitapta yanlış sayfada kalıyordu.

**Defter görünümü (EPUB)**
- Ayarlar › Satır ve paragraf › **Defter görünümü** (aç/kapa). Her metin satırının altında çok ince, silik çizgi; çizgi her bloğun kendi satır yüksekliğiyle (1lh) yinelenir, sayfa/sütun geçişlerinde de satırın altında kalır. Sayfa düzeni, kaldığın yer, vurgular değişmez; tüm temalarda (koyu dahil) uyumlu renk.

**Açılışta son kitap**
- Okur açılınca (Okur & Bütçe'de Okur sekmesi görünür olunca) en son okunan kitap, kaldığın yerden kendiliğinden açılır. Bütçe sekmesindeyken arka planda açılmaz; sekmeye geçince açılır. Bağlantıdan gelen istek (Kitapta, paylaşılan kitap) önceliklidir. Ayarlar › Yer imleri › **Açılışta son kitabı aç** ile kapatılabilir.

## 132 (13.11.2026) · İki parmakla sayfa büyüyüp küçülmez
- **Sebep:** Telefonda ana ekrana Chrome'dan kurulan Okur & Bütçe'de sayfa yakınlaştırması kapatılmamıştı. İki parmak hareketi tüm uygulamayı (Bütçe, Okur, Notlar) büyütüp küçültüyordu. APK'da (Android uygulamasında) bu yakınlaştırma zaten kapalıdır.
- **Kalıcı çözüm:** Dört sayfada (kabuk, Okur, Bütçe, Şifre) ve kitap çerçevelerinde sayfa yakınlaştırması kapatıldı. Kural TASARIM-STANDARTLARI.md'ye eklendi (3a).
- Test (412×915, iki parmak hareketi ×2,2): önce ölçek 2,2 → şimdi 1 (kabuk, Bütçe, Okur, EPUB okuma). PDF'nin kendi sayfa yakınlaştırması çalışmaya devam ediyor (1 → 3).

## 131 (13.11.2026) · Doğru açılış ve yer imi · Bağlantıdan geri dönüş · Sayfalar arası seçim · PDF bant vurgu · Kelime kelime takip
**Yer imi ve okuma konumu (EPUB)**
- **Kök neden giderildi:** Bir konum sayfaya çevrilirken (açılış, yer imi, bağlantı, tam ekran) konum bir paragrafın başını gösteriyorsa paragrafın başladığı sayfaya, metin parçasının sonundaysa önceki harflere bakılıyordu. Bu yüzden kitap bir, uzun paragrafta birkaç sayfa önce açılıyordu ve kayma her açılışta birikiyordu. Artık her zaman konumdaki **gerçek harfin ekrandaki yeri** esas alınıyor.
- Kaydedilen konum ve yeni yer imleri, sütun sınırı değil **sayfadaki ilk görünür harftir**. "Cümleyi bölme" düzeni sonradan oturunca hedef yeniden doğrulanır.
- Son konum kaydından **sonra** konmuş bir yer imi varsa (ör. okuma kilidi bitince) kitap o yer iminden açılır.
- Test (1280×800 sağ sayfa ve 412×915 telefon): 3–16 sayfa ilerleyip 3 kez kapat-aç → her seferinde aynı ilk satır. Eski sürüm aynı testte 1–10 sayfa önce açılıyordu. Yer imleri listesinden gitme de aynı sayfayı açıyor.

**Sayfa içi bağlantılar (dipnot vb.)**
- Bağlantıya dokununca okunan tam yer, yer imlerinden ayrı bir **bağlantı geçmişine** yazılır. Altta **↩ Okuduğun yere dön** düğmesi çıkar (× ile kapanır).
- Dipnottaki ↩ / "metne dön" bağlantısı, telefonun **geri tuşu** ve düğme, bağlantıya basmadan önceki **aynı sayfaya** döner (iç içe bağlantılarda sırayla geri gider). Geri tuşu artık kitabı kapatmaz.

**Sayfalar arası seçim (EPUB)**
- Seçerken parmağını ya da fareyi **sayfanın alt (veya sağ) kenarında ~0,5 sn tut** → sonraki sayfaya geçilir, seçim kesilmeden oradan sürer. Kaydırmalı okumada sayfa kendiliğinden aşağı kayar. Vurgu/bağlantı doğru başlangıç-bitiş konumuyla kaydedilir; menü görünen kısmın üstünde açılır. Bölüm sonunda "Seçim bölüm sonunda biter" der.
- Birden çok paragrafa yayılan vurgularda paragraf aralıkları boyanmaz; her satır tek bant.

**PDF**
- **Görsel akış:** harf aralığı geniş ya da iki yana yaslı satırlarda harf arası boşluk kelime sanılıp kelimeler bölünüyordu ("Şim di", satır sonunda yarım kelime). Boşluklar artık satırın kendi istatistiğiyle harf arası / kelime arası diye ayrılıyor. PDF metninde boşluk yoksa harfler görüntüdeki kelimelere paylaştırılıyor; alıntı metni ve sesli okuma kelime kelime geliyor.
- **Bant vurgu:** alıntı ve seçim kelime kelime değil, satır satır tek parça bant (kelime aralıkları dahil), kelimelerin ekrandaki gerçek yerinden çiziliyor. Orijinal sayfa görünümünde de metin katmanı parçaları satır bandına birleşiyor. Eski vurgular da böyle görünür; kayıt değişmez.
- Orijinal sayfa (kaydırmalı) görünümünde seçim sonraki sayfaya taşabilir; vurgu iki sayfada da çizilir (yeni isteğe bağlı alan `ek`).

**Kelime kelime takip çizgisi** (bilgisayarda, sayfalı EPUB; Ayarlar › Satır takibi › **Kelime kelime takip**, varsayılan açık)
- Satır çizgisinin üstünde ince, tema renginde ilerleme çizgisi var. Satırın ilk kelimesinin altından başlar, kelime kelime sağa uzar, alt satıra geçince yeniden ilk kelimeden başlar.
- Fareyle: imlecin olduğu kelimeye kadar uzar. **Otomatik satır** açıkken satır süresi kelimelere bölünür (uzun kelime biraz daha uzun kalır). ↑ ↓ eskisi gibi satır satır gider. Kapatınca yalnız eski satır çizgisi kalır.

## 130 · Bütçe 5.2 · Android 1.12 (12.11.2026) · Notlar yenilendi · Alıntılar sekmesi · Ürün linki
**Notlar**
- **Akıllı sıralama:** en son düzenlenen not en üstte (kartlarda ve Tarih filtresinde son düzenleme tarihi).
- **Sabitle / Başa tuttur** (not › Araçlar › İşlemler): sabitlenenler listenin üstünde **Sabitlenenler** bölümünde durur; *Başa tuttur* notu sabitlenenlerin de en üstüne koyar. Bölümler açılır-kapanır.
- **Tam sayfa düzenleme:** not ekranı tüm ekranı kaplar, alt düğmeler altta sabit.
- **Başlık satırı:** notun ilk satırı ayrı, kalın **Başlık** alanında düzenlenir (Enter → metne geçer; metnin başında Geri → başlığa döner). Kayıt yine tek metin; eski notlar ve yedekler aynen açılır.
- **Tek "Araçlar" bölümü** (varsayılan kapalı): Konu · Etiketler · Renk · İşlemler (Sabitle, Başa tuttur, Favori, Tamam, Bağlantı, İndir, Arşivle, Sil). **Bitti** her zaman görünür.
- **Uygulamalarım** konusu ve **etiketler**: hazır Okur, Tını, Stüdyo, İndeks, Bütçe; "+ Yeni etiket" ile eklenir, "Düzenle" ile silinir (notlar silinmez). Etiketler filtresinde etiket çipleriyle süzülür.
- **Pastel renkler:** kartlarda konu ve etiketler ayrı pastel çiplerle; Defter görünümünde küçük renk noktaları.
- **Madde imi:** Defter görünümünde her not • ile başlar, ilk satır kalın; Klasik temada kart başlıklarının önünde konu renginde küçük nokta.
- Sağ üstteki düğmeler (ara, görünüm, hesap makinesi, menü) Notlar'da tek, sade bir kapsülde.

**Alıntılar** (Bütçe'de **Alıntı** sekmesi; Okur › Alıntılar ve alıntı bağlantıları da buraya açılır)
- Açılır pencere yerine Zikir sayfası düzeninde ayrı sayfa. Üstte **Rastgele alıntı** kartı: **Yeni Alıntı Getir** (yalnız gösterileni değiştirir, hiçbir alıntı silinmez), **Önceki** (geri döner), ★ favori, kitaptan gelen alıntıda **Kitapta** (Okur'da vurgulandığı yerde açar). Seçili filtre/kategori varsa o filtreden getirir.
- Okur tek başına (kabuksuz) açılırsa eski Alıntılar penceresi çalışmaya devam eder.

**Hedef › Ürün linki ekle**
- Bağlantıyı yapıştır (paylaşım metninin içinden de ayıklar; ty.gl gibi kısa bağlantılar açılır) → ad, fiyat ve görsel otomatik gelir, açılır pencerede düzenlenir → **Listeye ekle**.
- Kayıtta görsel + tıklanır ad (siteyi açar), site adı ve **fiyat tarihi**. Aynı ürün bağlantısı ikinci kez eklenirse uyarır (O kaydı aç / Yine de ayrı ekle).
- ⋯ menüsü: **Ürün bilgilerini düzenle**, **Fiyatı siteden yenile** (eski → yeni fark gösterilir), son 12 fiyatlık **fiyat geçmişi**.
- Otomatik alma **yalnız Android uygulamasında** (tarayıcı başka sitenin sayfasını okuyamaz). Fiyat bulunamazsa ya da tarayıcıdaysan elle yazılır. Bot engeli olan sitelerde (ör. bazen Hepsiburada) alma başarısız olabilir.
- Yeni alanlar isteğe bağlıdır (gorsel, site, fiyatTarih, fiyatKaynak, fiyatGecmis); eski hedefler ve yedekler değişmez.
- **Yeni APK gerekir:** https://github.com/aaskinkk-cloud/okur/releases/download/android/okur.apk

## Android 1.11 (08.11.2026) · "Şununla aç" ve "Paylaş" listesinde Okur
- Okur APK'sı artık telefonun **"Şununla aç"** listesinde (Moon+ Reader, Play Kitaplar'ın yanında) ve **Paylaş** menüsünde görünür: Chrome indirmesi, Dosyalar, WhatsApp, Telegram vb. yerden EPUB/PDF açılınca **Okur & Bütçe** seçilir → kitap doğrudan Okur kitaplığına eklenir.
- Dosya türü içeriğinden tanınır (PDF/EPUB imzası); site dosyayı "application/octet-stream" diye gönderse de çalışır. Bu yüzden Okur bazı başka indirmelerde de listede görünebilir; EPUB/PDF olmayan dosyada "Okur yalnız EPUB ve PDF açar" der, hiçbir şey eklemez.
- Uygulama kapalıyken açılırsa sayfa yüklenince eklenir; açıkken aynı pencerede eklenir. Döndürmede aynı kitap ikinci kez eklenmez. Sınır 150 MB (uygulama içi indirmeyle aynı).
- Web sayfaları değişmedi (sürüm 129 kalır). Yalnız yeni APK kurulmalı: https://github.com/aaskinkk-cloud/okur/releases/download/android/okur.apk

## 129 (08.11.2026) · Giriş sayfası gibi başlık · Büyük ilk harf · Baskı teması · Kıvrım süsü
- **Sayfa başlığı** (Görünüm › Sayfa başlığı, kitaba özel) genişledi:
  - Kaynak: **Kitabın kendi · Yazar · Kitap · İlk kelimeler** (o bölümün ilk 5–6 kelimesi) **· Kendi yazım** (en çok **2 satır**; Enter ile alt satır).
  - Boyut: **Büyük** (varsayılan; giriş sayfası gibi: yuvarlak çerçevede bölüm numarası ya da küçük büyük harfle yazar adı, iki satıra kadar büyük başlık, altında silik kıvrım süsü) · **Sade** (tek satır, altında küçük süs).
  - Başlığa sabit yer ayrılır, sayfa değişince metin kaymaz.
- **Büyük ilk harf** (Görünüm › Süsleme): Kapalı · Bölüm başında · **Her sayfada** (sayfanın üst yarısında başlayan ilk paragraf).
  - Yalnız büyük harfle başlayan paragraflara konur (yarım kalan cümlenin devamına konmaz).
  - Paragraf ya da ilk cümle 3+ satırsa üç satırlık, 2 satırsa iki satırlık harf; tek satırsa konmaz (alttaki paragrafı itip bozmasın).
  - Kitaba yalnız sınıf eklenir: metin, yer imleri, alıntılar ve kaldığın yer etkilenmez.
- **Baskı teması** ve **"Baskı · Kitap sayfası"** hazır görünümü: açık gri-kâğıt zemin, koyu siyah yazı, yeni **Baskı** yazı tipi (Tinos; Times benzeri, ücretsiz, uygulamaya gömülü — internetsiz çalışır), bölüm başında büyük harf, kıvrım süsü.
- **Kıvrım** süsü (kendi çizimim) Süsleme'deki süs seçeneklerine eklendi ve varsayılan oldu. Kitabın kendi başlıklarının altındaki düz çizgi de artık bu silik süs.
- **Bölüm sonunda süs** (Süsleme; varsayılan kapalı): her bölüm bitişine ortalı silik süs.
- Ayar düğmeleri 2×2 hizalı (boş hücre yok).
- Test (sunucuda, 412×915 ve 1280×800): dört başlık kaynağı, iki boyut, iki satırlık giriş (3. satır alınmaz), büyük harf iki modda ve iki paragraf düzeninde, Baskı görünümü; 128'deki alıntı kopyalama ve menü gizleme yeniden denendi. Hata yok. Telefonda denenmedi.

## 128 (08.11.2026) · Klasik sayfa başlığı · Alıntıya dokun → kopyala · Menüler kendiliğinden gizlenir · Tek tip geri tuşu
- **Sayfa başlığı** (Görünüm ve okuma › Görünüm › Sayfa başlığı; **kitaba özel**):
  - **Kitabın kendi** (varsayılan, eskisi gibi) · **Yazar · Kitap** · **Kendi yazım** (kutuya yazılan metin).
  - Seçilince her sayfanın üstünde klasik başlık durur: yazar adı küçük büyük harfle, kitap adı yatık, altında ince çizgi. İki sayfa yan yanayken solda yazar, sağda kitap.
  - Bu kitapta kitabın içindeki başlıklar **düz yazı** olur (yanlış bölünmüş "başlık" cümleler metne karışır). Kitabın dosyası değişmez; "Kitabın kendi"ne dönünce eski görünüm geri gelir.
  - Başlığa yer açılır, metin başlığın altında kalmaz. Yalnız EPUB, sayfalı okumada.
- **Alıntıya (vurguya) dokununca kopyalanır**, sayfa çevrilmez: "Alıntı kopyalandı" yazar. 3 sn içinde **tekrar dokununca** alıntı menüsü açılır (renk, not, sil, paylaş). Okuma kilidi açıkken de çalışır. Uzun alıntı kesilmeden, tamamı kopyalanır.
- **Menülerin gizlenmesi** (Ayarlar › Menülerin gizlenmesi): üst ve alt menü açıkken **5 sn** (0–30 sn, 0 = kapalı) dokunulmazsa kendiliğinden gizlenir. Menüde her dokunuş/kaydırma süreyi baştan başlatır; ayar sayfası, içindekiler ya da alıntı menüsü açıkken gizlenmez. Yüzen üst bant da aynı süreye uyar.
- **Alt menüdeki geri tuşu** artık sol üstteki "Kitaplığa dön" tuşuyla aynı simge (‹).
- Küçük düzeltme: vurgunun üzerine dokununca konsola düşen hata giderildi.
- Test (sunucuda, 412×915 ve 1280×800): başlık üç modda, alıntıya dokunma (kopyalandı, sayfa yerinde, ikinci dokunuşta menü), 3 sn'de gizlenme ve dokununca uzama, ayar kartları. Hata yok. Telefonda denenmedi.

## 127 (07.11.2026) · Notlar: başlık sırası, arama ve filtreler varsayılan kapalı
- Üst çubukta **"Notlar" solda, Okur düğmesi hemen sağında**; diğer düğmeler sağa yaslı.
- **Arama kutusu, Aa ve filtre düğmeleri varsayılan kapalı.** Üst çubuktaki **🔍** düğmesiyle açılır/kapanır (açıkken turkuaz).
- Kapalıyken bir filtre ya da arama etkinse liste üstünde **"Gösterilen: Favoriler"** şeridi ve 🔍 üzerinde turuncu nokta çıkar; **Tümü** ile tek dokunuşta sıfırlanır (gizli filtre yüzünden notlar kaybolmuş gibi görünmez).
- Bütçe sürümü 5.1.

## 126 (07.11.2026) · Karadeniz başlığı sadeleşti · Notlar'da Defter görünümü · Güncelleme denetimi · Tasarım standartları
- **Sistem çubuğu:** Bütçe kendi en üst rengini bildirir (Karadeniz: gökyüzü, Notlar: kâğıt, Klasik: zemin); kabuk sistem çubuğunu bu renge boyar — gri bant kalmaz.
- **Karadeniz başlığı:** yeşil cüzdan logosu kaldırıldı; Notlar'da logonun bıraktığı boş satır da kalktı, başlık kısaldı.
- **Notlar › Aa › Kart / Defter:** ilk sarı çizgili defter görünümü seçenek olarak geri geldi. Filtreler, favori (★), tamamlandı çizgisi, arşiv, yerinde yazma ve Enter iki görünümde de çalışır.
- **Güncellemeyi denetle** (Bütçe › menü) Okur & Bütçe kurulu uygulamasında da çalışır: sunucudaki sürümü açık olanla karşılaştırır, yeniyse kendini yeniler, değilse "Uygulama güncel · sürüm 126 · Bütçe 5.0" der.
- **TASARIM-STANDARTLARI.md** eklendi: her düzenlemede sorulmadan uygulanan tasarım kuralları (tam ekran, sistem çubuğu temaya dahil, açılır başlıklar, hizalı düğmeler, eski görünümleri seçenek olarak koruma…).

## 125 (07.11.2026) · Üst sistem bölgesi temaya dahil
- Ayrı düz renkli üst bant kaldırıldı. Ön kamera / sistem çubuğu bölgesini artık uygulamanın **kendi başlığı** boyar: Okur'da kitaplık teması (turkuaz, göl, orman, kâğıt…), Bütçe'de Klasik zemin ya da Karadeniz resmi. Başlık en üstten kesintisiz başlar.
- Sayfa aşağı kaydırılınca bu bölge sayfa renginde ince bir şeritle örtülür; yazı kameranın altına girmez. Bütçe'deki yapışkan özet çubuğu da şeridin altında durur.
- Kitap okurken (Okur) davranış değişmedi. Bütçe sürümü 5.0.

## 124 (07.11.2026) · Notlar: kart görünümü, filtreler, tamamlandı çizgisi, arşiv, TXT indir
- **Notlar** (Bütçe 4.9) yeni görünüm: krem zemin + turkuaz vurgu; her not yuvarlatılmış, hafif gölgeli **kart** (kategori ikonu, ilk satır başlık, ikinci satır önizleme, tarih: Bugün / Dün / gün adı / tarih).
- Üstte **arama** ve **Aa** (Yazı: Düz/Yatık · Önizleme: Kısa/Uzun — eski "1/2 satır" ayarı).
- **Filtreler:** Tümü · Favoriler · Tarih (Bugün / Dün / Bu hafta / Bu ay / aylar, başlıklar açılır-kapanır) · Etiketler (kategoriye göre gruplar + renk süzgeci) · Arşiv (sayı rozeti).
- Kartta **✓ Tamam**: tamamlanan notun üstü hafif çizgiyle çizilir (tekrar dokununca kalkar). **☆ Favori**.
- Karta **tek dokunuş** sarı not kâğıdında düzenlemeyi açar. Alt bölüm: Kategori (Not, İş, Plan, Fikir, Liste, Kitap, Müzik, Önemli + 7 renk etiketi) · Bağlantı · Favori · Tamam / **İndir (TXT, UTF-8)** · **Arşivle** (arşivdeyken Geri yükle) · Sil · Bitti.
- **Arşiv:** not silinmez, ana listeden kalkar; Arşiv filtresinde "Geri yükle" ile döner. Arşivleyince "Geri al" çıkar.
- En üstteki **"Yeni not yaz…"** kartında yerinde yazma ve Enter davranışı aynen sürer; sağ altta sabit **+** düğmesi yeni notu düzenleme ekranında açar (Favoriler filtresindeyken favori olarak).
- Veri: `D.notlar` kayıtlarına isteğe bağlı alanlar eklendi — `kat`, `renk`, `fav`, `bitti`, `arsiv` (zaman). Eski notlar ve yedekler değişmeden okunur; bağlantılar, arama ve tema seçenekleri aynı.
- **Düzeltme — sürekli "Yeni sürüm hazır":** 124 gönderilirken sayfalardaki sürüm etiketi 123 kalmıştı; uygulama her açılışta kendini eski sanıp afiş gösteriyordu. Etiketler 124 yapıldı ve denetim artık sunucudaki sayfanın kendi sürümüyle yapılıyor (sw.js ile değil), böylece numaralar eşleşmese bile afiş döngüye girmez.
- **Düzeltme — Notlar'da Klasik/Karadeniz farkı:** Karadeniz görünümünde Notlar sekmesi de resimli başlık, yeşil vurgu, cam kartlar ve yüzen alt çubukla açılır; Klasik'te krem zemin + turkuaz kalır. (Önceden Notlar sekmesinde Karadeniz resmi gizlendiği için iki görünüm aynı duruyordu.)

## 123 (06.11.2026) · Kitaptan geri ok · Notlar en yeniden eskiye · Enter ile sonraki satır
- Kitap okurken alttaki **Konum** çubuğunun sonunda **← geri ok**: dokununca kitap kapanır, ana sayfaya dönülür.
- **Notlar** (Bütçe 4.8): en üstte her zaman **"Yeni not yaz…"** satırı; yazılan notlar onun altında **en yeniden eskiye** dizilir. Aşağıdaki boş satırlara dokununca da üstteki satırda yazılır.
- Not yazarken **Enter**: not kaydedilir, satırdan çıkılır, imleç yeniden en üstteki boş satıra geçer (Shift+Enter alt satır). Android klavyesi için `beforeinput` yedeği.
- **"Notlar" başlığı** üst çubuğa, Okur düğmesinin yanına taşındı; kâğıttaki arama alanı genişledi.
- İndir › Chrome simgesi Android 1.10'da Chrome'u ayrı pencere/sekmede açar (değişiklik yok; eski APK uygulama içinde açar).
## 122 (06.11.2026) · "Kaldığın yer" penceresi kâğıt kart
- Kitap açılınca çıkan **Kaldığın yer** penceresi küçüldü ve yarı saydam oldu: ekranın altında yüzen krem kâğıt kart (ince kahve çerçeve, buzlu cam), başlık kitap yazı tipinde. Önerilen yer "Kaldığın yerden devam et" düğmesiyle aynı kâğıt kart biçiminde; "Burada kal" kesik çizgili, açıklamalar en çok 2 satır.
## 121 (06.11.2026) · Devam düğmesi · Notlar Okur'da · ana sayfa sadeleşti
- **Kaldığın yerden devam et** yeni biçimde (A · kâğıt kart): krem zemin, ince kahve çerçeve, solda kitap simgesi, kitap yazı tipinde başlık ve altında bölüm · sayfa satırı (önceden görünmüyordu). Diğer temalarda aynı biçim temanın renkleriyle.
- Okur alt gezinmesine **Notlar** sekmesi: Bütçe & Hedef › Notlar'ı açar (aynı notlar, aynı sayfa). Kabukta `OB.git('s:notlar')`, Bütçe'de `bhSekme`.
- **Biten kitaplar** ana sayfada (Tümü) görünmez; Bitenler süzgecinde ve aramada çıkar.
- **Favori Kitaplarım** rafı kaldırıldı (alt gezinmede Favoriler sekmesi var).
## 120 (06.11.2026) · İndir: Chrome'da aç · Android 1.10
- İndir sayfasında her kaynağın ve kayıtlı sitenin yanında küçük **Chrome simgesi**: siteyi doğrudan Chrome'da açar.
- **Kültür Bakanlığı e-Kitap** uygulama içi tarayıcıdan aramaya izin vermediği için ("The requested URL was rejected") doğrudan Chrome'da açılır; indirilen EPUB/PDF Kitap ekle ile eklenir.
- Android 1.10: sayfanın Chrome'u açabilmesi için `OkurAndroid.disAc(adres)`. Eski APK'da simge uygulama içinde açar ve yeni APK'yı kurmanı söyler.
## 119 (06.11.2026) · Bütçe & Hedef'e "Karadeniz" görünümü
- Başlıktaki **palet** düğmesi (ya da Menü › Görünüm) **Klasik ⇄ Karadeniz** arasında geçer; seçim hatırlanır (`bh.gorunum`). Varsayılan Klasik.
- Karadeniz: resimli başlık (gün batımı, deniz, yeşil tepeler ve evler, ince belli çay bardağı, fındıklar), yeşil yuvarlak cüzdan simgesi, el yazısı alt başlık; dönem ve gelir cam kartta (yeşil dönem hapı, altın para simgesi, iri maaş); özet kartında simgeli Toplam/Ödenen/Kalan ve yeşil ilerleme çubuğu; Zikir Çek (turuncu) ve Alıntı (mor) kartları yan yana (açılan tam genişlik); bölümler renkli, yuvarlak, simgeli kartlar (Fatura, Ödeme, Bankalar, Alışveriş, Hedef); alt çubuk yüzen cam şerit. Notlar sekmesi kâğıt görünümünü korur. Bütçe sürümü 4.7.
## 118 (06.11.2026) · Notlar serbest satır · Android 1.9 tarayıcı
- **Notlar:** her not kâğıtta kendi satırında durur; **hangi boş satıra dokunursan orada yazılır** (not o satırda kalır). Dolu satıra dokununca pencere açılır; pencerede **yazıya dokununca düzenleme** açılır (Düzenle düğmesi kaldırıldı).
- Kâğıttaki yazı "Yeni not yaz…" tonunda yumuşak kahve; başlıkta **Düz / Yatık** (italik) seçimi (hatırlanır). Çizgiler daha ince. Notlar sekmesindeyken sayfa zemini, üst ve alt çubuk kâğıda uygun krem tonlarında. Bütçe sürümü 4.6.
- **Android 1.9 (uygulama içi tarayıcı):** bazı devlet siteleri (Kültür Bakanlığı e-Kitap aramasında "The requested URL was rejected") uygulama içi tarayıcı imzasını reddediyordu → tarayıcı artık olağan Chrome kimliğiyle açılır. Üst çubuğa **⇱ Chrome'da aç** düğmesi eklendi (site yine reddederse aynı sayfa Chrome'da açılır).
## 117 (06.11.2026) · Notlar satırı geniş, dolu satır pencere açar
- Notlar kâğıdında yazı satırı kâğıdın neredeyse tüm genişliğinde; satır sonundaki ⤢ (tam pencere) düğmesi kaldırıldı.
- Boş "Yeni not yaz…" satırına dokununca yerinde yazılır; **yazısı olan satıra dokununca** not penceresi açılır (tarih, bağlantılar, Düzenle orada).
- Kâğıttaki yazı bir tık küçük (15 px); pencerelerdeki yazı aynı. Bütçe sürümü 4.5.
## 116 (06.11.2026) · Notlar: + küçük pencere açar
- Bütçe › Notlar'da **+** (ve tam pencere) artık ekranı kaplayan büyük kâğıt yerine üstte **küçük sarı not penceresi** açar (6 satır yükseklik, uzun notta içi kayar, klavye açılınca da görünür). Satıra dokunup yerinde yazma aynen sürer. Bütçe sürümü 4.4.
## 115 (06.11.2026) · İndir sekmesi Kitaplık'ın yerinde · eski sürümde takılma biter
- Alt gezinmede **Kitaplık sekmesi kaldırıldı, yerine İndir** geldi. Sekmeler şöyle: Ana Sayfa · İndir · Alıntılar · İstatistik · Favoriler · Ayarlar. Kitaplık zaten Ana Sayfa'da.
- Uygulama sunucuda yeni sürüm görürse "Yeni sürüm hazır" demeden önce **kendiliğinden bir kez** ağdan yeniden yükleniyor.
- Okur çerçevesi kabuktan eski sürümle açılırsa (yavaş ağda önbellekten geldiyse) bir kez ağdan yeniden yükleniyor.
- Afiş ancak bunlardan sonra hâlâ eski kalırsa çıkıyor.

## 114 (06.11.2026) · "Yeni sürüm hazır" döngüsü düzeltildi
- **Sebep 1:** 112'de sayfanın sürüm etiketi eski (111) kalmıştı. Sayfa kendini hep eski sanıyor, uyarı her açılışta geliyordu.
- **Sebep 2:** Yenile'ye basınca sayfa 3 saniyede gelmezse önbellekteki eski kopya açılıyordu; büyük Okur sayfası yavaş ağda hep eski kalıyordu. Ayrıca önbelleğe alma tek bir dosya inmeyince tümden düşüyordu.
- **Çözüm:**
  - Yenile artık sayfaları önbellekten değil, ağdan bekliyor (30 sn'ye kadar). İnternet yoksa önbellek açılıyor.
  - Önbelleğe alma tek dosya hatasında düşmüyor.
  - Sürüm etiketleri (kabuk, Okur, Bütçe, önbellek) 114'te eşit.

## 113 (06.11.2026) · Kitap indir sekmesi
- Alt gezinmeye **İndir** sekmesi eklendi (Kitaplık'ın yanında). Açılan pencerede yasal ve ücretsiz Türkçe kaynaklar var:
  - **Kültür Bakanlığı e-Kitap** (edebiyat bölümü)
  - **Vikikaynak** (telifi bitmiş eserler)
  - **Project Gutenberg · Türkçe**
  - **Internet Archive · Türkçe**
- **Kendi adresin:** bir site ya da kitap bağlantısı yapıştırılıp açılabiliyor. İstenirse **Sitelerim**'e kaydediliyor, ✕ ile siliniyor.
- **Android uygulamasında** site Okur'un içinde açılıyor; üstte geri, başlık ve kapat çubuğu var. Sitede bir EPUB/PDF indirme bağlantısına dokununca dosya alınıyor ve **kitaplığa kendiliğinden ekleniyor**.
  - Dosya EPUB ya da PDF değilse İndirilenler'e kaydediliyor.
  - Bunun için yeni APK gerekiyor: https://github.com/aaskinkk-cloud/okur/releases/download/android/okur.apk
- **Tarayıcıda** site yeni sekmede açılıyor; indirilen dosya **Kitap ekle** ile ekleniyor. Doğrudan .epub/.pdf bağlantılarını Okur, site izin veriyorsa kendisi alıyor.
- Sürüm bilgisi (112'de eski kalmıştı) düzeltildi: "Yeni sürüm" uyarısı boşuna çıkmıyor.

## 112 (06.11.2026) · Notlar yerinde yazılır · 1/2 satır
- **Bütçe › Notlar:** bir not satırına dokununca pencere açılmıyor; o satır yazı alanına dönüyor ve doğrudan yazılıyor. Yazdıkça kaydediliyor, boş yere dokununca bitiyor.
- En üstteki **"Yeni not yaz…"** satırına ya da kâğıdın boş yerine dokununca hemen yeni not başlıyor. Boş bırakılan not kaydedilmiyor.
- Yazarken satırın sonundaki **⤢** notu tam pencerede açıyor (bağlantı ekleme, silme, kopyalama orada). Üstteki **+** da tam pencerede yeni not açıyor.
- Ana sayfada yazılar bir tık küçüldü (18 → 16 px).
- Başlıktaki **1 satır / 2 satır** düğmesi notların listede bir ya da iki satır görünmesini ve yazılmasını seçiyor; seçim hatırlanıyor.
- Bütçe sürümü 4.3.

## 111 (06.11.2026) · Notlar defter görünümü · sekmeler arası geçiş
- **Bütçe › Notlar** sekmesi sarı not kâğıdı gibi: çizgili sayfada her satırda bir notun ilk satırı, üstte "Notlar", arama ve +. Liste tarih göstermez; tarih yalnız dokununca açılan pencerede.
- **Bütçe & Hedef alt sekmeleri** sıkışmaz; sığmazsa sağa kayar. Sonda **📖 Okur** sekmesi Okur'a geçer.
- **Okur alt gezinmesine Bütçe** sekmesi (en sonda): Bütçe & Hedef'e geçer.
- **Okur › Araçlar:** okuma özeti (Kitap · Okuma süresi · Favori · Okuma oranı/serisi) Araçlar bölümünün içine, araçların altına taşındı.
- Bütçe sürümü 4.2.

## 110 (05.11.2026) · Araçlar akordeonu · Alıntılar alt gezinmede
- Kitaplıktaki araçlar (Kitap ekle, PDF düzenle, Dönüştür, Sesli metin, İndir, Alıntılar, İstatistik, Ayarlar) **Araçlar** başlıklı açılır-kapanır bölümde; her açılışta **kapalı** gelir, başlıkta araçların adları kısaca yazar, dokununca açılır.
- Alt gezinmeye **Alıntılar** sekmesi eklendi (Ana Sayfa · Kitaplık · Alıntılar · İstatistik · Favoriler · Ayarlar); ekrana sığmazsa çubuk sağa kayar.

## 109 (05.11.2026) · Alıntılar Okur'da · Notlar · üç kaynaklı rastgele söz
- **Alıntılar Okur'a taşındı** (Araçlar › Alıntılar): Bütçe & Hedef'teki Alıntılar sekmesinin tüm işlevleri — Kategori / Yazar / Kitap'a göre listeleme, süzgeç hapları (Tümü, ★ Favoriler, kategoriler), arama, Yeni, Düzenle (metin, yazar, kitap, kategori), ★ favori, Kopyala, Paylaş, Yukarı/Aşağı taşı, Sil (+ Geri al), Rastgele. Kitaptan gelen alıntıda **Kitapta** düğmesi vurguya götürür. Kayıtlar eskisi gibi Bütçe verisinde (`butceHedef.v1` › `alintilar`): veri taşınmadı, kaybolmaz; yedek/geri yükleme aynı. Kitap vurguları sayfa açılınca eşitlenir (silinen geri gelmez). Bütçe & Hedef'te Alıntı sekmesi kaldırıldı.
- **Bütçe & Hedef › Notlar** (yeni sekme, Zikir'in yanında): liste yalnız ilk satır + oluşturulma tarihi; dokununca tam not pencerede (uzun not kaydırılır). Yazma ekranı **sarı not kâğıdı** (krem-sarı, koyu kahve yazı, ince çizgiler), yazdıkça kaydedilir; oluşturulma tarihi değişmez, son düzenleme ayrıca tutulur. Sil (geri alınabilir), Kopyala. Veri: `D.notlar` — Bütçe yedeğine dahil.
- **Not içi bağlantı:** yazarken kelimeyi/ifadeyi seç → **Bağlantı** → Alıntı · Not · Kitap · Zikir içinden seç. Notu açınca o ifade altı çizili; dokununca ilgili kayıt açılır (alıntı ve kitap Okur'da, not ve zikir Bütçe'de). Yazma ekranında bağlantılar hap olarak listelenir: ✎ hedefi değiştir, × kaldır; ifade metinden silinirse "ifade metinde yok" uyarısı. Bağlantı metne işaret eklemeden ayrı tutulur (metin temiz kalır).
- **Başlıktaki rastgele söz üç kaynaktan:** kitap alıntıları (Alıntılar + kitap vurguları), zikirler, notlar. Sözün altında küçük kaynak etiketi (KİTAP / ZİKİR / NOT) ve **⟳ Tümü / Kitap / Zikir / Not** seçici (dokununca sırayla değişir, seçim hatırlanır). Tümü'nde önce kaynak sonra kayıt rastgele seçilir; son gösterilenler (havuzun yarısı, en çok 40) tekrar edilmez. Kaynak satırına dokununca kayıt açılır. Uzun zikir/notlarda ilk paragraf, gerekirse cümle sonundan kısaltılır.
- Kabuk: `OB.git('q:…'|'k:…'|'n:…'|'z:…')` ve `OB.kitaplar()`; Bütçe sürümü 4.1.

## 108 (01.11.2026) · Alıntı tüm temalarda
- Başlıktaki söz **tüm temalarda** Alıntılar'dan rastgele gelir (kitap vurguları + Bütçe & Hedef › Alıntılar); altında "— Kitap, Yazar". Her açılışta, kitaptan dönünce ve söze dokununca yenilenir; alıntı yoksa temanın sözü.
- **En çok 2 satır:** önce 70 karaktere kadar olanlardan, yoksa 110, yoksa 240 karaktere kadar olanlardan seçilir; yine de taşarsa 2. satır sonunda "…" ile kesilir. Telefonda Göl ve Kütüphane'de söz çizimin altına girmez.
- Sistem çubuğu tüm temalarda başlık rengini alır (107).

## 107 (01.11.2026) · Sistem çubuğu tasarımda · Kâğıt'ta rastgele alıntı
- Kitaplıkta üstteki sistem çubuğu (saat/pil satırı) ve kamera boşluğu artık başlık çiziminin üst rengini alır (Göl, Orman, Kâğıt, Turkuaz, Kütüphane; Sade'de zemin rengi) — üstte ayrı beyaz şerit kalmaz. Okur `meta[name=okur-ust-renk]` yazar, kabuk bandı ve `theme-color`'ı ona göre boyar; kitap açıkken eskisi gibi kitabın rengi.
- **Kâğıt** temasında başlıktaki söz Alıntılar'dan gelir: kitaplardaki vurgular + Bütçe & Hedef › Alıntılar, rastgele (240 karakterden uzunlar hariç). Kitaplık her açılışta ve kitaptan dönünce yenilenir; söze dokununca başka bir alıntı. Altında "— Kitap, Yazar". Alıntı yoksa eski söz.

## 106 (01.11.2026) · Okur ⇄ Bütçe geçişi başlıkta
- Üstteki ayrı "Okur | Bütçe & Hedef" anahtar çubuğu kaldırıldı. Geçiş artık uygulamaların kendi başlığında: Okur'da büyük "Okur" yazısının yanında **🎯 Bütçe & Hedef** hapı (cam görünümlü, temaya uyar), Bütçe'de başlığın yanında **📖 Okur** hapı (ev düğmesinin yerine).
- Okur başlığı örnekteki gibi: çerçevesiz büyük kitap simgesi + serif "Okur"; telefonda sürüm etiketi başlığın sağ alt köşesinde küçük. Başlık ekranın en üstünden başlar (kamera boşluğu kadar pay).
- Kabuk `window.OB.sec('okur'|'butce')` ile geçiş yapar.

## 105 (01.11.2026) · Kitaplık yeni tasarım
- **Resimli başlık:** büyük "Okur" yazısı, tema sözü, sağda çizim (göl ve dağlar, kitap yığını üstünde ince belli çay bardağı; gece ormanı; kütüphane rafları ve lamba; sepya kır manzarası; turkuaz dalgalar). Arama kutusu başlığın içinde, hap biçiminde.
- **Kitaplık temaları** (başlıktaki palet simgesi): Uygulamaya göre (açıkta Göl, koyuda Orman) · Göl · Orman · Kâğıt · Turkuaz · Kütüphane · Sade. Kitaplık, sayfalar ve pencereler o temanın renklerini alır; okuma sayfasının teması ayrıdır. Seçim hatırlanır.
- **Araçlar** yuvarlak simge + altında ad (PDF düzenle, Dönüştür, Sesli metin, İndir, Alıntılar, İstatistik, Ayarlar, Kitap ekle); telefonda 4'lü iki sıra.
- **İstatistik şeridi:** kitap sayısı, toplam okuma süresi, favori sayısı, okuma serisi (yoksa okuma oranı); dokununca istatistikler / favoriler.
- **Son okunan kitap** kartı: eğik kapak gölgesi, "Son okunan kitap" etiketi, iri başlık, hap biçiminde "Kaldığın yerden devam et".
- **Favori Kitaplarım** rafı (yatay kaydırmalı, "Tümünü gör"), **Kitaplığım** başlığı, hap süzgeçler, kartlarda ilerleme yüzdesi.
- **Alt gezinme (telefon):** Ana Sayfa · Kitaplık · İstatistik · Favoriler · Ayarlar; okurken gizli.
- Var olan düğmeler aynı kimlikleriyle yeni yerlerine taşındı; hiçbir işlev kaldırılmadı.

## Okur & Bütçe — 104 (01.11.2026) · iki uygulama tek çatı altında
- **Okur** ile **Bütçe & Hedef** artık tek uygulama: üstte "Okur | Bütçe & Hedef" geçiş anahtarı, tek simge (açık kitap + altın lira), tek APK.
- Dosyalar: `index.html` = kabuk (geçiş anahtarı, renk/kamera boşluğu, güncelleme afişi, çevrimdışı önbellek) · `okur.html` = Okur (eski index.html) · `butce.html` + `sifre.html` = Bütçe & Hedef (butce reposundan alındı; **bundan sonra Bütçe değişiklikleri burada yapılır**).
- Kitap açılınca üst anahtar gizlenir, kitap tam ekranı kullanır; kitaplığa dönünce geri gelir. Bant rengi açık uygulamanın zeminini alır (Android'de durum çubuğu da).
- Veri ortak: iki uygulama aynı adreste olduğu için kitaplar, vurgular ve bütçe kayıtları aynı depoda. Bütçe sekmesine geçince Okur'daki yeni alıntılar hemen Alıntılar'a gelir.
- Kabukta: Okur'un Milli Emlak gömülü modu ve Bütçe'nin Milli Emlak köprüsü kapalı; sürüm denetimi ve "Yeni sürüm hazır" yalnız kabukta. Bütçe'nin ana sayfa (ev) düğmesi Okur'a geçer.
- Android'de dosya indirmeleri (yedek, dışa aktarım) iki çerçevede de uygulama üzerinden İndirilenler'e kaydedilir.
- Adres değişmedi: aaskinkk-cloud.github.io/okur/ (`?app=butce` ile Bütçe açılır). Sürüm numarası kabukla (index.html meta "surum") ve sw.js V ile birlikte artırılır.
- Android uygulaması (aynı paket, Okur'un verisi korunur): ad "Okur & Bütçe", yeni simge. Bütçe APK'sındaki kayıtlar ayrı depoda olduğundan bir kez yedekle aktarılır (Bütçe APK › yedek al → Okur & Bütçe › Bütçe › yedek yükle).

## Bütçe & Hedef'e alıntı aktarımı (29.10.2026)
- Android uygulamasında vurgular (alıntılar) uygulamanın içine de kaydedilir; **Bütçe & Hedef** uygulaması bunları Alıntılar sekmesine alır. Yalnız Bütçe uygulaması okuyabilir (imza denetimi); başka uygulama erişemez.
- Yeni APK'yı kurduktan sonra Okur'u bir kez aç; mevcut tüm vurgular aktarılır, sonrakiler eklendikçe gider.

## 103 (31.10.2026)
- **Mektup başlıkları** (varsayılan açık; Görünüm › Satır bölme): mektup kitaplarında her mektubun başına çizgiler arasında "✉ 20 Eylül 1943" gibi tarihli başlık. Mektubun başı alıcı/adres satırları, tarih (20. IX. 1943 → 20 Eylül 1943) ve "Sevgili…, Sayın…, Canım…" hitabından bulunur; imza satırı (S. Ali) önceki mektupta kalır. Romanlardaki tek tük hitap için başlık konmaz. Yalnız sınıf/öznitelik eklenir: metin, kaldığın yer, yer imleri değişmez.

## 102 (30.10.2026)
- **Odak şeridini gizle:** şeridin sonundaki küçük **⌄** şeridi küçültür; odak açık kalır, yalnız küçük **⌃ Odak** düğmesi görünür. Ona dokununca şerit geri gelir. Seçim hatırlanır.

## 101 (30.10.2026)
- **Odak cümle şeridinde hızı elle yaz:** şeritteki *100 k/dk ✎* yazısına dokun → kutuya değeri yaz (20–900) → Tamam/Enter. Eskiden yalnız 100·125·150·200·250 arasında dönüyordu. (Hız yazısı *Oto* açıkken görünür.)

## 100 (30.10.2026)
- **Hızı elle yaz (Akış okuma):** alt çubuktaki hız yazısına (ör. *220 k/dk*) dokun → kutuya istediğin değeri yaz → Tamam/Enter. Sessizde kelime/dakika 40–900, seslide hız katı 0,5–2,5×. Aynı kutu Ayarlar › Okuma hızı satırında da var.
- **Alt çubuğu gizle simgesi:** çubuğun üstünde küçük **⌄** — dokununca düğmeler gizlenir, okuma alanı açılır. Gizliyken en altta küçük **⌃** çıkar; dokununca geri gelir.

## 99 (30.10.2026)
- **Sayfa sonunda yarım cümle bırakma** (varsayılan açık; Görünüm › Satır bölme): sayfaya sığmayan son cümle bütün olarak sonraki sayfada başlar, sayfanın altında boşluk kalabilir. Cümlenin önüne görünmez sütun kırığı (span.okb) eklenir; CFI hesabında yok sayıldığı için kaldığın yer, yer imleri ve alıntılar değişmez. Yazı boyu/ekran değişince yeniden hesaplanır, okunan yer korunur. Bir sayfadan uzun cümleler bölünmeden kalır.

## 98 (30.10.2026)
- Odak cümle: hız 100 kelime/dk'dan başlar (100 · 125 · 150 · 200 · 250).
- Odak şeridi (‹ Oto hız › ✕) artık yalnız menü açıkken, alt çubuğun hemen üstünde görünür; okurken yazının üstünü kapatmaz.
- Herhangi bir cümleye (önceki/sonraki paragraf dahil) dokununca o cümle öne çıkar; öne çıkmış cümleye dokununca sonrakine geçer. Boşluğa dokunma eskisi gibi (kenar: ilerle/geri, orta: menü). Sesli okuma açıkken odak sesi izler.

## 97 (30.10.2026)
- Tam ekran düğmesi artık yazı kutusunun sağ üst köşesinde sade bir simge (alt satırdaki büyük düğme kaldırıldı); alt satır: durum yazısı + Bitti.
- Tam ekranda başlık bölümü (Kitap Hakkındaki Yorumum, kitap adı, yazar) aynı görünümde üstte kalır; yazı alanı aşağı doğru ekranın sonuna kadar uzar.

## 96 (30.10.2026)
- Yorumum yazma ekranına **Tam ekran** düğmesi (Bitti'nin yanında): yazı alanı tüm ekranı kaplar, kitap adı üstte küçük, yazı 18 px; "Küçült" ya da Esc ile döner. Kayıt yazdıkça sürer.

## 95 (30.10.2026)
- Odak cümle + sesli okuma: odak artık sesin okuduğu cümleyi izler (kendi zamanlayıcısı ses açıkken durur), kayma yok.
- Odak açıkken cümle zemin vurgusu yok (ne odağın ne sesli okumanın kutusu); yalnız okunan cümle tam renk, gerisi soluk. Normal sesli okumada zemin vurgusu sürer.
- Üst çubuk sığmayınca yatay kayan bant olur; geri düğmesi solda sabit, sağ kenarda devamı olduğunu gösteren solma.

## 94 (30.10.2026)
- **Odak cümle** (üst çubukta üç çizgili simge, basit modda da görünür; yalnız EPUB): okunan cümle tam renkli ve hafif zeminli, diğer metin soluk.
- Dokunma / ses tuşu / ‹ › ile cümle cümle ilerler; sağa kaydırma önceki cümle. Sayfanın son cümlesinden sonra sayfa kendiliğinden çevrilir.
- Alttaki soluk düğme şeridi: ‹ · Oto · hız (150/200/250/300 kelime/dk) · › · ✕. Oto açıkken cümle uzunluğuna göre kendiliğinden ilerler.

## 93 (30.10.2026)
- "Kaldığın yerden devam et" düğmesi taşıyordu: artık kartın tam genişliğinde; bölüm adı ve konum düğmenin içinde ikinci satır, solda simge kutusu, sağda ›.

## 92 (29.10.2026)
- Kitaplıkta "Son okunan kitap" kartında kitap adına dokununca da kitap açılır.
- Kart kısaldı: düğme "Kaldığın yerden devam et" (tek satır), bilgi satırları tek satır; telefonda başlık en çok 2 satır.
- Kitap açılınca üst ve alt menü gelmez (tam ekran, yalnız metin); ekrana dokununca gelir. Üst bant varsayılanı "Kaybolan" yapıldı (Ayarlar › Üst bant › Sabit ile geri alınır).
- Kitap içindeki bölüm başlıkları (h1–h3) klasik: Palatino, ortalı, büyük, hafif harf aralığı, altında ince çizgi.

## 91 (28.10.2026)
- Kitaplık başlığında, sürümün yanında **kaynak etiketi**: yeşil **GitHub**, turuncu **Cloudflare · yedek**, mavi **Milli Emlak**, gri **Yerel dosya** — Okur'un o an hangi sunucudan çalıştığı görünür.

## 90 (27.10.2026)
- Okuma kilidi süresi bitince okunan sayfaya **yer imi** konur (zaten varsa ikinci kez konmaz), kitap kapanır ve **kitaplığa** dönülür.

## 89 (27.10.2026)
- Okuma kilidi sayacı sağ alt köşeye alındı; küçük ve çok silik, okumayı rahatsız etmez (acil çıkış: sayaca 3 sn basılı tut).
- Basit modda üst çubukta **tam ekran** düğmesi de görünür.

## 88 (27.10.2026) — Okuma kilidi
- Üst çubukta **saat** simgesi: "Kaç dakika okumak istiyorsun?" (10 / 15 / 20 / 30 / 45 / 60 dk ya da elle yaz). Süre bitene kadar kitaptan çıkılmaz: geri tuşu, kitaplığa dönüş ve sekmeyi kapatma engellenir; sayfa çevirme, İçindekiler, Yer imi ve Aa çalışır.
- Üstte geri sayım görünür. Uygulama kapanıp açılırsa aynı kitap kendiliğinden açılır, sayaç sürer. Süre bitince titreşim ve bildirim.
- **Acil çıkış:** sayaca 3 saniye basılı tut.
- Telefonda başka uygulamaya geçişi de engellemek için Android **Uygulama sabitleme** önerilir (açıklaması pencerede).

## 87 (27.10.2026) — Basit mod
- **Ayarlar › Ekran › Basit mod:** yalnız okuma — üstte geri, kitap adı, İçindekiler, Yer imi ve Aa; altta ilerleme çubuğu. Arama, sesli okuma, satır takibi, tam ekran düğmesi ve hızlı menü gizlenir (ayardan geri açılır).
- Cloudflare adresinde (pages.dev) varsayılan olarak açıktır.

## Android uygulaması (APK) — 83 (23.10.2026)
**İndir:** https://github.com/aaskinkk-cloud/okur/releases/download/android/okur.apk

- Okur 86: Moon+ Reader görünümü kaldırıldı, Okur'un kendi düğmelerine dönüldü (yazının bir satır yukarıdan başlaması korunur).
- Okur 85: **Moon+ Reader görünümü** (Android uygulamasında): üstte tema renginde şerit (geri · kitap adı · ⋮ menü); altta ilerleme çubuğu, sayfa okları ve iki sıra dolgun simge (İçindekiler, Ara, Yer imi, Sesli oku, Satır takibi, Akış, Görünüm / Kilit, Rastgele tema, Küçült, Büyüt, Yorumum, Sağ sayfa, Kitaplık); açık olanlar renkli görünür. Okuma yazısı bir satır yukarıdan başlar (kameranın altında kalır).
- 1.8 (31.10.2026): **Açılışta "açılamıyor" ekranı** — telefon açılışta bağlantıyı henüz kurmamışken ilk deneme düşüyordu. Artık: 1,5 sn sonra GitHub yeniden denenir → olmazsa telefondaki önbellek kopyası açılır → olmazsa Cloudflare → o da olmazsa hata ekranı (hata kodu yazar) 5 sn'de bir kendiliğinden yeniden dener (6 kez).
- 1.7 (28.10.2026): **Yedek adres** — GitHub sayfası açılmazsa (404, sunucu hatası, bağlantı sorunu) uygulama kendiliğinden Cloudflare kopyasından (ahmet-uygulamalar.pages.dev/okur) açılır; o da açılmazsa "Yeniden dene" ekranı çıkar. Not: Cloudflare kopyasının kitaplığı ayrıdır (kitaplar/yedek orada ayrıca yüklenir).
- 1.6 (26.10.2026): Uygulama simgesi: yeşil zemin üzerinde **açık kitap ve kırmızı yer imi şeridi** (yazısız; Android'in yuvarlak/kare simge biçimine uyar). Ana ekranda web sürümünden ("Ok") ve geçici Cloudflare sürümünden (turuncu bulutlu) ayırt edilir.
- 1.4 / Okur 84: Ortaya dokununca açılan üst menü ekranın en üstünde (saat/pil çubuğunun yerinde) açılır; yazı yine ön kameranın altından başlar.
- 1.3: Ön kamera bölgesindeki siyah şerit kaldırıldı: o bölge sayfanın renginde (temayla birlikte değişir), yazı yine kameranın altından başlar.
- 1.2: Tam ekran kesinleştirildi (pencere tam ekran + yeni ve eski Android yöntemi birlikte, pencere hazır olunca yinelenir). Yeni APK eskisinin üzerine kurulur, veriler silinmez.

- Telefon uygulaması gibi **kalıcı tam ekran**: açılışta tam ekran, hiç çıkmaz. Alttaki tuşlar yukarı kaydırılınca sayfanın **üstüne biner**, sayfa kaymaz/yeniden dizilmez, birkaç saniye sonra kendiliğinden gizlenir.
- Chrome'un "Tam ekrandan çıkmak için…" uyarısı ve kelimeye dokununca çıkan Google paneli bu uygulamada **yoktur**.
- Ortaya dokununca menüler açılır, tekrar dokununca gizlenir. Yazı ön kameranın altına girmez.
- Sayfa GitHub'daki Okur'dur: buraya gönderilen her güncelleme uygulamaya kendiliğinden gelir; APK'yı yeniden kurmak gerekmez.
- Yedek al / dışa aktarım dosyaları **İndirilenler** klasörüne kaydedilir; kitap ve yedek seçimi telefonun dosya seçicisiyle yapılır.
- Kaynak: `android/` klasörü; APK'yı GitHub Actions ("Okur Android APK") derler. İmza anahtarı (`android/okur.jks`) sabit tutulur, böylece yeni sürüm eskisinin üzerine kurulur ve veriler silinmez.
- Not: Uygulamanın verisi Chrome'dakinden ayrıdır; ilk açılışta kitapları ekleyip **Yedeği yükle** ile kayıtları geri getir.

## 82 (23.10.2026) — Tam ekrana geçişte sayfa atlaması / boş sayfa
- Ekran kaydında görüldü: tam ekrana girerken tarayıcı ekran boyunu birkaç adımda değiştiriyor, kitap 3–4 kez yeniden çiziliyordu (boş sayfa → önceki sayfa → boş → bir sonraki sayfa). Artık geçiş boyunca sayfa kâğıt rengi bir örtüyle gizlenir, ekran durulunca **tek kez** yerleşilir ve okunan satıra dönülür; örtü ~1,5 sn sonra kalkar.
- Test: 4 adımlı boy değişimiyle tam ekrana giriş → aynı konum; çıkış → okunan satır ekranda.
- **Chrome sekmesinde** alt tuşlar açılınca tarayıcı sayfanın tamamını aşağı itip geri alıyor (kayıtta görülen titreme); bunu sayfa engelleyemez. Ana ekrandan **yüklenmiş uygulamada** tuşlar sayfanın üstüne biner, sayfa kaymaz.

## 81 (23.10.2026) — Üst boşluk geri alındı
- 80'deki "ilk satır çubuğun hemen altından başlasın" değişikliği geri alındı (yazı ön kameranın altına giriyordu); yazı yine bir satır aşağıdan başlar. 80'deki ayar güncellemesi (Benim ayarlarım) korunur.

## 80 (23.10.2026) — Ayarlar güncellendi, üst boşluk kaldırıldı
- **Benim ayarlarım** (varsayılan + Hazır görünümler'deki "Benim ayarlarım · Yosun") 23.10.2026 01:09 yedeğine göre güncellendi: kenar boşluğu 8, sol 17 / sağ 7 px, harf aralığı 0,01, köşe yuvarlaklığı 2, cümle boşluğu %100 satır, üst bant sabit (yüzen).
- **Telefonda EPUB:** sayfanın iç üst/alt boşluğu çubukların altına alındı; ilk satır üst simge çubuğunun hemen altından başlar, sayfaya en az bir satır daha sığar.

## 79 (23.10.2026) — Benim ayarlarım
- **Varsayılan ayarlar:** İlk kurulumda / uygulama silinip yeniden yüklenince Ahmet'in ayarlarıyla açılır (23.10.2026 yedeği): Yosun tema, serif, yazı %100 (otomatik boyut kapalı), satır 1,25, paragraf arası boşluk, kenar boşluğu 0 (sol 8 / sağ 3 px), çerçevesiz, sayfa genişliği 350, yüzen üst bant, kaybolan menü, kilit, satır takibi, kitap açılınca tam ekran, sesli okuma 1,0×, vurgu rengi #9fd3b0.
- **Temalar › Hazır görünümler:** En üstte **"Benim ayarlarım · Yosun"**; tek dokunuşla bu görünüme dönülür.
- **Değiştirilen ayar:** "Menü açılınca tam ekrandan çık" kapatıldı. Açıkken ortaya her dokunuşta uygulama tam ekrandan çıkıp yeniden giriyordu: alttaki uyarı, sayfanın yeniden dizilmesi, yazı kaybolması ve sayfa atlaması buradan geliyordu. Ayarlar › Ekran'dan yeniden açılabilir (önerilmez).

## 78 (23.10.2026) — Tam ekran alanı
- Tam ekranda üst menü en üste (sistem çubuğunun yerine), alt bant en alta çıkar; okuma alanı üstten ve alttan genişler.
- Tam ekrana giriş/çıkış bilinçli geçiş sayılır: sayfa bir kez yerleşir ve aynı sayfada kalır. Alt gezinme tuşlarının geçici görünmesi yine yok sayılır (yeniden dizilme yok).
- Test: tam ekrana giriş → alan 760→860 px, 1 yerleşim, sayfa aynı; tuşlar 4 kez aç/kapa → 0 ek yerleşim; çıkış → sayfa aynı.

## 77 (23.10.2026) — Tam ekran düğmesi geri
- Kurulu uygulamada gizlenen tam ekran düğmesi yeniden görünür ve çalışır. Düğmeye basınca Chrome kendi "Tam ekrandan çıkmak için…" uyarısını bir kez gösterir (tarayıcı kuralı). Dokununca kendiliğinden tam ekran isteği gönderilmez.

## 76 (22.10.2026) — Kurulu uygulamada tam ekran düğmesi
- Ana ekrandan yüklenen uygulama baştan tam ekran açıldığı için tam ekran düğmesi gizlendi ve basılsa da tam ekran isteği gönderilmez. Önceden düğmeye basınca uyarı çıkıyor, sayfa yeniden diziliyor, yazılar kayboluyor / sayfa değişiyordu.

## 75 (22.10.2026) — Tam ekran uyarısı kesin çözüm
- Sayfanın kendiliğinden tam ekrana geçme istekleri (ilk dokunuşta, açılışta, dosya seçiciden dönünce) **tamamen kaldırıldı**; Chrome'un "Tam ekrandan çıkmak için…" uyarısı ekrana dokununca artık çıkmaz. Tam ekran isteği yalnız tam ekran düğmesine basınca gönderilir. Ana ekrandan yüklenen uygulama zaten tam ekran açılır.

EPUB / PDF okuyucu ve dönüştürücü (Türkçe) — telefonda, internetsiz çalışır; dosyalar cihazdan çıkmaz.

**Uygulamayı aç:** https://aaskinkk-cloud.github.io/okur/

Milli Emlak uygulamasının **Okur** modülü de buradan gelir (sürüm `sw.js`'den okunur, yeni sürüm kendiliğinden iner).

## Taranmış kitapları EPUB'a dönüştürme (OCR)

Metin katmanı olmayan ya da bozuk olan PDF sayfaları Türkçe tanıma (Tesseract) ile yeniden okunur. 67'den itibaren OCR Stüdyo'nun okuma hattı kullanılır:

- Sayfa **300 dpi** çizilir (önceden ~190 dpi).
- Görüntü iyileştirme: tarayıcı/fotokopi **siyah kenarları kırpılır**, **gölge/düzensiz ışık dengelenir**, **kontrast** artırılır, bulanık sayfa **netleştirilir**.
- **Eğim** otomatik düzeltilir.
- Kelime kelime **güven** ölçülür; leke/çizgi gürültüsü atılır. Güveni düşük ve sözlükte olmayan kelimeler 150 bin kelimelik Türkçe sözlükle düzeltilir; güveni yüksek kelimelere (özel adlar dahil) dokunulmaz.

Tanıma bileşenleri ilk kullanımda internetten iner (~15 MB), sonra tarayıcı önbelleğinde kalır.

> 27.10.2026: Hesap geri açıldıktan sonra sayfa yeniden yayımlandı.

## Dosyalar

| Dosya | Açıklama |
|---|---|
| `index.html` | Uygulamanın tamamı (tek dosya) |
| `sw.js` | Çevrimdışı önbellek ve sürüm (`V=P+'…'`) |
| `manifest.webmanifest`, `icon-*.png`, `icon.svg` | Ana ekran simgesi ve uygulama bilgileri |

## Sürüm

**74** (22.10.2026)
- **Kâğıt dokusu ayarı:** Görünüm ve okuma › Tema ve parlaklık altında, **Kâğıt** ve **Doğal kâğıt** temalarında "Kâğıt dokusu" kaydırıcısı (%0–100; 100 = önceki görünüm, 0 = düz kâğıt) ve **Sıfırla** düğmesi. Doku ve kenar gölgesi birlikte silikleşir; sayfa rengi ve yazı değişmez. Ayar kalıcıdır.

**73** (22.10.2026)
- **Kurulu uygulamada da titreme yok:** Küçük ekran boyu değişimleri (alt tuşlar, durum çubuğu) artık tam ekranda, kurulu uygulamada ve normal pencerede hiçbir zaman yeniden dizilme yapmaz; ekran uzarsa sahne büyür, sayfa yerinde kalır. Yalnız döndürmede yeniden yerleşir.
- **Tam ekran uyarısı:** Kurulu uygulama zaten tam ekran olduğu için içeriden tam ekran isteği gönderilmez → Chrome'un "Tam ekrandan çıkmak için…" uyarısı çıkmaz. (Chrome sekmesinde tam ekrana her girişte bu uyarıyı tarayıcı kendisi gösterir; sayfa kapatamaz.)
- **Kelimeye dokununca Google paneli:** Chrome'un "Dokunarak ara" paneli açılmasın diye sayfa ve EPUB çerçeveleri dokunuşu kendisi karşılar. Uzun basıp seçme çalışır.
- "Sessiz ekran" bloğu diğer uygulamalarla ortaktır.

**72** (22.10.2026)
- **Tam ekranda alt tuşlar: titreme / yanıp sönme tamamen kaldırıldı** (Bütçe & Hedef'teki gibi). Tam ekrandayken alttaki gezinme tuşları yukarı itilince okuma alanı hiç yeniden dizilmez; tuşlar sayfanın üstüne biner, kaybolunca aynı sayfa olduğu gibi görünür. v70'teki "1,5 sn sonra yeniden yerleş" adımı kaldırıldı (tuşlar 2–3 sn açık kaldığı için önce kısa, sonra uzun boya iki kez diziliyordu).
- Tam ekran dışında tuşlar kalıcı açılırsa bir kez sakin yerleşim yapılır (satırlar tuşların altında kalmaz). Ekran döndürme normal çalışır.
- Test: tam ekranda 6 kez tuş göster/gizle ve 5 sn açık bekleme → 0 yeniden çizim.

**71** (19.10.2026)
- **Sürüm etiketi düzeltildi:** v69 ve v70'te ekrandaki sürüm yazısı (`<meta name="surum">`) güncellenmemişti; her yerde "sürüm 68 · 15.10.2026" görünüyordu. Milli Emlak modülü sürümü `sw.js`'den okuduğu için etiket düzeltmesinin oraya da inmesi amacıyla sürüm 71'e yükseltildi.
- **Güncelleme kontrolü:** Uygulama açılınca (ve uygulamaya geri dönülünce) sunucudaki sürüme bakar; daha yeniyse hemen indirir ve altta **"Yeni sürüm hazır – Yenile"** çıkar. Yavaş kurum ağında sayfa önbellekten açılsa da eski sürümde kalınmaz.
- **Kural:** Her sürümde `sw.js` (`V=P+'…'`) ve `index.html` içindeki `<meta name="surum" content="…" data-tarih="…">` birlikte değiştirilir.

**70** (17.10.2026)
- **Alt gezinme tuşlarında siyah ekran / titreme giderildi:** Telefonun alt tuşları (veya durum çubuğu) açılıp kapanınca ekran yüksekliği biraz değişiyor, bu da her seferinde kitabı baştan dizdiriyordu (yeniden çizim + konum koruma + boş ekran koruması üst üste). Artık genişlik aynı ve yükseklik farkı küçükse okuma alanı sabit kalır, tuşlar sayfanın üstüne biner; hiçbir şey yeniden çizilmez. Tuşlar kalıcı açık kalırsa menü kapalıyken bir kez sakin yerleşim yapılır. Ekran döndürme normal çalışır. "Menü açılınca tam ekrandan çık" ayarı da artık titretmez.

**69** (17.10.2026)
- **Kaldığın yer hatası düzeltildi:** Kitap açılırken, tam ekran/pencere boyu koruma özelliği konumu kitap henüz yüklenirken (çoğu zaman 1. sayfada) alıp 1–2 sn sonra oraya geri atıyor ve bunu kaydediyordu. Artık açılışta kayıtlı konum korunur; açılış sırasındaki ara konumlar kaydı ezmez.
- **En ileri okunan yer:** Her kitap için en ileri okuduğun yer ayrıca saklanır (geri dönüp okusan da kaybolmaz).
- **Alttan "Kaldığın yer" menüsü:** Kitap açıldığında daha ileride bir yer varsa (en ileri okuduğun yer, en ileri yer imi, en son koyduğun yer imi) alttan seçenekler çıkar: dokun → oraya git, ya da **Burada kal**. "Bir daha sorma" o anki yerleri susturur. Sayfa çevirince menü kapanır.
- **Yer imleri listesi:** Üstte "En ileri okuduğun yer" düğmesi; yer imlerinde **En son konan** ve **En ileri** etiketleri. Eski bir yer imine uğramak artık onu "son" yapmaz. Geride kalan bir yer imine dokununca hangisine gidileceği sorulur.
- Ayarlar › **Kaldığın yeri sor** ile kapatılabilir. Yedek dışa/içe aktarmada en ileri yer de taşınır.

**68** (15.10.2026)
- **Sesi dosyaya kaydet (WAV / MP3):** Ekran paylaşımı kaldırıldı ("Paylaşım izni verilmedi" hatası yok). Metin **Okur sesiyle** (Fahrettin / Fettah / DFKI) doğrudan dosyaya çevrilir ve İndirilenler'e iner; okunmasını beklemek gerekmez, ilerleme ve kalan süre görünür, Vazgeç ile durdurulur. Bilgisayarda ve telefonda aynı çalışır. Okuma hızı ayarı dosyaya da uygulanır. Bilgisayarda eski yöntem (sistem sesi + ekran kaydı) seçenek olarak duruyor.
- **Windows'ta Okur sesi:** Okur sesi telefona özgü değil, tarayıcının içinde çalışır; Windows'ta da Ayarlar › Sesli okuma › **Okur sesi** seçilince okur. Ses dosyaları artık önce Okur'un kendi adresinden (`ses/` klasörü) iner — kurum ağında huggingface/jsdelivr kapalı olsa da çalışır. `ses/` klasörü GitHub Actions'taki **"Okur sesi dosyalarını indir"** iş akışıyla dolar.
- **Tam ekran:** Tam ekrana girip çıkınca ya da pencere boyu değişince kitap aynı sayfada kalır; sayfa numarası atlamaz, kitap düzeni bozulmaz (art arda aç/kapa da kaydırmaz).
- **Sayfa çevirme ve yer imi:** Kitabın dışındaki sol/sağ boşluğa tıklamak sayfa çevirir (sağ → sonraki, sol → önceki). Boşluğa tıklamak artık yer imi koymaz. Yer imi **yalnız sayfanın sağ üst köşesine** tıklayınca/dokununca eklenir veya kaldırılır.
- **OCR motoru OCR Stüdyo ile ortak:** Taranmış PDF okumada OCR Stüdyo'nun gömülü motoru ve Türkçe modeli kullanılır (`ocr-studyo/motor/`); alınamazsa eski yol (jsdelivr) devreye girer.

67 — Taranmış kitap OCR'ı OCR Stüdyo hattıyla: 300 dpi, kenar kırpma, ışık/kontrast/netlik iyileştirme, eğim düzeltme, kelime güvenine göre sözlüklü düzeltme. Kötü taranmış test sayfasında hata %192 → %3,3.  
66 — önceki sürüm.
