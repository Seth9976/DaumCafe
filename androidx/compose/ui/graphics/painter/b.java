package androidx.compose.ui.graphics.painter;

import androidx.compose.ui.graphics.A0;
import androidx.compose.ui.graphics.l;
import androidx.compose.ui.graphics.q0;
import g0.B;
import g0.u;

public abstract class b {
    public static final a BitmapPainter-QZhYCtY(A0 a00, long v, long v1, int v2) {
        a a0 = new a(a00, v, v1, null);
        a0.setFilterQuality-vDHp3xo$ui_graphics_release(v2);
        return a0;
    }

    public static a BitmapPainter-QZhYCtY$default(A0 a00, long v, long v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v = u.Companion.getZero-nOcc-ac();
        }
        if((v3 & 4) != 0) {
            v1 = B.IntSize(((l)a00).getWidth(), ((l)a00).getHeight());
        }
        if((v3 & 8) != 0) {
            v2 = q0.Companion.getLow-f-v9h1I();
        }
        return b.BitmapPainter-QZhYCtY(a00, v, v1, v2);
    }
}

