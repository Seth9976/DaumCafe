package androidx.compose.material3;

import G.J;
import G.k;
import androidx.compose.foundation.r;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.e0;
import androidx.compose.ui.graphics.w1;

public final class u {
    public static final int $stable;
    public static final u INSTANCE;

    static {
        u.INSTANCE = new u();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final t cardColors(o o0, int v) {
        return this.getDefaultCardColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6));
    }

    public final t cardColors-ro_MJ88(long v, long v1, long v2, long v3, o o0, int v4, int v5) {
        long v6 = (v5 & 1) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU();
        long v7 = (v5 & 2) == 0 ? v1 : I.contentColorFor-ek8zF_U(v6, o0, v4 & 14);
        long v8 = (v5 & 4) == 0 ? v2 : b0.Companion.getUnspecified-0d7_KjU();
        if((v5 & 8) != 0) {
            long v9 = b0.copy-wmQWz5c$default(v7, 0.38f, 0.0f, 0.0f, 0.0f, 14, null);
            return this.getDefaultCardColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-jRlVdoo(v6, v7, v8, v9);
        }
        return this.getDefaultCardColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-jRlVdoo(v6, v7, v8, v3);
    }

    public final w cardElevation-aqJV_2Y(float f, float f1, float f2, float f3, float f4, float f5, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            f = G.t.INSTANCE.getContainerElevation-D9Ej5fM();
        }
        if((v1 & 2) != 0) {
            f1 = G.t.INSTANCE.getPressedContainerElevation-D9Ej5fM();
        }
        if((v1 & 4) != 0) {
            f2 = G.t.INSTANCE.getFocusContainerElevation-D9Ej5fM();
        }
        if((v1 & 8) != 0) {
            f3 = G.t.INSTANCE.getHoverContainerElevation-D9Ej5fM();
        }
        if((v1 & 16) != 0) {
            f4 = G.t.INSTANCE.getDraggedContainerElevation-D9Ej5fM();
        }
        if((v1 & 0x20) != 0) {
            f5 = G.t.INSTANCE.getDisabledContainerElevation-D9Ej5fM();
        }
        return new w(f, f1, f2, f3, f4, f5, null);
    }

    public final t elevatedCardColors(o o0, int v) {
        return this.getDefaultElevatedCardColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6));
    }

    public final t elevatedCardColors-ro_MJ88(long v, long v1, long v2, long v3, o o0, int v4, int v5) {
        long v6 = (v5 & 1) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU();
        long v7 = (v5 & 2) == 0 ? v1 : I.contentColorFor-ek8zF_U(v6, o0, v4 & 14);
        long v8 = (v5 & 4) == 0 ? v2 : b0.Companion.getUnspecified-0d7_KjU();
        if((v5 & 8) != 0) {
            long v9 = b0.copy-wmQWz5c$default(v7, 0.38f, 0.0f, 0.0f, 0.0f, 14, null);
            return this.getDefaultElevatedCardColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-jRlVdoo(v6, v7, v8, v9);
        }
        return this.getDefaultElevatedCardColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-jRlVdoo(v6, v7, v8, v3);
    }

    public final w elevatedCardElevation-aqJV_2Y(float f, float f1, float f2, float f3, float f4, float f5, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            f = k.INSTANCE.getContainerElevation-D9Ej5fM();
        }
        if((v1 & 2) != 0) {
            f1 = k.INSTANCE.getPressedContainerElevation-D9Ej5fM();
        }
        if((v1 & 4) != 0) {
            f2 = k.INSTANCE.getFocusContainerElevation-D9Ej5fM();
        }
        if((v1 & 8) != 0) {
            f3 = k.INSTANCE.getHoverContainerElevation-D9Ej5fM();
        }
        if((v1 & 16) != 0) {
            f4 = k.INSTANCE.getDraggedContainerElevation-D9Ej5fM();
        }
        if((v1 & 0x20) != 0) {
            f5 = k.INSTANCE.getDisabledContainerElevation-D9Ej5fM();
        }
        return new w(f, f1, f2, f3, f4, f5, null);
    }

    public final t getDefaultCardColors$material3_release(G g0) {
        t t0 = g0.getDefaultCardColorsCached$material3_release();
        if(t0 == null) {
            t0 = new t(I.fromToken(g0, G.t.INSTANCE.getContainerColor()), I.contentColorFor-4WTKRHQ(g0, I.fromToken(g0, G.t.INSTANCE.getContainerColor())), e0.compositeOver--OWjLjI(b0.copy-wmQWz5c$default(I.fromToken(g0, G.t.INSTANCE.getDisabledContainerColor()), G.t.INSTANCE.getDisabledContainerOpacity(), 0.0f, 0.0f, 0.0f, 14, null), I.fromToken(g0, G.t.INSTANCE.getContainerColor())), b0.copy-wmQWz5c$default(I.contentColorFor-4WTKRHQ(g0, I.fromToken(g0, G.t.INSTANCE.getContainerColor())), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
            g0.setDefaultCardColorsCached$material3_release(t0);
        }
        return t0;
    }

    public final t getDefaultElevatedCardColors$material3_release(G g0) {
        t t0 = g0.getDefaultElevatedCardColorsCached$material3_release();
        if(t0 == null) {
            t0 = new t(I.fromToken(g0, k.INSTANCE.getContainerColor()), I.contentColorFor-4WTKRHQ(g0, I.fromToken(g0, k.INSTANCE.getContainerColor())), e0.compositeOver--OWjLjI(b0.copy-wmQWz5c$default(I.fromToken(g0, k.INSTANCE.getDisabledContainerColor()), k.INSTANCE.getDisabledContainerOpacity(), 0.0f, 0.0f, 0.0f, 14, null), I.fromToken(g0, k.INSTANCE.getDisabledContainerColor())), b0.copy-wmQWz5c$default(I.contentColorFor-4WTKRHQ(g0, I.fromToken(g0, k.INSTANCE.getContainerColor())), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
            g0.setDefaultElevatedCardColorsCached$material3_release(t0);
        }
        return t0;
    }

    public final t getDefaultOutlinedCardColors$material3_release(G g0) {
        t t0 = g0.getDefaultOutlinedCardColorsCached$material3_release();
        if(t0 == null) {
            t0 = new t(I.fromToken(g0, J.INSTANCE.getContainerColor()), I.contentColorFor-4WTKRHQ(g0, I.fromToken(g0, J.INSTANCE.getContainerColor())), I.fromToken(g0, J.INSTANCE.getContainerColor()), b0.copy-wmQWz5c$default(I.contentColorFor-4WTKRHQ(g0, I.fromToken(g0, J.INSTANCE.getContainerColor())), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
            g0.setDefaultOutlinedCardColorsCached$material3_release(t0);
        }
        return t0;
    }

    public final w1 getElevatedShape(o o0, int v) {
        return f2.getValue(k.INSTANCE.getContainerShape(), o0, 6);
    }

    public final w1 getOutlinedShape(o o0, int v) {
        return f2.getValue(J.INSTANCE.getContainerShape(), o0, 6);
    }

    public final w1 getShape(o o0, int v) {
        return f2.getValue(G.t.INSTANCE.getContainerShape(), o0, 6);
    }

    public final r outlinedCardBorder(boolean z, o o0, int v, int v1) {
        long v2;
        if((v1 & 1) != 0) {
            z = true;
        }
        if(z) {
            ((s)o0).startReplaceGroup(-134409770);
            v2 = I.getValue(J.INSTANCE.getOutlineColor(), ((s)o0), 6);
        }
        else {
            ((s)o0).startReplaceGroup(0xF7FE47F5);
            v2 = e0.compositeOver--OWjLjI(b0.copy-wmQWz5c$default(I.getValue(J.INSTANCE.getDisabledOutlineColor(), ((s)o0), 6), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), I.getValue(k.INSTANCE.getContainerColor(), ((s)o0), 6));
        }
        ((s)o0).endReplaceGroup();
        boolean z1 = ((s)o0).changed(v2);
        Object object0 = ((s)o0).rememberedValue();
        if(z1 || object0 == o.Companion.getEmpty()) {
            object0 = androidx.compose.foundation.s.BorderStroke-cXLIe8U(J.INSTANCE.getOutlineWidth-D9Ej5fM(), v2);
            ((s)o0).updateRememberedValue(object0);
        }
        return (r)object0;
    }

    public final t outlinedCardColors(o o0, int v) {
        return this.getDefaultOutlinedCardColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6));
    }

    public final t outlinedCardColors-ro_MJ88(long v, long v1, long v2, long v3, o o0, int v4, int v5) {
        long v6 = (v5 & 1) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU();
        long v7 = (v5 & 2) == 0 ? v1 : I.contentColorFor-ek8zF_U(v6, o0, v4 & 14);
        long v8 = (v5 & 4) == 0 ? v2 : b0.Companion.getUnspecified-0d7_KjU();
        if((v5 & 8) != 0) {
            long v9 = b0.copy-wmQWz5c$default(I.contentColorFor-ek8zF_U(v6, o0, v4 & 14), 0.38f, 0.0f, 0.0f, 0.0f, 14, null);
            return this.getDefaultOutlinedCardColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-jRlVdoo(v6, v7, v8, v9);
        }
        return this.getDefaultOutlinedCardColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-jRlVdoo(v6, v7, v8, v3);
    }

    public final w outlinedCardElevation-aqJV_2Y(float f, float f1, float f2, float f3, float f4, float f5, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            f = J.INSTANCE.getContainerElevation-D9Ej5fM();
        }
        if((v1 & 16) != 0) {
            f4 = J.INSTANCE.getDraggedContainerElevation-D9Ej5fM();
        }
        if((v1 & 0x20) != 0) {
            f5 = J.INSTANCE.getDisabledContainerElevation-D9Ej5fM();
        }
        return new w(f, ((v1 & 2) == 0 ? f1 : f), ((v1 & 4) == 0 ? f2 : f), ((v1 & 8) == 0 ? f3 : f), f4, f5, null);
    }
}

