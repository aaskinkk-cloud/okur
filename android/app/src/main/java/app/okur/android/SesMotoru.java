package app.okur.android;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import android.speech.tts.Voice;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * Telefonun metin okuma sesleri (Google, Samsung…). WebView'de speechSynthesis yoktur; okur.html bu köprüyle aynı arayüzü kurar.
 * Kurulu bütün motorlara Android'in resmi TextToSpeech yoluyla bağlanılır. One UI 7+ Samsung motorunu yalnız Samsung uygulamalarına açar:
 * Android bu durumda sessizce başka motora düşer; aynı ses adları gelirse motor "engelli" sayılır ve sesleri ikinci kez listelenmez.
 */
public class SesMotoru {
    private static final String SAMSUNG = "com.samsung.SMT";
    private final Activity a; private final WebView web; private final Handler ana = new Handler(Looper.getMainLooper());
    private final Map<String, TextToSpeech> motor = new LinkedHashMap<>();
    private final Map<String, String> durum = new LinkedHashMap<>(); // bekliyor | hazir | engelli | hata
    private volatile String liste = ""; private boolean basladi = false; private TextToSpeech konusan;

    SesMotoru(Activity a, WebView w) { this.a = a; this.web = w; }

    private void bildir(String olay, String id, int x, int y) {
        ana.post(() -> { try { web.evaluateJavascript("window.__okurSes&&window.__okurSes(" + JSONObject.quote(olay) + "," + JSONObject.quote(id == null ? "" : id) + "," + x + "," + y + ")", null); } catch (Exception e) { } });
    }

    /** Motorları bir kez başlatır; sonuç hazır olunca sayfaya "sesler" olayı gider. */
    @JavascriptInterface public void basla() {
        ana.post(() -> {
            if (basladi) { if (!liste.isEmpty()) bildir("sesler", "", 0, 0); return; }
            basladi = true;
            final TextToSpeech[] ilk = new TextToSpeech[1];
            ilk[0] = new TextToSpeech(a.getApplicationContext(), s -> ana.post(() -> {
                String vars = null; List<String> ad = new ArrayList<>();
                if (s == TextToSpeech.SUCCESS) { try { vars = ilk[0].getDefaultEngine(); for (TextToSpeech.EngineInfo e : ilk[0].getEngines()) ad.add(e.name); } catch (Exception e) { } }
                try { ilk[0].shutdown(); } catch (Exception e) { }
                /* önce Samsung dışındakiler: Samsung isteği başka motora düşerse karşılaştırılabilsin */
                if (vars != null && !ad.contains(vars)) ad.add(vars);
                boolean kurulu = ad.remove(SAMSUNG); try { a.getPackageManager().getPackageInfo(SAMSUNG, 0); kurulu = true; } catch (Exception e) { }
                if (kurulu) ad.add(SAMSUNG);
                for (String p : ad) durum.put(p, "bekliyor");
                ac(ad, 0);
            }));
        });
    }
    private void ac(List<String> ad, int i) {
        if (i >= ad.size()) { listele(); return; }
        final String p = ad.get(i); final TextToSpeech[] t = new TextToSpeech[1]; final boolean[] bitti = { false };
        final Runnable sonra = () -> { if (bitti[0]) return; bitti[0] = true; if ("bekliyor".equals(durum.get(p))) { durum.put(p, "hata"); try { t[0].shutdown(); } catch (Exception e) { } } ac(ad, i + 1); };
        try {
            t[0] = new TextToSpeech(a.getApplicationContext(), s -> ana.post(() -> {
                if (bitti[0]) return;
                if (s == TextToSpeech.SUCCESS) {
                    Set<String> b = adlar(t[0]); boolean ayni = false;
                    if (!b.isEmpty()) for (TextToSpeech o : motor.values()) if (adlar(o).equals(b)) ayni = true;
                    if (ayni) { durum.put(p, "engelli"); try { t[0].shutdown(); } catch (Exception e) { } }
                    else { durum.put(p, "hazir"); motor.put(p, t[0]); dinle(t[0]); }
                } else durum.put(p, "hata");
                sonra.run();
            }), p);
            ana.postDelayed(sonra, 6000);
        } catch (Exception e) { durum.put(p, "hata"); sonra.run(); }
    }
    private static Set<Voice> sesler(TextToSpeech t) { try { Set<Voice> v = t.getVoices(); return v == null ? new HashSet<>() : v; } catch (Exception e) { return new HashSet<>(); } }
    private static Set<String> adlar(TextToSpeech t) { Set<String> s = new HashSet<>(); for (Voice v : sesler(t)) s.add(v.getName()); return s; }
    private static String dil(Voice v) { try { Locale l = v.getLocale(); String d = l.getLanguage(); if (d.length() == 3) { if (d.equals("tur")) d = "tr"; else if (d.equals("eng")) d = "en"; } return d + (l.getCountry().isEmpty() ? "" : "-" + l.getCountry()); } catch (Exception e) { return ""; } }

    private void listele() {
        JSONObject j = new JSONObject(); JSONArray d = new JSONArray();
        try {
            for (Map.Entry<String, TextToSpeech> m : motor.entrySet()) {
                String et = m.getKey().equals(SAMSUNG) ? "Samsung" : m.getKey().equals("com.google.android.tts") ? "Google" : m.getKey();
                try { et = m.getKey().equals(SAMSUNG) || et.equals("Google") ? et : String.valueOf(a.getPackageManager().getApplicationLabel(a.getPackageManager().getApplicationInfo(m.getKey(), 0))); } catch (Exception e) { }
                for (Voice v : sesler(m.getValue())) {
                    String l = dil(v); if (!l.startsWith("tr") && !l.startsWith("en")) continue;
                    JSONObject o = new JSONObject(); Set<String> f = v.getFeatures();
                    o.put("m", m.getKey()); o.put("e", et); o.put("ad", v.getName()); o.put("dil", l); o.put("ag", v.isNetworkConnectionRequired()); o.put("q", v.getQuality());
                    o.put("yok", f != null && f.contains(TextToSpeech.Engine.KEY_FEATURE_NOT_INSTALLED)); d.put(o);
                }
            }
            j.put("sesler", d); JSONObject du = new JSONObject(); for (Map.Entry<String, String> m : durum.entrySet()) du.put(m.getKey(), m.getValue()); j.put("durum", du); j.put("surum", android.os.Build.VERSION.SDK_INT);
        } catch (Exception e) { }
        liste = j.toString(); bildir("sesler", "", 0, 0);
    }
    /** Motorları yeniden tara (ayarlardan ses indirip dönünce). */
    @JavascriptInterface public void yenile() { ana.post(() -> { kapat(); basla(); }); }
    @JavascriptInterface public String liste() { return liste; }

    private void dinle(TextToSpeech t) {
        t.setOnUtteranceProgressListener(new UtteranceProgressListener() {
            @Override public void onStart(String id) { bildir("basla", id, 0, 0); }
            @Override public void onDone(String id) { bildir("bitti", id, 0, 0); }
            @Override public void onStop(String id, boolean k) { bildir("durdu", id, 0, 0); }
            @Override public void onError(String id) { bildir("hata", id, 0, 0); }
            @Override public void onError(String id, int kod) { bildir("hata", id, kod, 0); }
            @Override public void onRangeStart(String id, int s, int e, int fr) { bildir("kelime", id, s, e); }
        });
    }
    @JavascriptInterface public void konus(final String id, final String metin, final String m, final String ses, final String dil, final float hiz, final float perde) {
        ana.post(() -> {
            TextToSpeech t = motor.get(m); if (t == null && !motor.isEmpty()) t = motor.values().iterator().next();
            if (t == null) { bildir("hata", id, -100, 0); return; }
            try {
                boolean ok = false; for (Voice v : sesler(t)) if (v.getName().equals(ses)) { ok = t.setVoice(v) == TextToSpeech.SUCCESS; break; }
                if (!ok) t.setLanguage(Locale.forLanguageTag(dil == null || dil.isEmpty() ? "tr-TR" : dil));
                t.setSpeechRate(Math.max(.3f, Math.min(3f, hiz))); t.setPitch(Math.max(.5f, Math.min(2f, perde))); konusan = t;
                if (t.speak(metin, TextToSpeech.QUEUE_FLUSH, new Bundle(), id) != TextToSpeech.SUCCESS) bildir("hata", id, -101, 0);
            } catch (Exception e) { bildir("hata", id, -102, 0); }
        });
    }
    @JavascriptInterface public void dur() { ana.post(() -> { try { if (konusan != null) konusan.stop(); } catch (Exception e) { } }); }
    /** Android'in metin okuma ayarları (motor seçimi, Türkçe ses indirme). */
    @JavascriptInterface public void ayarlar() {
        ana.post(() -> { try { a.startActivity(new Intent("com.android.settings.TTS_SETTINGS").addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)); }
            catch (Exception e) { try { a.startActivity(new Intent(android.provider.Settings.ACTION_ACCESSIBILITY_SETTINGS).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)); } catch (Exception e2) { } } });
    }
    void kapat() { for (TextToSpeech t : motor.values()) try { t.stop(); t.shutdown(); } catch (Exception e) { } motor.clear(); durum.clear(); liste = ""; basladi = false; konusan = null; }
}
