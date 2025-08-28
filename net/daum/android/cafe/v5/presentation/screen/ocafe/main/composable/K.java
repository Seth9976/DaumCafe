package net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable;

import U7.q;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.u;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.w;
import kotlin.jvm.internal.A;
import kotlin.text.P;
import ud.c;

public abstract class k {
    public static final void OcafeMainCard-vywBR7E(w w0, O0 o00, w1 w10, long v, long v1, float f, q q0, o o0, int v2, int v3) {
        float f1;
        long v12;
        long v11;
        w1 w12;
        O0 o02;
        w w1;
        w w2;
        float f2;
        long v14;
        long v13;
        w1 w13;
        int v10;
        long v9;
        int v8;
        long v7;
        int v6;
        w1 w11;
        int v5;
        O0 o01;
        int v4;
        A.checkNotNullParameter(q0, "content");
        o o1 = ((s)o0).startRestartGroup(0x7D286110);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v2 & 0x30) == 0) {
            if((v3 & 2) == 0) {
                o01 = o00;
                v5 = ((s)o1).changed(o01) ? 0x20 : 16;
            }
            else {
                o01 = o00;
                v5 = 16;
            }
            v4 |= v5;
        }
        else {
            o01 = o00;
        }
        if((v2 & 0x180) == 0) {
            if((v3 & 4) == 0) {
                w11 = w10;
                v6 = ((s)o1).changed(w11) ? 0x100 : 0x80;
            }
            else {
                w11 = w10;
                v6 = 0x80;
            }
            v4 |= v6;
        }
        else {
            w11 = w10;
        }
        if((v2 & 0xC00) == 0) {
            if((v3 & 8) == 0) {
                v7 = v;
                v8 = ((s)o1).changed(v7) ? 0x800 : 0x400;
            }
            else {
                v7 = v;
                v8 = 0x400;
            }
            v4 |= v8;
        }
        else {
            v7 = v;
        }
        if((v2 & 0x6000) == 0) {
            if((v3 & 16) == 0) {
                v9 = v1;
                v10 = ((s)o1).changed(v9) ? 0x4000 : 0x2000;
            }
            else {
                v9 = v1;
                v10 = 0x2000;
            }
            v4 |= v10;
        }
        else {
            v9 = v1;
        }
        if((v3 & 0x20) != 0) {
            v4 |= 0x30000;
        }
        else if((0x30000 & v2) == 0) {
            v4 |= (((s)o1).changed(f) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v2) == 0) {
            v4 |= (((s)o1).changedInstance(q0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v4) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v2 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w3 = (v3 & 1) == 0 ? w0 : w.Companion;
                if((v3 & 2) != 0) {
                    v4 &= 0xFFFFFF8F;
                    o01 = h.INSTANCE.cardPaddingValues(true);
                }
                if((v3 & 4) != 0) {
                    v4 &= -897;
                    w11 = B.k.RoundedCornerShape-0680j_4(10.0f);
                }
                if((v3 & 8) != 0) {
                    v4 &= 0xFFFFE3FF;
                    v7 = c.INSTANCE.getColors(((s)o1), 6).getBg1White(((s)o1), 0);
                }
                if((v3 & 16) != 0) {
                    v9 = c.INSTANCE.getColors(((s)o1), 6).getType1(((s)o1), 0);
                    v4 &= 0xFFFF1FFF;
                }
                if((v3 & 0x20) == 0) {
                    w13 = w11;
                    v13 = v7;
                    v14 = v9;
                    f2 = f;
                }
                else {
                    f2 = 5.0f;
                    w13 = w11;
                    v13 = v7;
                    v14 = v9;
                }
                w2 = w3;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v3 & 2) != 0) {
                    v4 &= 0xFFFFFF8F;
                }
                if((v3 & 4) != 0) {
                    v4 &= -897;
                }
                if((v3 & 8) != 0) {
                    v4 &= 0xFFFFE3FF;
                }
                if((v3 & 16) != 0) {
                    v4 &= 0xFFFF1FFF;
                }
                w13 = w11;
                v13 = v7;
                v14 = v9;
                f2 = f;
                w2 = w0;
            }
            ((s)o1).endDefaults();
            CardKt.Card(PaddingKt.padding(w.Companion, o01).then(w2), w13, u.INSTANCE.cardColors-ro_MJ88(v13, v14, 0L, 0L, ((s)o1), v4 >> 9 & 0x7E | u.$stable << 12, 12), u.INSTANCE.cardElevation-aqJV_2Y(f2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, ((s)o1), v4 >> 15 & 14 | u.$stable << 18, 62), null, q0, ((s)o1), v4 >> 3 & 0x70070, 16);
            w1 = w2;
            o02 = o01;
            w12 = w13;
            v11 = v13;
            v12 = v14;
            f1 = f2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            o02 = o01;
            w12 = w11;
            v11 = v7;
            v12 = v9;
            f1 = f;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new j(w1, o02, w12, v11, v12, f1, q0, v2, v3));
        }
    }

    public static final void OcafeMainRow-sW7UJKQ(w w0, long v, boolean z, q q0, o o0, int v1, int v2) {
        w w1;
        w w2;
        boolean z1;
        int v5;
        long v4;
        int v3;
        A.checkNotNullParameter(q0, "content");
        o o1 = ((s)o0).startRestartGroup(0x5B440B29);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v1 & 0x30) == 0) {
            if((v2 & 2) == 0) {
                v4 = v;
                v5 = ((s)o1).changed(v4) ? 0x20 : 16;
            }
            else {
                v4 = v;
                v5 = 16;
            }
            v3 |= v5;
        }
        else {
            v4 = v;
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
            z1 = z;
        }
        else if((v1 & 0x180) == 0) {
            z1 = z;
            v3 |= (((s)o1).changed(z1) ? 0x100 : 0x80);
        }
        else {
            z1 = z;
        }
        if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changedInstance(q0) ? 0x800 : 0x400);
        }
        if((v3 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v2 & 1) == 0 ? w0 : w.Companion;
                if((v2 & 2) != 0) {
                    v4 = c.INSTANCE.getColors(((s)o1), 6).getType1(((s)o1), 0);
                    v3 &= 0xFFFFFF8F;
                }
                if((v2 & 4) != 0) {
                    z1 = false;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 2) != 0) {
                    v3 &= 0xFFFFFF8F;
                }
                w2 = w0;
            }
            ((s)o1).endDefaults();
            SurfaceKt.Surface-T9BRK9s(PaddingKt.padding-qDBjuR0$default(w.Companion, 16.0f, 0.0f, 16.0f, 0.0f, 10, null).then(w2), null, c.INSTANCE.getColors(((s)o1), 6).getTransparent(((s)o1), 0), v4, 0.0f, 0.0f, null, b.rememberComposableLambda(0x3674FC04, true, new P(z1, q0), ((s)o1), 54), ((s)o1), v3 << 6 & 0x1C00 | 0xC00000, 0x72);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new i(w1, v4, z1, q0, v1, v2));
        }
    }
}

