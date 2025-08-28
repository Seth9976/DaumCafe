package net.daum.android.cafe.appwidget.composable;

import androidx.compose.material3.Z;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.x;
import androidx.glance.text.TextKt;
import androidx.glance.y;
import kotlin.jvm.internal.A;

public abstract class d {
    public static final void CafeGlanceText-ok3c9kE(y y0, String s, long v, k0 k00, T t0, x x0, int v1, o o0, int v2, int v3) {
        int v8;
        x x2;
        T t2;
        long v7;
        y y1;
        y y2;
        T t3;
        long v10;
        int v9;
        x x1;
        T t1;
        int v6;
        long v5;
        int v4;
        A.checkNotNullParameter(s, "text");
        A.checkNotNullParameter(k00, "style");
        o o1 = ((s)o0).startRestartGroup(0x547164B7);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o1).changed(y0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v2 & 0x30) == 0) {
            v4 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            if((v3 & 4) == 0) {
                v5 = v;
                v6 = ((s)o1).changed(v5) ? 0x100 : 0x80;
            }
            else {
                v5 = v;
                v6 = 0x80;
            }
            v4 |= v6;
        }
        else {
            v5 = v;
        }
        if((v2 & 0xC00) == 0) {
            v4 |= (((s)o1).changed(k00) ? 0x800 : 0x400);
        }
        if((v3 & 16) != 0) {
            v4 |= 0x6000;
            t1 = t0;
        }
        else if((v2 & 0x6000) == 0) {
            t1 = t0;
            v4 |= (((s)o1).changed(t1) ? 0x4000 : 0x2000);
        }
        else {
            t1 = t0;
        }
        if((v3 & 0x20) != 0) {
            v4 |= 0x30000;
            x1 = x0;
        }
        else if((0x30000 & v2) == 0) {
            x1 = x0;
            v4 |= (((s)o1).changed(x1) ? 0x20000 : 0x10000);
        }
        else {
            x1 = x0;
        }
        if((v3 & 0x40) != 0) {
            v4 |= 0x180000;
        }
        else if((0x180000 & v2) == 0) {
            v4 |= (((s)o1).changed(v1) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v4) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v2 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                y y3 = (v3 & 1) == 0 ? y0 : y.Companion;
                if((v3 & 4) != 0) {
                    v5 = ((b0)((s)o1).consume(Z.getLocalContentColor())).unbox-impl();
                    v4 &= -897;
                }
                if((v3 & 16) != 0) {
                    t1 = null;
                }
                if((v3 & 0x20) != 0) {
                    x1 = null;
                }
                if((v3 & 0x40) == 0) {
                    y2 = y3;
                label_81:
                    v10 = v5;
                    t3 = t1;
                    x2 = x1;
                    v9 = v1;
                }
                else {
                    y2 = y3;
                    v9 = 0x7FFFFFFF;
                    v10 = v5;
                    t3 = t1;
                    x2 = x1;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v3 & 4) != 0) {
                    v4 &= -897;
                }
                y2 = y0;
                goto label_81;
            }
            ((s)o1).endDefaults();
            TextKt.Text(s, y2, Db.d.toGlance-2rk-Xng(k00, v10, t3, x2, ((s)o1), v4 >> 9 & 14 | v4 >> 3 & 0x70 | v4 >> 6 & 0x380 | v4 >> 6 & 0x1C00, 0), v9, ((s)o1), v4 << 3 & 0x70 | v4 >> 3 & 14 | v4 >> 9 & 0x1C00, 0);
            y1 = y2;
            v7 = v10;
            t2 = t3;
            v8 = v9;
        }
        else {
            ((s)o1).skipToGroupEnd();
            y1 = y0;
            v7 = v5;
            t2 = t1;
            x2 = x1;
            v8 = v1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new c(y1, s, v7, k00, t2, x2, v8, v2, v3));
        }
    }
}

