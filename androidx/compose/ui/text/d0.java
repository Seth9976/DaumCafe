package androidx.compose.ui.text;

import androidx.compose.ui.text.font.s;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.unit.LayoutDirection;
import g0.B;
import g0.d;
import g0.e;
import java.util.List;
import kotlin.collections.h0;

public final class d0 {
    public static final int $stable;
    public static final c0 Companion;
    public final s a;
    public final e b;
    public final LayoutDirection c;
    public final Y d;

    static {
        d0.Companion = new c0(null);
    }

    public d0(s s0, e e0, LayoutDirection layoutDirection0, int v) {
        super();
        this.a = s0;
        this.b = e0;
        this.c = layoutDirection0;
        this.d = v <= 0 ? null : new Y(v);
    }

    public d0(s s0, e e0, LayoutDirection layoutDirection0, int v, int v1, kotlin.jvm.internal.s s1) {
        if((v1 & 8) != 0) {
            v = 8;
        }
        this(s0, e0, layoutDirection0, v);
    }

    public final a0 measure-wNUYSr0(String s, k0 k00, int v, boolean z, int v1, long v2, LayoutDirection layoutDirection0, e e0, s s1, boolean z1) {
        return d0.measure-xDpz5zY$default(this, new i(s, null, null, 6, null), k00, v, z, v1, null, v2, layoutDirection0, e0, s1, z1, 0x20, null);
    }

    public static a0 measure-wNUYSr0$default(d0 d00, String s, k0 k00, int v, boolean z, int v1, long v2, LayoutDirection layoutDirection0, e e0, s s1, boolean z1, int v3, Object object0) {
        k0 k01 = (v3 & 2) == 0 ? k00 : k0.Companion.getDefault();
        int v4 = (v3 & 4) == 0 ? v : Q.Companion.getClip-gIe3tQ8();
        boolean z2 = (v3 & 8) == 0 ? z : true;
        int v5 = (v3 & 16) == 0 ? v1 : 0x7FFFFFFF;
        long v6 = (v3 & 0x20) == 0 ? v2 : d.Constraints$default(0, 0, 0, 0, 15, null);
        LayoutDirection layoutDirection1 = (v3 & 0x40) == 0 ? layoutDirection0 : d00.c;
        e e1 = (v3 & 0x80) == 0 ? e0 : d00.b;
        s s2 = (v3 & 0x100) == 0 ? s1 : d00.a;
        return (v3 & 0x200) == 0 ? d00.measure-wNUYSr0(s, k01, v4, z2, v5, v6, layoutDirection1, e1, s2, z1) : d00.measure-wNUYSr0(s, k01, v4, z2, v5, v6, layoutDirection1, e1, s2, false);
    }

    public final a0 measure-xDpz5zY(i i0, k0 k00, int v, boolean z, int v1, List list0, long v2, LayoutDirection layoutDirection0, e e0, s s0, boolean z1) {
        Z z2 = new Z(i0, k00, list0, v1, z, v, e0, layoutDirection0, s0, v2, null);
        Y y0 = this.d;
        a0 a00 = z1 || y0 == null ? null : y0.get(z2);
        if(a00 != null) {
            return a00.copy-O0kMr_c(z2, d.constrain-4WqzIAM(v2, B.IntSize(androidx.compose.ui.text.B.ceilToInt(a00.getMultiParagraph().getWidth()), androidx.compose.ui.text.B.ceilToInt(a00.getMultiParagraph().getHeight()))));
        }
        a0 a01 = c0.access$layout(d0.Companion, z2);
        if(y0 != null) {
            y0.put(z2, a01);
        }
        return a01;
    }

    public static a0 measure-xDpz5zY$default(d0 d00, i i0, k0 k00, int v, boolean z, int v1, List list0, long v2, LayoutDirection layoutDirection0, e e0, s s0, boolean z1, int v3, Object object0) {
        k0 k01 = (v3 & 2) == 0 ? k00 : k0.Companion.getDefault();
        int v4 = (v3 & 4) == 0 ? v : Q.Companion.getClip-gIe3tQ8();
        boolean z2 = (v3 & 8) == 0 ? z : true;
        int v5 = (v3 & 16) == 0 ? v1 : 0x7FFFFFFF;
        List list1 = (v3 & 0x20) == 0 ? list0 : h0.emptyList();
        long v6 = (v3 & 0x40) == 0 ? v2 : d.Constraints$default(0, 0, 0, 0, 15, null);
        LayoutDirection layoutDirection1 = (v3 & 0x80) == 0 ? layoutDirection0 : d00.c;
        e e1 = (v3 & 0x100) == 0 ? e0 : d00.b;
        s s1 = (v3 & 0x200) == 0 ? s0 : d00.a;
        return (v3 & 0x400) == 0 ? d00.measure-xDpz5zY(i0, k01, v4, z2, v5, list1, v6, layoutDirection1, e1, s1, z1) : d00.measure-xDpz5zY(i0, k01, v4, z2, v5, list1, v6, layoutDirection1, e1, s1, false);
    }
}

