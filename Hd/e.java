package hd;

import B.d;
import U7.a;
import U7.q;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.W0;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.w;
import kotlin.jvm.internal.A;
import ud.c;

public abstract class e {
    public static final void OcafeShotListItem-qi6gXK8(w w0, long v, long v1, O0 o00, a a0, q q0, o o0, int v2, int v3) {
        w w1;
        w w2;
        O0 o01;
        int v8;
        long v7;
        int v6;
        long v5;
        int v4;
        A.checkNotNullParameter(a0, "onClick");
        A.checkNotNullParameter(q0, "content");
        o o1 = ((s)o0).startRestartGroup(0x6175F16C);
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
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
            o01 = o00;
        }
        else if((v2 & 0xC00) == 0) {
            o01 = o00;
            v4 |= (((s)o1).changed(o01) ? 0x800 : 0x400);
        }
        else {
            o01 = o00;
        }
        if((v2 & 0x6000) == 0) {
            v4 |= (((s)o1).changedInstance(a0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v2) == 0) {
            v4 |= (((s)o1).changedInstance(q0) ? 0x20000 : 0x10000);
        }
        if((74899 & v4) != 74898 || !((s)o1).getSkipping()) {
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
                if((v3 & 8) != 0) {
                    o01 = PaddingKt.PaddingValues-YgX7TsA(12.0f, 8.0f);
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
            SurfaceKt.Surface-T9BRK9s(w2, W0.INSTANCE.getShapes(((s)o1), W0.$stable).getSmall().copy(d.CornerSize(50)), v5, v7, 0.0f, 0.0f, null, b.rememberComposableLambda(2026306929, true, new A9.c(a0, 3, o01, q0), ((s)o1), 54), ((s)o1), v4 & 14 | 0xC00000 | v4 << 3 & 0x380 | v4 << 3 & 0x1C00, 0x70);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new hd.d(w1, v5, v7, o01, a0, q0, v2, v3));
        }
    }
}

