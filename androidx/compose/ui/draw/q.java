package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.m1;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.graphics.y0;
import androidx.compose.ui.w;
import g0.j;
import kotlin.f;

public abstract class q {
    public static final w shadow-s4CzXII(w w0, float f, w1 w10, boolean z, long v, long v1) {
        return j.compareTo-0680j_4(f, 0.0f) > 0 || z ? w0.then(new ShadowGraphicsLayerElement(f, w10, z, v, v1, null)) : w0;
    }

    public static w shadow-s4CzXII$default(w w0, float f, w1 w10, boolean z, long v, long v1, int v2, Object object0) {
        w1 w11 = (v2 & 2) == 0 ? w10 : m1.getRectangleShape();
        boolean z1 = false;
        if((v2 & 4) == 0) {
            z1 = z;
        }
        else if(j.compareTo-0680j_4(f, 0.0f) > 0) {
            z1 = true;
        }
        long v3 = (v2 & 8) == 0 ? v : y0.getDefaultShadowColor();
        return (v2 & 16) == 0 ? q.shadow-s4CzXII(w0, f, w11, z1, v3, v1) : q.shadow-s4CzXII(w0, f, w11, z1, v3, y0.getDefaultShadowColor());
    }

    @f
    public static final w shadow-ziNgDLE(w w0, float f, w1 w10, boolean z) {
        return q.shadow-s4CzXII(w0, f, w10, z, y0.getDefaultShadowColor(), y0.getDefaultShadowColor());
    }

    public static w shadow-ziNgDLE$default(w w0, float f, w1 w10, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            w10 = m1.getRectangleShape();
        }
        if((v & 4) != 0) {
            z = false;
            if(j.compareTo-0680j_4(f, 0.0f) > 0) {
                z = true;
            }
        }
        return q.shadow-ziNgDLE(w0, f, w10, z);
    }
}

