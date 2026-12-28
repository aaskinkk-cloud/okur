/* Okur & Bütçe çevrimdışı önbelleği (kabuk + Okur + Bütçe & Hedef). Yalnızca kendi önbelleğini siler (aynı adresteki diğer uygulamalara dokunmaz). */
const P='okur-',V=P+'222';
const SHELL=['./','index.html','okur.html','butce.html','sifre.html','manifest.webmanifest','icon.svg','icon-192.png','icon-512.png','icon-maskable.png','fonts/caveat-latin-400-normal.woff2','fonts/caveat-latin-700-normal.woff2','fonts/caveat-latin-ext-400-normal.woff2','fonts/caveat-latin-ext-700-normal.woff2','fonts/courier-prime-latin-400-normal.woff2','fonts/courier-prime-latin-700-normal.woff2','fonts/courier-prime-latin-ext-400-normal.woff2','fonts/courier-prime-latin-ext-700-normal.woff2','fonts/kalam-latin-400-normal.woff2','fonts/kalam-latin-700-normal.woff2','fonts/kalam-latin-ext-400-normal.woff2','fonts/kalam-latin-ext-700-normal.woff2','fonts/nunito-latin-400-normal.woff2','fonts/nunito-latin-700-normal.woff2','fonts/nunito-latin-ext-400-normal.woff2','fonts/nunito-latin-ext-700-normal.woff2','fonts/patrick-hand-latin-400-normal.woff2','fonts/patrick-hand-latin-ext-400-normal.woff2','fonts/literata-latin-300-italic.woff2','fonts/literata-latin-300-normal.woff2','fonts/literata-latin-600-normal.woff2','fonts/literata-latin-ext-300-italic.woff2','fonts/literata-latin-ext-300-normal.woff2','fonts/literata-latin-ext-600-normal.woff2','fonts/charis-sil-latin-400-italic.woff2','fonts/charis-sil-latin-400-normal.woff2','fonts/charis-sil-latin-700-italic.woff2','fonts/charis-sil-latin-700-normal.woff2','fonts/charis-sil-latin-ext-400-italic.woff2','fonts/charis-sil-latin-ext-400-normal.woff2','fonts/charis-sil-latin-ext-700-italic.woff2','fonts/charis-sil-latin-ext-700-normal.woff2','fonts/libre-baskerville-latin-400-italic.woff2','fonts/libre-baskerville-latin-400-normal.woff2','fonts/libre-baskerville-latin-700-normal.woff2','fonts/libre-baskerville-latin-ext-400-italic.woff2','fonts/libre-baskerville-latin-ext-400-normal.woff2','fonts/libre-baskerville-latin-ext-700-normal.woff2','fonts/literata-latin-400-italic.woff2','fonts/literata-latin-400-normal.woff2','fonts/literata-latin-ext-400-italic.woff2','fonts/literata-latin-ext-400-normal.woff2','fonts/bodoni-moda-latin-400-normal.woff2','fonts/bodoni-moda-latin-400-italic.woff2','fonts/bodoni-moda-latin-ext-400-normal.woff2','fonts/bodoni-moda-latin-ext-400-italic.woff2','fonts/eb-garamond-latin-400-normal.woff2','fonts/eb-garamond-latin-400-italic.woff2','fonts/eb-garamond-latin-500-normal.woff2','fonts/eb-garamond-latin-700-normal.woff2','fonts/eb-garamond-latin-ext-400-normal.woff2','fonts/eb-garamond-latin-ext-400-italic.woff2','fonts/eb-garamond-latin-ext-500-normal.woff2','fonts/eb-garamond-latin-ext-700-normal.woff2']; /* 153: not yazı stilleri, 159: Literata (çevrimdışı) */
const SAYFA=['index.html','okur.html','butce.html','sifre.html'];
/* 220: sayfalar (SAYFA) eksiksiz inmeden yeni sürüm devreye girmez — kurulum düşer, eski sürüm çalışmayı sürdürür, sonra yeniden denenir.
   Yazı tipleri değişmediği için eski önbellekten taşınır; diğer dosyalardan biri inemezse kurulum düşmez. */
self.addEventListener('install',e=>{e.waitUntil(caches.open(V).then(async c=>{
  const al=f=>c.add(new Request(f,{cache:'reload'}));
  await Promise.all(SAYFA.map(al));
  await Promise.all(SHELL.filter(f=>SAYFA.indexOf(f)<0).map(async f=>{try{if(f.indexOf('fonts/')===0){const h=await caches.match(f);if(h)return await c.put(f,h)}await al(f)}catch(x){}}));
  await self.skipWaiting()}))});
/* "Yenile"den sonraki 60 sn sayfalar önbellekten değil, ağdan beklenir (eski sayfa geri gelmesin) */
let taze=0;self.addEventListener('message',e=>{if(e.data==='taze')taze=Date.now()});
self.addEventListener('activate',e=>{e.waitUntil(caches.keys().then(ks=>Promise.all(ks.filter(k=>k.indexOf(P)===0&&k!==V&&k.indexOf('okur-ses')!==0) /* 134: indirilen Okur sesi (okur-ses-*) silinmez */.map(k=>caches.delete(k)))).then(()=>self.clients.claim()))});
self.addEventListener('fetch',e=>{
  const r=e.request;if(r.method!=='GET')return;
  const u=new URL(r.url);
  if(/youtube\.com|ytimg\.com|googlevideo\.com|googleapis\.com|openlibrary\.org|archive\.org|wsrv\.nl/.test(u.hostname))return; /* her zaman ağdan */
  if(/\/ses\/|\/ocr-studyo\/motor\/|\.onnx(\.json)?$|piper_phonemize|ort-wasm|ort\.wasm|piper-[\w-]+\.js$/.test(u.pathname))return; /* büyük ses/OCR dosyaları: uygulama kendi önbelleğinde tutar */
  if(/[?&]k=\d+$/.test(u.search))return; /* sürüm denetimi: hep ağdan, önbelleğe yazılmaz */
  if(r.mode==='navigate'){
    /* Sayfa adı (kabuk, Okur, Bütçe, Şifre Kasası) kendi adıyla önbelleğe yazılır — çerçeveler birbirinin yerine geçmez */
    const son=u.pathname.split('/').pop(),ad=SAYFA.indexOf(son)>-1?son:'index.html';
    /* 220: ÖNCE TELEFONDAKİ KOPYA — açılış internetin hızına bağlı değildir. Yeni sürüm arka planda kurulur (install), hazır olunca "Yeni sürüm hazır" çıkar.
       Aynı sürüm numarasıyla değişen sayfa (etag farklı) arka planda önbelleğe yazılır, bir sonraki açılışta gelir. Farklı sürüm numaralı sayfa tek başına yazılmaz (kabuk ile Okur ayrı sürümde kalmasın). */
    const iste=()=>fetch(r.url.replace(/[?#].*$/,''),{cache:'no-cache',credentials:'same-origin'});
    const oku=()=>caches.match(ad,{cacheName:V});
    const zorla=Date.now()-taze<60000||/[?&]taze=/.test(u.search);
    if(zorla){ /* Yenile: ağdan, TAMAMI inince; 8 sn'de inmezse eldeki kopya (boş ekran yok), geç gelen yine yazılır */
      const net=iste().then(async res=>{if(!res||!res.ok)throw 0;const g=await res.blob(),hd=new Headers(res.headers);hd.delete("content-encoding");hd.delete("content-length");const y=new Response(g,{status:200,headers:hd});await(await caches.open(V)).put(ad,y.clone());return y});
      e.waitUntil(net.catch(()=>{}));
      e.respondWith(Promise.race([net,new Promise((_,no)=>setTimeout(no,8000))]).catch(()=>oku().then(h=>h||net)));
      return;
    }
    e.respondWith(oku().then(h=>{
      if(!h)return iste().then(res=>{if(res&&res.ok){const c=res.clone();e.waitUntil(caches.open(V).then(x=>x.put(ad,c)))}return res});
      e.waitUntil(iste().then(async res=>{if(!res||!res.ok)return;const t=res.headers.get('etag');if(t&&t===h.headers.get('etag')){if(res.body)res.body.cancel();return}
        const y=res.clone(),no=m=>(/<meta name="surum" content="(\d+)"/.exec(m)||[])[1];const eski=h.clone();
        if(no(await res.text())===no(await eski.text()))await(await caches.open(V)).put(ad,y);else self.registration.update()}).catch(()=>{}));
      return h.clone()}));
    return;
  }
  e.respondWith(caches.match(r).then(hit=>{
    const net=fetch(r).then(res=>{if(res&&(res.ok||res.type==='opaque')){const c=res.clone();caches.open(V).then(x=>x.put(r,c))}return res}).catch(()=>hit);
    return hit||net;
  }));
});
