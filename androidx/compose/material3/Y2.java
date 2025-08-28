package androidx.compose.material3;

import G.d0;
import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.e0;

public final class y2 {
    public static final int $stable;
    public static final y2 INSTANCE;
    public static final float a;

    static {
        y2.INSTANCE = new y2();  // 初始化器: Ljava/lang/Object;-><init>()V
        y2.a = 16.0f;
    }

    public final x2 colors(o o0, int v) {
        return this.getDefaultSwitchColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6));
    }

    public final x2 colors-V1nXRL4(long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, long v8, long v9, long v10, long v11, long v12, long v13, long v14, long v15, o o0, int v16, int v17, int v18) {
        long v19 = (v18 & 1) == 0 ? v : I.getValue(d0.INSTANCE.getSelectedHandleColor(), o0, 6);
        long v20 = (v18 & 2) == 0 ? v1 : I.getValue(d0.INSTANCE.getSelectedTrackColor(), o0, 6);
        long v21 = (v18 & 4) == 0 ? v2 : b0.Companion.getTransparent-0d7_KjU();
        long v22 = (v18 & 8) == 0 ? v3 : I.getValue(d0.INSTANCE.getSelectedIconColor(), o0, 6);
        long v23 = (v18 & 16) == 0 ? v4 : I.getValue(d0.INSTANCE.getUnselectedHandleColor(), o0, 6);
        long v24 = (v18 & 0x20) == 0 ? v5 : I.getValue(d0.INSTANCE.getUnselectedTrackColor(), o0, 6);
        long v25 = (v18 & 0x40) == 0 ? v6 : I.getValue(d0.INSTANCE.getUnselectedFocusTrackOutlineColor(), o0, 6);
        long v26 = (v18 & 0x80) == 0 ? v7 : I.getValue(d0.INSTANCE.getUnselectedIconColor(), o0, 6);
        long v27 = (v18 & 0x100) == 0 ? v8 : e0.compositeOver--OWjLjI(b0.copy-wmQWz5c$default(I.getValue(d0.INSTANCE.getDisabledSelectedHandleColor(), o0, 6), d0.INSTANCE.getDisabledSelectedHandleOpacity(), 0.0f, 0.0f, 0.0f, 14, null), W0.INSTANCE.getColorScheme(o0, 6).getSurface-0d7_KjU());
        long v28 = (v18 & 0x200) == 0 ? v9 : e0.compositeOver--OWjLjI(b0.copy-wmQWz5c$default(I.getValue(d0.INSTANCE.getDisabledSelectedTrackColor(), o0, 6), d0.INSTANCE.getDisabledTrackOpacity(), 0.0f, 0.0f, 0.0f, 14, null), W0.INSTANCE.getColorScheme(o0, 6).getSurface-0d7_KjU());
        long v29 = (v18 & 0x400) == 0 ? v10 : b0.Companion.getTransparent-0d7_KjU();
        long v30 = (v18 & 0x800) == 0 ? v11 : e0.compositeOver--OWjLjI(b0.copy-wmQWz5c$default(I.getValue(d0.INSTANCE.getDisabledSelectedIconColor(), o0, 6), d0.INSTANCE.getDisabledSelectedIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null), W0.INSTANCE.getColorScheme(o0, 6).getSurface-0d7_KjU());
        long v31 = (v18 & 0x1000) == 0 ? v12 : e0.compositeOver--OWjLjI(b0.copy-wmQWz5c$default(I.getValue(d0.INSTANCE.getDisabledUnselectedHandleColor(), o0, 6), d0.INSTANCE.getDisabledUnselectedHandleOpacity(), 0.0f, 0.0f, 0.0f, 14, null), W0.INSTANCE.getColorScheme(o0, 6).getSurface-0d7_KjU());
        long v32 = (v18 & 0x2000) == 0 ? v13 : e0.compositeOver--OWjLjI(b0.copy-wmQWz5c$default(I.getValue(d0.INSTANCE.getDisabledUnselectedTrackColor(), o0, 6), d0.INSTANCE.getDisabledTrackOpacity(), 0.0f, 0.0f, 0.0f, 14, null), W0.INSTANCE.getColorScheme(o0, 6).getSurface-0d7_KjU());
        if((v18 & 0x4000) != 0) {
            long v33 = e0.compositeOver--OWjLjI(b0.copy-wmQWz5c$default(I.getValue(d0.INSTANCE.getDisabledUnselectedTrackOutlineColor(), o0, 6), d0.INSTANCE.getDisabledTrackOpacity(), 0.0f, 0.0f, 0.0f, 14, null), W0.INSTANCE.getColorScheme(o0, 6).getSurface-0d7_KjU());
            return (v18 & 0x8000) == 0 ? new x2(v19, v20, v21, v22, v23, v24, v25, v26, v27, v28, v29, v30, v31, v32, v33, v15, null) : new x2(v19, v20, v21, v22, v23, v24, v25, v26, v27, v28, v29, v30, v31, v32, v33, e0.compositeOver--OWjLjI(b0.copy-wmQWz5c$default(I.getValue(d0.INSTANCE.getDisabledUnselectedIconColor(), o0, 6), d0.INSTANCE.getDisabledUnselectedIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null), W0.INSTANCE.getColorScheme(o0, 6).getSurface-0d7_KjU()), null);
        }
        return (v18 & 0x8000) == 0 ? new x2(v19, v20, v21, v22, v23, v24, v25, v26, v27, v28, v29, v30, v31, v32, v14, v15, null) : new x2(v19, v20, v21, v22, v23, v24, v25, v26, v27, v28, v29, v30, v31, v32, v14, e0.compositeOver--OWjLjI(b0.copy-wmQWz5c$default(I.getValue(d0.INSTANCE.getDisabledUnselectedIconColor(), o0, 6), d0.INSTANCE.getDisabledUnselectedIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null), W0.INSTANCE.getColorScheme(o0, 6).getSurface-0d7_KjU()), null);
    }

    public final x2 getDefaultSwitchColors$material3_release(G g0) {
        x2 x20 = g0.getDefaultSwitchColorsCached$material3_release();
        if(x20 == null) {
            x20 = new x2(I.fromToken(g0, d0.INSTANCE.getSelectedHandleColor()), I.fromToken(g0, d0.INSTANCE.getSelectedTrackColor()), b0.Companion.getTransparent-0d7_KjU(), I.fromToken(g0, d0.INSTANCE.getSelectedIconColor()), I.fromToken(g0, d0.INSTANCE.getUnselectedHandleColor()), I.fromToken(g0, d0.INSTANCE.getUnselectedTrackColor()), I.fromToken(g0, d0.INSTANCE.getUnselectedFocusTrackOutlineColor()), I.fromToken(g0, d0.INSTANCE.getUnselectedIconColor()), e0.compositeOver--OWjLjI(b0.copy-wmQWz5c$default(I.fromToken(g0, d0.INSTANCE.getDisabledSelectedHandleColor()), d0.INSTANCE.getDisabledSelectedHandleOpacity(), 0.0f, 0.0f, 0.0f, 14, null), g0.getSurface-0d7_KjU()), e0.compositeOver--OWjLjI(b0.copy-wmQWz5c$default(I.fromToken(g0, d0.INSTANCE.getDisabledSelectedTrackColor()), d0.INSTANCE.getDisabledTrackOpacity(), 0.0f, 0.0f, 0.0f, 14, null), g0.getSurface-0d7_KjU()), b0.Companion.getTransparent-0d7_KjU(), e0.compositeOver--OWjLjI(b0.copy-wmQWz5c$default(I.fromToken(g0, d0.INSTANCE.getDisabledSelectedIconColor()), d0.INSTANCE.getDisabledSelectedIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null), g0.getSurface-0d7_KjU()), e0.compositeOver--OWjLjI(b0.copy-wmQWz5c$default(I.fromToken(g0, d0.INSTANCE.getDisabledUnselectedHandleColor()), d0.INSTANCE.getDisabledUnselectedHandleOpacity(), 0.0f, 0.0f, 0.0f, 14, null), g0.getSurface-0d7_KjU()), e0.compositeOver--OWjLjI(b0.copy-wmQWz5c$default(I.fromToken(g0, d0.INSTANCE.getDisabledUnselectedTrackColor()), d0.INSTANCE.getDisabledTrackOpacity(), 0.0f, 0.0f, 0.0f, 14, null), g0.getSurface-0d7_KjU()), e0.compositeOver--OWjLjI(b0.copy-wmQWz5c$default(I.fromToken(g0, d0.INSTANCE.getDisabledUnselectedTrackOutlineColor()), d0.INSTANCE.getDisabledTrackOpacity(), 0.0f, 0.0f, 0.0f, 14, null), g0.getSurface-0d7_KjU()), e0.compositeOver--OWjLjI(b0.copy-wmQWz5c$default(I.fromToken(g0, d0.INSTANCE.getDisabledUnselectedIconColor()), d0.INSTANCE.getDisabledUnselectedIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null), g0.getSurface-0d7_KjU()), null);
            g0.setDefaultSwitchColorsCached$material3_release(x20);
        }
        return x20;
    }

    public final float getIconSize-D9Ej5fM() {
        return y2.a;
    }
}

