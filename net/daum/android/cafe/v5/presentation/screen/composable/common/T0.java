package net.daum.android.cafe.v5.presentation.screen.composable.common;

import Fa.U;
import U7.p;
import U7.q;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.w;
import kotlin.jvm.internal.A;
import ud.c;

public abstract class t0 {
    public static final void CafeScaffold-DTcfvLk(w w0, long v, long v1, p p0, q q0, o o0, int v2, int v3) {
        w w1;
        w w2;
        int v8;
        long v7;
        int v6;
        long v5;
        int v4;
        A.checkNotNullParameter(p0, "topBar");
        A.checkNotNullParameter(q0, "content");
        o o1 = ((s)o0).startRestartGroup(0x90F78E1B);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v2 & 0x30) == 0) {
            if((v3 & 2) == 0) {
                v5 = v;
                v6 = ((s)o1).changed(v5) ? 0x20 : 16;
            }
            else {
                v5 = v;
                v6 = 16;
            }
            v4 |= v6;
        }
        else {
            v5 = v;
        }
        if((v2 & 0x180) == 0) {
            if((v3 & 4) == 0) {
                v7 = v1;
                v8 = ((s)o1).changed(v7) ? 0x100 : 0x80;
            }
            else {
                v7 = v1;
                v8 = 0x80;
            }
            v4 |= v8;
        }
        else {
            v7 = v1;
        }
        if((v2 & 0xC00) == 0) {
            v4 |= (((s)o1).changedInstance(p0) ? 0x800 : 0x400);
        }
        if((v2 & 0x6000) == 0) {
            v4 |= (((s)o1).changedInstance(q0) ? 0x4000 : 0x2000);
        }
        if((v4 & 9363) != 9362 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v2 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v3 & 1) == 0 ? w0 : w.Companion;
                if((v3 & 2) != 0) {
                    v5 = c.INSTANCE.getColors(((s)o1), 6).getBg1White(((s)o1), 0);
                    v4 &= 0xFFFFFF8F;
                }
                if((v3 & 4) != 0) {
                    v7 = c.INSTANCE.getColors(((s)o1), 6).getType1(((s)o1), 0);
                    v4 &= -897;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v3 & 2) != 0) {
                    v4 &= 0xFFFFFF8F;
                }
                if((v3 & 4) != 0) {
                    v4 &= -897;
                }
                w2 = w0;
            }
            ((s)o1).endDefaults();
            SurfaceKt.Surface-T9BRK9s(w2, null, v5, v7, 0.0f, 0.0f, null, b.rememberComposableLambda(0xF7C91660, true, new s0(p0, q0, 1), ((s)o1), 54), ((s)o1), v4 & 14 | 0xC00000 | v4 << 3 & 0x380 | v4 << 3 & 0x1C00, 0x72);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new r0(w1, v5, v7, p0, q0, v2, v3));
        }
    }

    public static final void a(p p0, q q0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(-2074868904);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(p0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(q0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            Object object0 = ((s)o1).rememberedValue();
            if((((v1 & 14) == 4 ? 1 : 0) | ((v1 & 0x70) == 0x20 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new s0(p0, q0, 0);
                ((s)o1).updateRememberedValue(object0);
            }
            SubcomposeLayoutKt.SubcomposeLayout(null, ((p)object0), ((s)o1), 0, 1);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U(p0, q0, v, 1));
        }
    }
}

