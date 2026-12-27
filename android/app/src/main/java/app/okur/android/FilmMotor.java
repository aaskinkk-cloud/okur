package app.okur.android;

import ai.onnxruntime.OnnxTensor;
import ai.onnxruntime.OnnxValue;
import ai.onnxruntime.OrtEnvironment;
import ai.onnxruntime.OrtSession;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/** Film sesleri (Supertonic 3) — telefonun işlemcisinde, tarayıcısız. Stüdyo'daki FilmSesi.kt ile aynı yöntem. Android sınıfı kullanmaz (derlemede sınanır). */
public class FilmMotor implements AutoCloseable {
    public static final String[] DOSYA = { "st3-duration_predictor.onnx", "st3-text_encoder.onnx", "st3-vector_estimator.onnx", "st3-vocoder.onnx", "st3-voice.bin", "st3-indexer.bin" };
    public static final long[] BOYUT = { 3700147L, 36416150L, 78400833L, 25991073L, 517168L, 262144L };
    public static final int SR = 44100;
    private static final int HOP = 512 * 6, KANAL = 144, STIL = 50 * 256, SURE = 8 * 16;
    public interface Devam { boolean mi(); }
    private final OrtEnvironment ort = OrtEnvironment.getEnvironment();
    private final OrtSession sure, metinK, tahmin, vokoder; private final int[] harf; private final float[] stil; private final Random rast = new Random();

    public static boolean hazir(File d) { for (int i = 0; i < DOSYA.length; i++) if (new File(d, DOSYA[i]).length() != BOYUT[i]) return false; return true; }
    public FilmMotor(File d) throws Exception {
        sure = ac(d, 0); metinK = ac(d, 1); tahmin = ac(d, 2); vokoder = ac(d, 3);
        ByteBuffer s = oku(new File(d, DOSYA[4])); s.position(48); FloatBuffer f = s.slice().order(ByteOrder.LITTLE_ENDIAN).asFloatBuffer(); stil = new float[f.remaining()]; f.get(stil);
        IntBuffer h = oku(new File(d, DOSYA[5])).asIntBuffer(); harf = new int[h.remaining()]; h.get(harf);
    }
    private static ByteBuffer oku(File f) throws Exception { try (RandomAccessFile r = new RandomAccessFile(f, "r")) { byte[] b = new byte[(int) r.length()]; r.readFully(b); return ByteBuffer.wrap(b).order(ByteOrder.LITTLE_ENDIAN); } }
    private OrtSession ac(File d, int i) throws Exception {
        try (OrtSession.SessionOptions s = new OrtSession.SessionOptions()) {
            s.setOptimizationLevel(OrtSession.SessionOptions.OptLevel.ALL_OPT); s.setIntraOpNumThreads(Math.max(2, Math.min(4, Runtime.getRuntime().availableProcessors() / 2)));
            return ort.createSession(new File(d, DOSYA[i]).getPath(), s);
        }
    }
    private OnnxTensor t(float[] x, long... s) throws Exception { return OnnxTensor.createTensor(ort, FloatBuffer.wrap(x), s); }
    private static float[] dizi(OnnxValue v) { FloatBuffer b = ((OnnxTensor) v).getFloatBuffer(); float[] x = new float[b.remaining()]; b.get(x); return x; }
    private static float[] bir(int n) { float[] x = new float[n]; Arrays.fill(x, 1f); return x; }

    /** metin: okur.html stMetin çıktısı (<tr>…</tr>, NFKD). Durdurulursa null. */
    public float[] uret(String metin, int ses, float hiz, int adim, Devam devam) throws Exception {
        int n = metin.length(); long[] ids = new long[n]; for (int i = 0; i < n; i++) { int u = metin.charAt(i); ids[i] = u < harf.length ? harf[u] : 0; }
        int b0 = 10 * STIL + ses * SURE;
        try (OnnxTensor ttl = t(Arrays.copyOfRange(stil, ses * STIL, ses * STIL + STIL), 1, 50, 256); OnnxTensor dp = t(Arrays.copyOfRange(stil, b0, b0 + SURE), 1, 8, 16);
             OnnxTensor tm = t(bir(n), 1, 1, n); OnnxTensor ti = OnnxTensor.createTensor(ort, LongBuffer.wrap(ids), new long[]{ 1, n })) {
            Map<String, OnnxTensor> g = new HashMap<>(); g.put("text_ids", ti); g.put("style_dp", dp); g.put("text_mask", tm); float sn;
            try (OrtSession.Result r = sure.run(g)) { sn = Math.max(.1f, dizi(r.get(0))[0] / hiz); }
            g = new HashMap<>(); g.put("text_ids", ti); g.put("style_ttl", ttl); g.put("text_mask", tm);
            try (OrtSession.Result er = metinK.run(g)) {
                int wn = Math.max(1, (int) (sn * SR)), l = (wn + HOP - 1) / HOP; float[] x = new float[KANAL * l]; for (int i = 0; i < x.length; i++) x[i] = (float) rast.nextGaussian();
                try (OnnxTensor lm = t(bir(l), 1, 1, l); OnnxTensor top = t(new float[]{ adim }, 1)) {
                    for (int i = 0; i < adim; i++) {
                        if (!devam.mi()) return null;
                        try (OnnxTensor gr = t(x, 1, KANAL, l); OnnxTensor cs = t(new float[]{ i }, 1)) {
                            Map<String, OnnxTensor> q = new HashMap<>(); q.put("noisy_latent", gr); q.put("text_emb", (OnnxTensor) er.get(0)); q.put("style_ttl", ttl); q.put("latent_mask", lm); q.put("text_mask", tm); q.put("current_step", cs); q.put("total_step", top);
                            try (OrtSession.Result r = tahmin.run(q)) { x = dizi(r.get(0)); }
                        }
                    }
                }
                if (!devam.mi()) return null;
                try (OnnxTensor gr = t(x, 1, KANAL, l)) { Map<String, OnnxTensor> q = new HashMap<>(); q.put("latent", gr); try (OrtSession.Result r = vokoder.run(q)) { float[] w = dizi(r.get(0)); return w.length > wn ? Arrays.copyOf(w, wn) : w; } }
            }
        }
    }
    @Override public void close() { for (OrtSession s : new OrtSession[]{ sure, metinK, tahmin, vokoder }) try { s.close(); } catch (Exception e) { } }
}
