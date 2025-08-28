package net.daum.android.cafe.v5.presentation.screen.composable.common;

import U7.q;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material3.Z;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.w;
import kotlin.jvm.internal.A;
import ud.c;

public abstract class w0 {
    public static final O0 a;

    static {
        w0.a = PaddingKt.PaddingValues-YgX7TsA(18.0f, 9.0f);
    }

    public static final void CafeSelectableChip-xBv1rpU(w w0, boolean z, long v, long v1, long v2, long v3, O0 o00, q q0, o o0, int v4, int v5) {
        O0 o01;
        long v12;
        long v11;
        long v10;
        long v9;
        boolean z2;
        w w1;
        long v16;
        long v15;
        long v14;
        long v13;
        w w2;
        O0 o02;
        int v8;
        long v7;
        boolean z1;
        int v6;
        A.checkNotNullParameter(q0, "content");
        o o1 = ((s)o0).startRestartGroup(-2053038839);
        if((v5 & 1) == 0) {
            v6 = (v4 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v4 : v4;
        }
        else {
            v6 = v4 | 6;
        }
        if((v5 & 2) != 0) {
            v6 |= 0x30;
            z1 = z;
        }
        else if((v4 & 0x30) == 0) {
            z1 = z;
            v6 |= (((s)o1).changed(z1) ? 0x20 : 16);
        }
        else {
            z1 = z;
        }
        if((v4 & 0x180) == 0) {
            if((v5 & 4) == 0) {
                v7 = v;
                v8 = ((s)o1).changed(v7) ? 0x100 : 0x80;
            }
            else {
                v7 = v;
                v8 = 0x80;
            }
            v6 |= v8;
        }
        else {
            v7 = v;
        }
        if((v4 & 0xC00) == 0) {
            v6 |= ((v5 & 8) != 0 || !((s)o1).changed(v1) ? 0x400 : 0x800);
        }
        if((v4 & 0x6000) == 0) {
            v6 |= ((v5 & 16) != 0 || !((s)o1).changed(v2) ? 0x2000 : 0x4000);
        }
        if((0x30000 & v4) == 0) {
            v6 |= ((v5 & 0x20) != 0 || !((s)o1).changed(v3) ? 0x10000 : 0x20000);
        }
        if((v5 & 0x40) != 0) {
            v6 |= 0x180000;
        }
        else if((v4 & 0x180000) == 0) {
            v6 |= (((s)o1).changed(o00) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v4) == 0) {
            v6 |= (((s)o1).changedInstance(q0) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v6) != 4793490 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v4 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v5 & 1) == 0 ? w0 : w.Companion;
                if((v5 & 2) != 0) {
                    z1 = false;
                }
                v13 = (v5 & 4) == 0 ? v7 : c.INSTANCE.getColors(((s)o1), 6).getBtnWhite(((s)o1), 0);
                v14 = (v5 & 8) == 0 ? v1 : c.INSTANCE.getColors(((s)o1), 6).getBtnRed(((s)o1), 0);
                v15 = (v5 & 16) == 0 ? v2 : c.INSTANCE.getColors(((s)o1), 6).getType1(((s)o1), 0);
                v16 = (v5 & 0x20) == 0 ? v3 : c.INSTANCE.getColors(((s)o1), 6).getTypeOnlyWhite(((s)o1), 0);
                o02 = (v5 & 0x40) == 0 ? o00 : w0.a;
            }
            else {
                ((s)o1).skipToGroupEnd();
                o02 = o00;
                w2 = w0;
                v13 = v7;
                v14 = v1;
                v15 = v2;
                v16 = v3;
            }
            ((s)o1).endDefaults();
            CompositionLocalKt.CompositionLocalProvider(Z.getLocalContentColor().provides(b0.box-impl((z1 ? v16 : v15))), b.rememberComposableLambda(1930539081, true, new u0(w2, z1, v14, v13, o02, q0), ((s)o1), 54), ((s)o1), a1.$stable | 0x30);
            w1 = w2;
            z2 = z1;
            v9 = v13;
            o01 = o02;
            v10 = v14;
            v11 = v15;
            v12 = v16;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            z2 = z1;
            v9 = v7;
            v10 = v1;
            v11 = v2;
            v12 = v3;
            o01 = o00;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new v0(w1, z2, v9, v10, v11, v12, o01, q0, v4, v5));
        }
    }

    public static final O0 getDefaultCafeSelectableChipPadding() {
        return w0.a;
    }
}

