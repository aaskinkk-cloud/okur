package app.okur.android;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.webkit.WebView;

/**
 * Telefonun gezinme tuşları (geri · ana ekran · son uygulamalar). Stüdyo 5.74 ile aynı davranış (29.12.2026).
 * Kök neden: çubuk "geçici" kipte açılıyordu; Android bu kipte uygulamaya yer bildirmez, çubuk alt menünün üstüne biner.
 * Artık yer bildiren kipte açılır. Sayfa yeniden boyutlanmaz ve kaymaz: çubuğun yüksekliği sayfaya --altcubuk olarak yazılır,
 * yalnız alt menü ve alttan açılan pencereler o kadar yükselir. Kullanılmayan çubuk 3,5 sn sonra ya da sayfaya dokununca kapanır.
 * Android 11 (API 30) öncesinde eski geçici kip sürer.
 */
final class AltCubuk {
    private static final long SURE = 3500;
    private final Activity a; private final WebView web; private final Runnable gizle;
    private final Handler h = new Handler(Looper.getMainLooper());
    private boolean acik = false, klavye = false, basili = false, acikBasladi = false, alttan = false, kaza = false;
    private float x0, y0; private long birakma = 0; private int yazilan = 0;

    AltCubuk(Activity a, WebView web, Runnable gizle) {
        this.a = a; this.web = web; this.gizle = gizle;
        Window w = a.getWindow();
        w.setNavigationBarColor(Color.TRANSPARENT); w.setStatusBarColor(Color.TRANSPARENT);   // zemini sayfanın kendi menüsü boyar
        if (Build.VERSION.SDK_INT >= 29) { w.setNavigationBarContrastEnforced(false); w.setStatusBarContrastEnforced(false); }
    }

    private final Runnable kapat = new Runnable() { @Override public void run() {
        if (!acik || klavye) return;
        if (basili) { h.postDelayed(this, 200); return; }
        gizle.run(); h.postDelayed(this, SURE);
    } };

    /** Kap'ın yer bildirimi (setOnApplyWindowInsetsListener) her geldiğinde çağrılır. */
    void yer(WindowInsets ins) {
        if (Build.VERSION.SDK_INT < 30) return;
        boolean gez = ins.isVisible(WindowInsets.Type.navigationBars()), dur = ins.isVisible(WindowInsets.Type.statusBars());
        klavye = ins.isVisible(WindowInsets.Type.ime());
        if (!a.hasWindowFocus() && (gez || dur)) return;          // açılan pencere çubuğu geçici getirdi: arkadaki sayfa oynamasın
        acik = gez || dur;
        h.removeCallbacks(kapat);
        yaz(gez && !klavye ? ins.getInsets(WindowInsets.Type.navigationBars()).bottom : 0);
        if (!acik || klavye) return;
        boolean simdi = !basili && kaza && SystemClock.uptimeMillis() - birakma < 500;
        h.postDelayed(kapat, simdi ? 250 : SURE);
        h.postDelayed(simgeRengi, 120);
    }

    /** Yüksekliği sayfaya (ve aynı adresteki çerçevelere) yazar. */
    private void yaz(int px) { if (px != yazilan) { yazilan = px; sayfayaYaz(); } }
    void sayfayaYaz() {
        int css = Math.round(yazilan / a.getResources().getDisplayMetrics().density);
        web.evaluateJavascript("(function(p){function s(d){try{d.documentElement.style.setProperty('--altcubuk',p)}catch(e){}}s(document);"
                + "var f=document.querySelectorAll('iframe');for(var i=0;i<f.length;i++){try{if(f[i].contentDocument)s(f[i].contentDocument)}catch(e){}}})('" + css + "px')", null);
    }

    /** Çubuğu isteyerek çekmek: yukarı doğru ve uzun. Kısa ya da daha çok yana giden hareket menüye dokunmadır. */
    static boolean kazaMi(float yana, float yukari, float yog) { return yukari < 36f * yog || Math.abs(yana) > yukari; }

    void dokunus(MotionEvent ev) {
        if (Build.VERSION.SDK_INT < 30) return;
        float yog = a.getResources().getDisplayMetrics().density;
        switch (ev.getActionMasked()) {
            case MotionEvent.ACTION_DOWN:
                basili = true; x0 = ev.getX(); y0 = ev.getY(); acikBasladi = acik; kaza = false;
                alttan = y0 > a.getWindow().getDecorView().getHeight() - 60 * yog; break;
            case MotionEvent.ACTION_UP:
                basili = false; birakma = SystemClock.uptimeMillis();
                kaza = !acikBasladi && alttan && kazaMi(ev.getX() - x0, y0 - ev.getY(), yog);
                if ((acikBasladi || kaza) && acik && !klavye) { h.removeCallbacks(kapat); h.postDelayed(kapat, 250); }   // önce dokunuş işlensin
                break;
            case MotionEvent.ACTION_CANCEL: basili = false; kaza = false; break;
            default: break;
        }
    }

    /** Tuşların simgeleri arkalarındaki renge göre koyu ya da açık olur (her temada görünsün). */
    private final Runnable simgeRengi = new Runnable() { @Override public void run() {
        if (!acik || Build.VERSION.SDK_INT < 30) return;
        View d = a.getWindow().getDecorView(); int en = d.getWidth(), boy = d.getHeight();
        if (en < 50 || boy < 200) return;
        int s = Math.max(8, Math.round(12 * a.getResources().getDisplayMetrics().density));
        ornek(new Rect(0, boy - s, en, boy), WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS);
        ornek(new Rect(0, 0, en, s), WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS);
    } };
    private void ornek(Rect r, int bayrak) {
        if (Build.VERSION.SDK_INT < 30) return;
        try {
            final Bitmap b = Bitmap.createBitmap(24, 2, Bitmap.Config.ARGB_8888);
            PixelCopy.request(a.getWindow(), r, b, sonuc -> {
                if (sonuc != PixelCopy.SUCCESS) return;
                long t = 0; for (int x = 0; x < 24; x++) for (int y = 0; y < 2; y++) { int c = b.getPixel(x, y); t += (Color.red(c) * 299 + Color.green(c) * 587 + Color.blue(c) * 114) / 1000; }
                WindowInsetsController k = a.getWindow().getInsetsController();
                if (k != null) k.setSystemBarsAppearance(t / 48 > 140 ? bayrak : 0, bayrak);
            }, h);
        } catch (Exception e) { }
    }

    void bitir() { h.removeCallbacksAndMessages(null); }
}
