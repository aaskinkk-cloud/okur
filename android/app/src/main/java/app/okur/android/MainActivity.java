package app.okur.android;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Base64;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import android.webkit.CookieManager;
import android.webkit.URLUtil;
import android.webkit.WebResourceRequest;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.view.Gravity;
import android.util.TypedValue;
import org.json.JSONObject;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;

/**
 * Okur — Android kabuğu.
 * Sayfa: https://aaskinkk-cloud.github.io/okur/ (GitHub'a gönderilen her güncelleme kendiliğinden gelir, çevrimdışı da açılır).
 * Ekran: kalıcı tam ekran. Alttaki tuşlar kaydırılınca sayfa yeniden boyutlanmaz ve kaymaz, yalnız alt menü tuşların üstüne çıkar (AltCubuk);
 * birkaç saniye sonra kendiliğinden gizlenir. Chrome'un "Tam ekrandan çıkmak için…" uyarısı ve "Dokunarak ara" paneli bu uygulamada yoktur.
 */
public class MainActivity extends Activity {
    private static final String ADRES = "https://aaskinkk-cloud.github.io/okur/";
    /** GitHub açılmazsa (404, sunucu hatası, bağlantı yok) sayfa buradan açılır. */
    private static final String YEDEK = "https://ahmet-uygulamalar.pages.dev/okur/";
    private boolean yedekte = false;
    /* 1.8: açılışta bağlantı henüz hazır değilse ilk deneme düşüyor → önce aynı adres yeniden denenir, sonra önbellekten, sonra yedek; hata ekranı kendiliğinden yeniden dener */
    private int deneme = 0, otoDeneme = 0;
    private boolean sayfaHata = false;
    private static final int DOSYA_SEC = 41;
    private WebView web;
    private SesMotoru sesMotoru; private FilmKopru film;
    @Override protected void onDestroy() { if (altCubuk != null) altCubuk.bitir(); if (sesMotoru != null) sesMotoru.kapat(); if (film != null) film.bitir(); super.onDestroy(); }
    private ValueCallback<Uri[]> dosyaCb;
    private android.widget.FrameLayout kap;
    private AltCubuk altCubuk;
    private int kameraPx = 0, kameraYanPx = 0; // 1.19: yatayda kamera yandadır

    /** Ön kamera yüksekliğini sayfaya bildirir (CSS: --kamera). Üst menü en üstte açılır, yazı kameranın altından başlar. */
    private void kameraYaz() {
        if (web == null) return;
        float d = getResources().getDisplayMetrics().density;
        int css = Math.round(kameraPx / d);
        web.evaluateJavascript("document.documentElement.style.setProperty('--kamera','" + css + "px');document.documentElement.style.setProperty('--kamYan','" + Math.round(kameraYanPx / d) + "px');try{RUI&&RUI.open&&RUI.vfit()}catch(e){}", null);
    }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        Window w = getWindow();
        w.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams lp = w.getAttributes();
            lp.layoutInDisplayCutoutMode = WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES; // ekranın tamamı (kamera bölgesi dahil) kullanılır
            w.setAttributes(lp);
        }
        web = new WebView(this);
        web.setBackgroundColor(0xFFDAE4D4);
        /* Kamera bölgesi siyah şerit olarak kalmasın: kap, sayfanın renginde boyanır; yazı kameranın altından başlar. */
        kap = new android.widget.FrameLayout(this);
        kap.setBackgroundColor(0xFFDAE4D4);
        kap.addView(web, new android.widget.FrameLayout.LayoutParams(-1, -1));
        setContentView(kap);
        altCubuk = new AltCubuk(this, web, this::cubukGizle);
        kap.setOnApplyWindowInsetsListener((v, ins) -> {
            altCubuk.yer(ins);
            int ust = 0, sol = 0, sag = 0;
            if (Build.VERSION.SDK_INT >= 28 && ins.getDisplayCutout() != null) {
                ust = ins.getDisplayCutout().getSafeInsetTop();
                sol = ins.getDisplayCutout().getSafeInsetLeft();
                sag = ins.getDisplayCutout().getSafeInsetRight();
            }
            kameraPx = ust; kameraYanPx = Math.max(sol, sag);
            kameraYaz();
            return ins;
        });

        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setDatabaseEnabled(true);
        s.setAllowFileAccess(false);
        s.setMediaPlaybackRequiresUserGesture(false);
        s.setLoadWithOverviewMode(true);
        s.setUseWideViewPort(true);
        s.setTextZoom(100);
        s.setUserAgentString(s.getUserAgentString() + " OkurAndroid/1");
        web.addJavascriptInterface(new Kopru(), "OkurAndroid");
        sesMotoru = new SesMotoru(this, web); web.addJavascriptInterface(sesMotoru, "OkurSes"); // telefonun sesleri
        film = new FilmKopru(this, web); web.addJavascriptInterface(film, "OkurFilm"); // film sesleri, yerel motor

        web.setWebViewClient(new WebViewClient() {
            /* 1.13: dış bağlantı (Trendyol, Hepsiburada, LCW, Decathlon…) uygulamanın içinde açılmasın: ana çerçevede başka siteye geçiş
               sisteme verilir; Android ürünü kendi uygulamasında (yoksa tarayıcıda) açar. Uygulamanın kendi adresleri ve Google girişleri içerde kalır. */
            @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r) {
                Uri u = r.getUrl(); String sc = u.getScheme(), h = u.getHost() == null ? "" : u.getHost().toLowerCase();
                if (!r.isForMainFrame()) return false;
                if ("http".equals(sc) || "https".equals(sc)) {
                    if (icAdres(h)) return false;
                    uygulamadaAc(u.toString()); return true;
                }
                if ("about".equals(sc) || "data".equals(sc) || "blob".equals(sc) || "javascript".equals(sc)) return false;
                uygulamadaAc(u.toString()); return true;
            }
            @Override public void onPageStarted(WebView v, String url, android.graphics.Bitmap fav) { if (url != null && url.startsWith("http")) sayfaHata = false; }
            @Override public void onPageFinished(WebView v, String url) {
                if (url != null && url.startsWith("http") && !sayfaHata) { deneme = 0; otoDeneme = 0; v.getSettings().setCacheMode(WebSettings.LOAD_DEFAULT);
                    sayfaHazir = true; if (bekleyen != null) { final Runnable r = bekleyen; bekleyen = null; v.postDelayed(r, 600); } }
                v.evaluateJavascript(INDIR_JS, null); kameraYaz(); altCubuk.sayfayaYaz(); tamEkran(); }
            @Override public void onReceivedHttpError(WebView v, android.webkit.WebResourceRequest r, android.webkit.WebResourceResponse res) {
                if (r.isForMainFrame() && res != null && (res.getStatusCode() == 404 || res.getStatusCode() >= 500)) { sayfaHata = true; yedegeGec(v, "HTTP " + res.getStatusCode()); }
            }
            @Override public void onReceivedError(WebView v, android.webkit.WebResourceRequest r, android.webkit.WebResourceError e) {
                if (r.isForMainFrame()) { sayfaHata = true; yedegeGec(v, e.getErrorCode() + " " + e.getDescription()); }
            }
        });
        web.setWebChromeClient(new WebChromeClient() {
            @Override public boolean onShowFileChooser(WebView v, ValueCallback<Uri[]> cb, FileChooserParams p) {
                if (dosyaCb != null) dosyaCb.onReceiveValue(null);
                dosyaCb = cb;
                Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT);
                i.addCategory(Intent.CATEGORY_OPENABLE);
                i.setType("*/*");
                i.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, p.getMode() == FileChooserParams.MODE_OPEN_MULTIPLE);
                try { startActivityForResult(i, DOSYA_SEC); } catch (Exception e) { dosyaCb = null; return false; }
                return true;
            }
        });
        if (b != null) web.restoreState(b); else web.loadUrl(ADRES);
        tamEkran();
        gelenIsle(getIntent());
    }

    /** Kalıcı tam ekran: sistem çubukları gizli; kaydırınca geçici görünür ve sayfanın üstüne biner.
     *  Hem yeni (Android 11+) hem eski yöntem birlikte uygulanır; pencere hazır olmadan çağrılırsa bir sonraki karede yinelenir. */
    private void tamEkran() {
        final Window w = getWindow();
        final View d = w.getDecorView();
        w.addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);
        int yerlesim = View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION;
        /* Android 11+: gizlemeyi aşağıdaki denetleyici yapar; eski IMMERSIVE_STICKY bayrağı çubuğu geçici (üste binen) kipe zorluyordu */
        d.setSystemUiVisibility(Build.VERSION.SDK_INT >= 30 ? yerlesim : yerlesim | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY | View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION);
        if (Build.VERSION.SDK_INT >= 30) {
            Runnable r = this::cubukGizle;
            r.run();
            d.post(r);
            d.postDelayed(r, 300);
        }
    }

    private void cubukGizle() {
        if (Build.VERSION.SDK_INT < 30) return;
        WindowInsetsController c = getWindow().getDecorView().getWindowInsetsController();
        if (c == null) c = getWindow().getInsetsController();
        if (c == null) return;
        c.setSystemBarsBehavior(1); /* BEHAVIOR_DEFAULT: açılınca uygulamaya yer bildirilir (AltCubuk) */
        c.hide(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
    }

    @Override public boolean dispatchTouchEvent(android.view.MotionEvent ev) { if (altCubuk != null) altCubuk.dokunus(ev); return super.dispatchTouchEvent(ev); }
    @Override public void onWindowFocusChanged(boolean f) { super.onWindowFocusChanged(f); if (f) tamEkran(); }
    @Override protected void onResume() { super.onResume(); tamEkran(); if (web != null) web.onResume(); }
    @Override protected void onPause() { if (web != null) web.onPause(); super.onPause(); }
    @Override protected void onSaveInstanceState(Bundle o) { super.onSaveInstanceState(o); if (web != null) web.saveState(o); }

    @Override public void onBackPressed() {
        if (tarKap != null && tarKap.getVisibility() == View.VISIBLE) { if (tar.canGoBack()) tar.goBack(); else tarayiciKapat(); return; }
        if (web != null && web.canGoBack()) web.goBack(); else super.onBackPressed();
    }

    /* ---------- v113: uygulama içi tarayıcı (Kitap indir) ----------
       Site Okur'un üstünde açılır; sitede EPUB/PDF indirilince dosya alınır ve Okur kitaplığına eklenir. */
    private LinearLayout tarKap; private WebView tar; private TextView tarBaslik;
    private File indirDosya; private String indirAd, indirTur;
    private int dp(int v) { return Math.round(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, v, getResources().getDisplayMetrics())); }
    private TextView tarDugme(String t) {
        TextView b = new TextView(this); b.setText(t); b.setTextColor(0xFFFFFFFF); b.setTextSize(22); b.setGravity(Gravity.CENTER);
        b.setLayoutParams(new LinearLayout.LayoutParams(dp(48), dp(44))); return b;
    }
    private void tarayiciAc(String url) {
        if (tarKap == null) {
            tarKap = new LinearLayout(this); tarKap.setOrientation(LinearLayout.VERTICAL); tarKap.setBackgroundColor(0xFFFFFFFF);
            LinearLayout bar = new LinearLayout(this); bar.setOrientation(LinearLayout.HORIZONTAL); bar.setGravity(Gravity.CENTER_VERTICAL);
            bar.setBackgroundColor(0xFF2C6B3C); bar.setPadding(dp(2), kameraPx + dp(2), dp(2), dp(2));
            TextView geri = tarDugme("‹"), kapat = tarDugme("✕"), dis = tarDugme("⇱");
            dis.setContentDescription("Chrome'da aç");
            dis.setOnClickListener(v -> { String u = tar.getUrl(); if (u == null) return; Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse(u)); i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                try { i.setPackage("com.android.chrome"); startActivity(i); } catch (Exception e) { try { i.setPackage(null); startActivity(i); } catch (Exception e2) { } } });
            geri.setOnClickListener(v -> { if (tar.canGoBack()) tar.goBack(); else tarayiciKapat(); });
            kapat.setOnClickListener(v -> tarayiciKapat());
            tarBaslik = new TextView(this); tarBaslik.setTextColor(0xFFFFFFFF); tarBaslik.setTextSize(15); tarBaslik.setSingleLine(true);
            tarBaslik.setEllipsize(android.text.TextUtils.TruncateAt.END);
            bar.addView(geri); bar.addView(tarBaslik, new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)); bar.addView(dis); bar.addView(kapat);
            tar = new WebView(this);
            WebSettings ts = tar.getSettings(); ts.setJavaScriptEnabled(true); ts.setDomStorageEnabled(true); ts.setLoadWithOverviewMode(true); ts.setUseWideViewPort(true);
            /* 1.9: bazı devlet siteleri (ör. Kültür Bakanlığı e-Kitap) uygulama içi tarayıcı imzasını ("; wv") reddediyor → olağan Chrome kimliği */
            try { ts.setUserAgentString(ts.getUserAgentString().replace("; wv", "").replaceAll(" Version/[0-9.]+", "")); } catch (Exception e) { }
            ts.setSupportZoom(true); ts.setBuiltInZoomControls(true); ts.setDisplayZoomControls(false); ts.setAllowFileAccess(false);
            try { CookieManager.getInstance().setAcceptThirdPartyCookies(tar, true); } catch (Exception e) { }
            tar.setWebViewClient(new WebViewClient() {
                @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r) {
                    String sc = r.getUrl().getScheme();
                    if ("http".equals(sc) || "https".equals(sc)) return false;
                    try { startActivity(new Intent(Intent.ACTION_VIEW, r.getUrl())); } catch (Exception e) { }
                    return true;
                }
                @Override public void onPageStarted(WebView v, String u, android.graphics.Bitmap f) { try { tarBaslik.setText(Uri.parse(u).getHost()); } catch (Exception e) { } }
            });
            tar.setWebChromeClient(new WebChromeClient() {
                @Override public void onReceivedTitle(WebView v, String t) { if (t != null && !t.isEmpty()) tarBaslik.setText(t); }
            });
            tar.setDownloadListener((u, ua, cd, mt, len) -> indir(u, ua, cd, mt));
            tarKap.addView(bar, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
            tarKap.addView(tar, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f));
            kap.addView(tarKap, new android.widget.FrameLayout.LayoutParams(-1, -1));
        }
        tarKap.setVisibility(View.VISIBLE);
        if (url != null && !url.equals(tar.getUrl())) tar.loadUrl(url);
    }
    private void tarayiciKapat() { if (tarKap != null) tarKap.setVisibility(View.GONE); }
    private void ileti(String m) { runOnUiThread(() -> Toast.makeText(MainActivity.this, m, Toast.LENGTH_LONG).show()); }
    private void indir(String u, String ua, String cd, String mt) {
        String ad0 = URLUtil.guessFileName(u, cd, mt);
        ileti("İndiriliyor: " + ad0);
        new Thread(() -> {
            try {
                HttpURLConnection c = (HttpURLConnection) new URL(u).openConnection();
                c.setInstanceFollowRedirects(true); c.setConnectTimeout(20000); c.setReadTimeout(90000);
                String ck = CookieManager.getInstance().getCookie(u); if (ck != null) c.setRequestProperty("Cookie", ck);
                if (ua != null) c.setRequestProperty("User-Agent", ua);
                int kod = c.getResponseCode(); if (kod >= 400) throw new Exception("sunucu " + kod + " döndü");
                File dir = new File(getCacheDir(), "indir"); dir.mkdirs();
                File[] eski = dir.listFiles(); if (eski != null) for (File x : eski) x.delete();
                File f = new File(dir, "kitap.bin"); long top = 0;
                try (InputStream in = c.getInputStream(); FileOutputStream o = new FileOutputStream(f)) {
                    byte[] b = new byte[65536]; int n;
                    while ((n = in.read(b)) > 0) { o.write(b, 0, n); top += n; if (top > 150L * 1024 * 1024) throw new Exception("dosya 150 MB'tan büyük"); }
                }
                teslim(f, ad0, mt, false);
            } catch (Exception e) { ileti("İndirilemedi: " + e.getMessage()); }
        }).start();
    }

    /** İndirilen ya da dışarıdan açılan dosyayı tanır (PDF/EPUB) ve Okur kitaplığına aktarır; değilse İndirilenler'e bırakır. Arka iş parçacığında çağrılır. */
    private void teslim(File f, String ad0, String mt, boolean disaridan) throws Exception {
        byte[] h = new byte[64]; int hn;
        try (InputStream in = new java.io.FileInputStream(f)) { hn = in.read(h); }
        String bas = hn > 0 ? new String(h, 0, hn, "ISO-8859-1") : "";
        String tur = bas.startsWith("%PDF") ? "application/pdf" : (bas.startsWith("PK") && bas.contains("epub")) ? "application/epub+zip" : null;
        String ad = ad0 == null || ad0.isEmpty() ? "kitap" : ad0;
        if (tur == null && disaridan) { ileti("Okur yalnız EPUB ve PDF açar: " + ad); f.delete(); return; }
        if (tur == null) {
            if (Build.VERSION.SDK_INT >= 29) {
                ContentValues cv = new ContentValues(); cv.put(MediaStore.Downloads.DISPLAY_NAME, ad);
                cv.put(MediaStore.Downloads.MIME_TYPE, mt == null || mt.isEmpty() ? "application/octet-stream" : mt);
                Uri du = getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, cv);
                try (OutputStream o = getContentResolver().openOutputStream(du); InputStream in = new java.io.FileInputStream(f)) { byte[] b = new byte[65536]; int n; while ((n = in.read(b)) > 0) o.write(b, 0, n); }
                ileti("Bu dosya EPUB ya da PDF değil; İndirilenler'e kaydedildi: " + ad);
            } else ileti("Bu dosya EPUB ya da PDF değil; Okur açamaz.");
            f.delete(); return;
        }
        if (tur.endsWith("pdf") && !ad.toLowerCase().endsWith(".pdf")) ad = ad.replaceAll("\\.(bin|php|aspx?)$", "") + ".pdf";
        if (tur.endsWith("zip") && !ad.toLowerCase().endsWith(".epub")) ad = ad.replaceAll("\\.(bin|zip|php|aspx?)$", "") + ".epub";
        indirDosya = f; indirAd = ad; indirTur = tur;
        final String a = ad, t = tur; final long boy = f.length();
        final Runnable gonder = () -> {
            tarayiciKapat();
            Toast.makeText(MainActivity.this, "Kitaplığa ekleniyor: " + a, Toast.LENGTH_SHORT).show();
            web.evaluateJavascript("window.okurIndirildi&&window.okurIndirildi(" + JSONObject.quote(a) + "," + boy + "," + JSONObject.quote(t) + ")", null);
        };
        runOnUiThread(() -> { if (sayfaHazir) gonder.run(); else bekleyen = gonder; }); // soğuk açılışta sayfa yüklenince gönderilir
    }

    /* ---------- 1.11: "Şununla aç" ve "Paylaş" ile gelen EPUB/PDF ----------
       Dosyalar, Chrome indirmeleri, WhatsApp vb. Okur'u seçince dosya kitaplığa eklenir. */
    private boolean sayfaHazir = false;
    private Runnable bekleyen = null;
    @Override protected void onNewIntent(Intent i) { super.onNewIntent(i); setIntent(i); gelenIsle(i); }
    private void gelenIsle(Intent i) {
        if (i == null) return;
        String a = i.getAction(); Uri u = null;
        if (Intent.ACTION_VIEW.equals(a)) u = i.getData();
        else if (Intent.ACTION_SEND.equals(a)) { try { u = i.getParcelableExtra(Intent.EXTRA_STREAM); } catch (Exception e) { } }
        if (u == null) return;
        setIntent(new Intent(this, MainActivity.class)); // döndürme/yeniden açılışta aynı kitap ikinci kez eklenmesin
        final Uri kaynak = u; final String mt = i.getType();
        String ad = null;
        try (android.database.Cursor c = getContentResolver().query(kaynak, new String[]{ android.provider.OpenableColumns.DISPLAY_NAME }, null, null, null)) {
            if (c != null && c.moveToFirst()) ad = c.getString(0);
        } catch (Exception e) { }
        if (ad == null || ad.isEmpty()) ad = kaynak.getLastPathSegment();
        final String ad0 = ad == null ? "kitap" : ad.replaceAll(".*/", "");
        ileti("Okur'a alınıyor: " + ad0);
        new Thread(() -> {
            try {
                File dir = new File(getCacheDir(), "indir"); dir.mkdirs();
                File[] eski = dir.listFiles(); if (eski != null) for (File x : eski) x.delete();
                File f = new File(dir, "kitap.bin"); long top = 0;
                try (InputStream in = getContentResolver().openInputStream(kaynak); FileOutputStream o = new FileOutputStream(f)) {
                    if (in == null) throw new Exception("dosya okunamadı");
                    byte[] b = new byte[65536]; int n;
                    while ((n = in.read(b)) > 0) { o.write(b, 0, n); top += n; if (top > 150L * 1024 * 1024) throw new Exception("dosya 150 MB'tan büyük"); }
                }
                teslim(f, ad0, mt, true);
            } catch (Exception e) { ileti("Açılamadı: " + e.getMessage()); }
        }).start();
    }

    @Override protected void onActivityResult(int req, int res, Intent d) {
        if (req == DOSYA_SEC && dosyaCb != null) {
            Uri[] r = null;
            if (res == RESULT_OK && d != null) {
                if (d.getClipData() != null) {
                    int n = d.getClipData().getItemCount(); r = new Uri[n];
                    for (int i = 0; i < n; i++) r[i] = d.getClipData().getItemAt(i).getUri();
                } else if (d.getData() != null) r = new Uri[]{ d.getData() };
            }
            dosyaCb.onReceiveValue(r); dosyaCb = null;
            return;
        }
        super.onActivityResult(req, res, d);
    }

    /** 1.8: GitHub açılmazsa: 1) 1,5 sn sonra yeniden dene 2) önbellekteki kopyayı aç 3) Cloudflare 4) hata ekranı — 5 sn'de bir kendiliğinden yeniden dener. */
    private void yedegeGec(WebView v, String neden) {
        runOnUiThread(() -> {
            if (!yedekte && deneme == 0) { deneme = 1; v.postDelayed(() -> v.loadUrl(ADRES), 1500); return; }
            if (!yedekte && deneme == 1) { deneme = 2; v.getSettings().setCacheMode(WebSettings.LOAD_CACHE_ELSE_NETWORK); v.postDelayed(() -> v.loadUrl(ADRES), 800); return; }
            if (!yedekte) { yedekte = true; v.getSettings().setCacheMode(WebSettings.LOAD_DEFAULT);
                Toast.makeText(MainActivity.this, "GitHub açılmadı (" + neden + ") — yedek adresten (Cloudflare) açılıyor", Toast.LENGTH_LONG).show(); v.loadUrl(YEDEK); return; }
            otoDeneme++;
            v.loadDataWithBaseURL(null,
                "<html><body style='font:18px sans-serif;background:#dae4d4;color:#25362a;padding:40px 24px;text-align:center'>"
                + "<p>Okur şu an açılamıyor.<br>İnternet bağlantını kontrol et.</p><p style='font-size:13px;opacity:.6'>" + neden + "</p>"
                + (otoDeneme <= 6 ? "<p style='font-size:14px;opacity:.75'>Birkaç saniye içinde kendiliğinden yeniden denenecek…</p>" : "")
                + "<p><a href='" + ADRES + "' style='display:inline-block;margin-top:16px;padding:14px 22px;border-radius:12px;background:#2c6b3c;color:#fff;text-decoration:none'>Yeniden dene</a></p></body></html>",
                "text/html", "utf-8", null);
            if (otoDeneme <= 6) v.postDelayed(() -> { yedekte = false; deneme = 1; v.loadUrl(ADRES); }, 5000);
        });
    }

    private void renkUygula(String c) {
        try {
            int r = android.graphics.Color.parseColor(c.trim());
            kap.setBackgroundColor(r); web.setBackgroundColor(r); getWindow().getDecorView().setBackgroundColor(r);
        } catch (Exception e) { }
    }

    private static boolean icAdres(String h) {
        return h.endsWith("github.io") || h.endsWith("pages.dev") || h.endsWith("githubusercontent.com") || h.equals("google.com") || h.endsWith(".google.com")
            || h.endsWith("googleusercontent.com") || h.endsWith("gstatic.com") || h.equals("localhost");
    }
    /** Bağlantıyı Android'e verir: ürün sitesinin uygulaması kuruluysa o açılır (App Links), değilse varsayılan tarayıcı. intent:// adreslerini de çözer. */
    private void uygulamadaAc(String url) {
        try {
            Intent i;
            if (url.startsWith("intent:")) {
                i = Intent.parseUri(url, Intent.URI_INTENT_SCHEME); i.addCategory(Intent.CATEGORY_BROWSABLE); i.setComponent(null); i.setSelector(null);
                try { startActivity(i); return; } catch (Exception e) { String y = i.getStringExtra("browser_fallback_url"); if (y == null) return; i = new Intent(Intent.ACTION_VIEW, Uri.parse(y)); }
            } else i = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            i.addCategory(Intent.CATEGORY_BROWSABLE); i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(i);
        } catch (Exception e) { ileti("Bağlantı açılamadı"); }
    }

    /* 1.13: ürün sayfasını gizli bir tarayıcıda açıp okur (bot korumalı ya da fiyatı JS ile yükleyen siteler için: Hepsiburada, LCW…).
       Sayfa yüklendikten 2,5 sn sonra HTML alınır; en çok 25 sn beklenir. Sonuç urunSonuc ile aynı biçimde döner. */
    private void gizliOku(final String no, final String url) {
        final WebView g = new WebView(this);
        WebSettings gs = g.getSettings(); gs.setJavaScriptEnabled(true); gs.setDomStorageEnabled(true); gs.setLoadsImagesAutomatically(false);
        try { gs.setUserAgentString(gs.getUserAgentString().replace("; wv", "").replaceAll(" Version/[0-9.]+", "")); } catch (Exception e) { }
        try { CookieManager.getInstance().setAcceptThirdPartyCookies(g, true); } catch (Exception e) { }
        g.setAlpha(0f); g.setTranslationX(-20000f);
        kap.addView(g, new android.widget.FrameLayout.LayoutParams(dp(360), dp(720)));
        final boolean[] bitti = { false };
        final Runnable al = new Runnable() { @Override public void run() {
            if (bitti[0]) return; bitti[0] = true;
            g.evaluateJavascript("(function(){return document.documentElement.outerHTML})()", s -> {
                JSONObject j = new JSONObject();
                try { String html = s == null || "null".equals(s) ? "" : new org.json.JSONArray("[" + s + "]").getString(0);
                    j.put("ok", html.length() > 0); j.put("kod", 200); j.put("url", g.getUrl() == null ? url : g.getUrl()); j.put("html", html);
                } catch (Exception e) { try { j.put("ok", false); j.put("hata", "okunamadı"); } catch (Exception e2) { } }
                urunIsler.put(no, j.toString());
                try { kap.removeView(g); g.destroy(); } catch (Exception e) { }
            });
        } };
        g.setWebViewClient(new WebViewClient() {
            @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r) { String sc = r.getUrl().getScheme(); return !("http".equals(sc) || "https".equals(sc)); }
            @Override public void onPageFinished(WebView v, String u) { v.removeCallbacks(al); v.postDelayed(al, 2500); }
        });
        g.postDelayed(al, 25000);
        g.loadUrl(url);
    }

    /** Sayfadan gelen dosyaları (yedek, dışa aktarım) İndirilenler klasörüne yazar. */
    class Kopru {
        /** 1.13: bağlantıyı ilgili uygulamada (Trendyol vb.) ya da tarayıcıda açar */
        @JavascriptInterface public void uygAc(String url) { runOnUiThread(() -> uygulamadaAc(url)); }
        /** 1.13: ürün sayfasını gizli tarayıcıda okur (urunSonuc ile sorulur) */
        @JavascriptInterface public String urunBaslaW(String url) {
            final String no = "w" + Long.toString(System.nanoTime(), 36);
            urunIsler.put(no, "");
            runOnUiThread(() -> { try { gizliOku(no, url); } catch (Exception e) { urunIsler.put(no, "{\"ok\":false,\"hata\":\"gizli tarayıcı açılamadı\"}"); } });
            return no;
        }
        @JavascriptInterface public void tarayici(String url) { runOnUiThread(() -> tarayiciAc(url)); }
        /** 1.10: siteyi Chrome'da açar (uygulama içi tarayıcıyı reddeden siteler için) */
        @JavascriptInterface public void disAc(String url) { runOnUiThread(() -> { Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse(url)); i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            try { i.setPackage("com.android.chrome"); startActivity(i); } catch (Exception e) { try { i.setPackage(null); startActivity(i); } catch (Exception e2) { } } }); }
        /** İndirilen dosyanın i. parçası (base64, 768 KB'lık); bitince boş döner. */
        @JavascriptInterface public String indirParca(int i) {
            try {
                if (indirDosya == null || !indirDosya.exists()) return "";
                final int P = 786432; long bas = (long) i * P; if (bas >= indirDosya.length()) return "";
                int n = (int) Math.min(P, indirDosya.length() - bas); byte[] b = new byte[n];
                try (RandomAccessFile r = new RandomAccessFile(indirDosya, "r")) { r.seek(bas); r.readFully(b); }
                return Base64.encodeToString(b, Base64.NO_WRAP);
            } catch (Exception e) { return ""; }
        }
        @JavascriptInterface public void indirTemizle() { try { if (indirDosya != null) indirDosya.delete(); } catch (Exception e) { } indirDosya = null; }
        /** 1.19: kitapta yatay/dikey düğmesi ("" = telefonun kendi ayarı) */
        @JavascriptInterface public void yon(String y) { runOnUiThread(() -> setRequestedOrientation(
            "yatay".equals(y) ? android.content.pm.ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE
            : "dikey".equals(y) ? android.content.pm.ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
            : android.content.pm.ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED)); }
        @JavascriptInterface public void renk(String c) { runOnUiThread(() -> renkUygula(c)); }
        /** 1.12: Bütçe › Hedef › "Ürün linki ekle" — ürün sayfasını uygulama indirir (tarayıcı CORS yüzünden okuyamaz).
         *  urunBasla(url) bir iş numarası döndürür; sayfa urunSonuc(no) ile sorar: hazır değilse "", bitince {ok,kod,url,html} JSON'u. */
        @JavascriptInterface public String urunBasla(String url) {
            final String no = Long.toString(System.nanoTime(), 36);
            urunIsler.put(no, "");
            new Thread(() -> urunIsler.put(no, urunIndir(url))).start();
            return no;
        }
        @JavascriptInterface public String urunSonuc(String no) {
            String r = urunIsler.get(no);
            if (r == null) return "{\"ok\":false,\"hata\":\"iş bulunamadı\"}";
            if (r.isEmpty()) return "";
            urunIsler.remove(no);
            return r;
        }
        /** Sayfa vurguları (alıntıları) buraya yazar; Bütçe & Hedef AlintiSaglayici üzerinden okur. */
        @JavascriptInterface public void alintilar(String json) {
            try {
                File gecici = new File(getFilesDir(), AlintiSaglayici.DOSYA + ".tmp");
                try (FileOutputStream o = new FileOutputStream(gecici)) { o.write((json == null ? "[]" : json).getBytes("UTF-8")); }
                gecici.renameTo(new File(getFilesDir(), AlintiSaglayici.DOSYA));
            } catch (Exception e) { }
        }
        @JavascriptInterface public void kaydet(String ad, String tur, String b64) {
            try {
                byte[] veri = Base64.decode(b64, Base64.DEFAULT);
                if (ad == null || ad.trim().isEmpty()) ad = "okur-dosya";
                if (Build.VERSION.SDK_INT >= 29) {
                    ContentValues cv = new ContentValues();
                    cv.put(MediaStore.Downloads.DISPLAY_NAME, ad);
                    cv.put(MediaStore.Downloads.MIME_TYPE, (tur == null || tur.isEmpty()) ? "application/octet-stream" : tur);
                    Uri u = getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, cv);
                    try (OutputStream o = getContentResolver().openOutputStream(u)) { o.write(veri); }
                } else {
                    File f = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), ad);
                    try (FileOutputStream o = new FileOutputStream(f)) { o.write(veri); }
                }
                final String m = ad;
                runOnUiThread(() -> Toast.makeText(MainActivity.this, "İndirilenler'e kaydedildi: " + m, Toast.LENGTH_LONG).show());
            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(MainActivity.this, "Kaydedilemedi: " + e.getMessage(), Toast.LENGTH_LONG).show());
            }
        }
    }

    private final java.util.concurrent.ConcurrentHashMap<String, String> urunIsler = new java.util.concurrent.ConcurrentHashMap<>();
    /** Ürün sayfasını indirir: yönlendirmeleri (ty.gl gibi kısa bağlantılar) izler, çerezleri WebView ile paylaşır, en çok 4 MB okur. */
    private String urunIndir(String adres) {
        JSONObject j = new JSONObject();
        HttpURLConnection c = null;
        try {
            String u = adres; int kod = 0;
            String ua = WebSettings.getDefaultUserAgent(this).replace("; wv", "");
            CookieManager cm = CookieManager.getInstance();
            for (int i = 0; i < 8; i++) {
                c = (HttpURLConnection) new URL(u).openConnection();
                c.setInstanceFollowRedirects(false);
                c.setConnectTimeout(12000); c.setReadTimeout(15000);
                c.setRequestProperty("User-Agent", ua);
                c.setRequestProperty("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
                c.setRequestProperty("Accept-Language", "tr-TR,tr;q=0.9,en;q=0.6");
                String ck = cm.getCookie(u); if (ck != null) c.setRequestProperty("Cookie", ck);
                kod = c.getResponseCode();
                java.util.List<String> sc = c.getHeaderFields().get("Set-Cookie");
                if (sc != null) for (String x : sc) cm.setCookie(u, x);
                if (kod >= 300 && kod < 400) {
                    String yer = c.getHeaderField("Location"); c.disconnect(); c = null;
                    if (yer == null) break;
                    u = new URL(new URL(u), yer).toString();
                    continue;
                }
                break;
            }
            if (c == null) { j.put("ok", false); j.put("hata", "Yönlendirme çözülemedi"); return j.toString(); }
            InputStream in = kod >= 400 ? c.getErrorStream() : c.getInputStream();
            String cs = "UTF-8", ct = c.getContentType();
            if (ct != null) { int k = ct.toLowerCase().indexOf("charset="); if (k >= 0) cs = ct.substring(k + 8).replace("\"", "").split(";")[0].trim(); }
            java.io.ByteArrayOutputStream bo = new java.io.ByteArrayOutputStream();
            if (in != null) { byte[] b = new byte[16384]; int n; while ((n = in.read(b)) > 0 && bo.size() < 4 * 1024 * 1024) bo.write(b, 0, n); in.close(); }
            String html;
            try { html = new String(bo.toByteArray(), cs); } catch (Exception e) { html = new String(bo.toByteArray(), "UTF-8"); }
            j.put("ok", kod > 0 && kod < 400); j.put("kod", kod); j.put("url", u); j.put("html", html);
        } catch (Exception e) {
            try { j.put("ok", false); j.put("hata", String.valueOf(e.getMessage())); } catch (Exception e2) { }
        } finally { try { if (c != null) c.disconnect(); } catch (Exception e) { } }
        return j.toString();
    }

    /** <a download href="blob:..."> tıklamalarını yakalayıp dosyayı Kopru.kaydet'e gönderir. */
    private static final String INDIR_JS =
        "(function(){try{var m=function(){var x=document.querySelector('meta[name=theme-color]');if(x&&window.OkurAndroid)OkurAndroid.renk(x.content)};m();" +
        "new MutationObserver(m).observe(document.head,{subtree:true,attributes:true,childList:true,attributeFilter:['content']})}catch(e){}})();" +
        "(function(){if(window.__okurIndir)return;window.__okurIndir=1;var o=HTMLAnchorElement.prototype.click;" +
        "HTMLAnchorElement.prototype.click=function(){var h=this.href||'',ad=this.getAttribute('download');" +
        "if(ad!==null&&/^(blob:|data:)/.test(h)&&window.OkurAndroid){fetch(h).then(function(r){return r.blob()}).then(function(b){" +
        "var f=new FileReader();f.onload=function(){var s=String(f.result),i=s.indexOf(',');OkurAndroid.kaydet(ad||'okur-dosya',b.type||'',s.slice(i+1))};f.readAsDataURL(b)});return}" +
        "return o.apply(this,arguments)}})();";
}
