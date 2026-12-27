package app.okur.android;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/** okur.html ↔ FilmMotor köprüsü (window.OkurFilm). Model dosyalarını sayfa indirir ve parça parça buraya yazar; ses 16 bit PCM (base64) olarak geri alınır. */
public class FilmKopru {
    private final File d; private final WebView web; private final Handler ana = new Handler(Looper.getMainLooper()); private final ExecutorService is = Executors.newSingleThreadExecutor();
    private final Map<String, byte[]> sonuc = new ConcurrentHashMap<>(); private FilmMotor motor; private volatile String iptal = ""; private volatile boolean kapandi = false;
    FilmKopru(Context c, WebView w) { d = new File(c.getFilesDir(), "film"); web = w; }

    private void bildir(String id, int ms, String hata) { ana.post(() -> { if (!kapandi) try { web.evaluateJavascript("window.__okurFilm&&window.__okurFilm(" + JSONObject.quote(id) + "," + ms + "," + JSONObject.quote(hata) + ")", null); } catch (Exception e) { } }); }
    private static int sira(String ad) { for (int i = 0; i < FilmMotor.DOSYA.length; i++) if (FilmMotor.DOSYA[i].equals(ad)) return i; return -1; }
    @JavascriptInterface public boolean hazir() { return FilmMotor.hazir(d); }
    @JavascriptInterface public boolean var(String ad) { int i = sira(ad); return i >= 0 && new File(d, ad).length() == FilmMotor.BOYUT[i]; }
    /** Dosya parçası; ilk=true yeni dosya, son=true bitir ve boyutu denetle. Yalnız bilinen adlar yazılır. */
    @JavascriptInterface public synchronized boolean yaz(String ad, String b64, boolean ilk, boolean son) {
        int i = sira(ad); if (i < 0) return false; d.mkdirs(); File g = new File(d, ad + ".yarim"), f = new File(d, ad);
        try (FileOutputStream o = new FileOutputStream(g, !ilk)) { o.write(Base64.decode(b64, Base64.NO_WRAP)); } catch (Exception e) { g.delete(); return false; }
        if (!son) return true; if (g.length() != FilmMotor.BOYUT[i]) { g.delete(); return false; } f.delete(); return g.renameTo(f);
    }
    @JavascriptInterface public void sil() { is.execute(() -> { birak(); File[] l = d.listFiles(); if (l != null) for (File f : l) f.delete(); }); }
    @JavascriptInterface public void ac(final String id) { is.execute(() -> { try { if (motor == null) motor = new FilmMotor(d); bildir(id, 0, ""); } catch (Throwable e) { bildir(id, 0, "ses motoru: " + e.getMessage()); } }); }
    @JavascriptInterface public void uret(final String id, final String metin, final int ses, final float hiz, final int adim) {
        is.execute(() -> { try {
            if (id.equals(iptal)) { bildir(id, 0, "durduruldu"); return; }
            if (motor == null) motor = new FilmMotor(d); long t0 = System.nanoTime(); float[] x = motor.uret(metin, ses, hiz, adim, () -> !kapandi && !id.equals(iptal));
            if (x == null) { bildir(id, 0, "durduruldu"); return; }
            byte[] b = new byte[x.length * 2]; for (int i = 0; i < x.length; i++) { int v = Math.round(Math.max(-1f, Math.min(1f, x[i])) * 32767f); b[2 * i] = (byte) v; b[2 * i + 1] = (byte) (v >> 8); }
            sonuc.put(id, b); bildir(id, (int) ((System.nanoTime() - t0) / 1000000L), "");
        } catch (Throwable e) { bildir(id, 0, String.valueOf(e.getMessage())); } });
    }
    @JavascriptInterface public String al(String id) { byte[] b = sonuc.remove(id); return b == null ? "" : Base64.encodeToString(b, Base64.NO_WRAP); }
    @JavascriptInterface public void iptal(String id) { iptal = id == null ? "" : id; }
    @JavascriptInterface public void kapat() { is.execute(this::birak); }
    private void birak() { if (motor != null) { motor.close(); motor = null; } sonuc.clear(); }
    void bitir() { kapandi = true; is.execute(this::birak); is.shutdown(); }
}
