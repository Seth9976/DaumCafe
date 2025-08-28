package com.kakao.kandinsky.designsystem.theme;

import androidx.compose.material3.Y2;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.font.X;
import androidx.compose.ui.text.font.t;
import androidx.compose.ui.text.k0;
import g0.F;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001A\u0010\u0001\u001A\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001A\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/material3/Y2;", "Typography", "Landroidx/compose/material3/Y2;", "getTypography", "()Landroidx/compose/material3/Y2;", "designsystem_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class TypeKt {
    private static final Y2 Typography;

    static {
        X x0 = t.Companion.getSansSerif();
        k0 k00 = new k0(0L, F.getSp(14), T.Companion.getNormal(), null, null, x0, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFD9, null);
        X x1 = t.Companion.getSansSerif();
        k0 k01 = new k0(0L, F.getSp(13), T.Companion.getNormal(), null, null, x1, null, 0L, null, null, null, 0L, null, null, null, 0, 0, F.getSp(20), null, null, null, 0, 0, null, 0xFDFFD9, null);
        X x2 = t.Companion.getSansSerif();
        k0 k02 = new k0(0L, F.getSp(11), T.Companion.getNormal(), null, null, x2, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFD9, null);
        X x3 = t.Companion.getSansSerif();
        k0 k03 = new k0(0L, F.getSp(15), T.Companion.getBold(), null, null, x3, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFD9, null);
        X x4 = t.Companion.getSansSerif();
        k0 k04 = new k0(0L, F.getSp(15), T.Companion.getNormal(), null, null, x4, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFD9, null);
        X x5 = t.Companion.getSansSerif();
        TypeKt.Typography = new Y2(null, null, null, new k0(0L, F.getSp(16), T.Companion.getNormal(), null, null, x5, null, 0L, null, null, null, 0L, null, null, null, 0, 0, F.getSp(24), null, null, null, 0, 0, null, 0xFDFFD9, null), k03, k04, null, null, null, k00, k01, k02, null, null, null, 0x71C7, null);
    }

    public static final Y2 getTypography() {
        return TypeKt.Typography;
    }
}

