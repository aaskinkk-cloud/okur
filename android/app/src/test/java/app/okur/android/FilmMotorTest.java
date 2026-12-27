package app.okur.android;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.file.Files;
import org.junit.Test;

public class FilmMotorTest {
    /** Anlatıcı gerçek modelle (depodaki ses/ klasörü) üretilir; süre ve düzey denetlenir, çıktı incelenmek üzere yazılır. */
    @Test public void anlatici() throws Exception {
        File d = new File("../../ses"); assertTrue(FilmMotor.hazir(d));
        String[] c = { "Ağacın dibine geldiğimde, elmaların uzaktan göründüğünden daha güzel olduğuna şahit oldum.", "O günden sonra, ne o elmaları ne de yediğim şamarı unutabildim." };
        try (FilmMotor m = new FilmMotor(d)) {
            for (int i = 0; i < c.length; i++) {
                String s = "<tr>" + java.text.Normalizer.normalize(c[i], java.text.Normalizer.Form.NFKD) + "</tr>"; long t = System.nanoTime(); float[] x = m.uret(s, 6, .9f, 16, () -> true); float sn = x.length / 44100f;
                System.out.println("SES " + sn + " sn, uretim " + (System.nanoTime() - t) / 1e9); assertTrue("" + sn, sn > 3 && sn < 11);
                ByteBuffer b = ByteBuffer.allocate(x.length * 4).order(ByteOrder.LITTLE_ENDIAN); for (float v : x) b.putFloat(v); Files.write(new File("build/cikti" + i + ".f32").toPath(), b.array());
            }
            assertNull(m.uret("<tr>Dur.</tr>", 6, 1f, 16, () -> false));
        }
    }
}
