package net.daum.android.cafe.v5.presentation.screen.composable.common.pager;

import U7.p;
import U7.s;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import java.util.List;
import kotlin.L;

public final class b implements p {
    public final w b;
    public final List c;
    public final int d;
    public final long e;
    public final long f;
    public final p g;
    public final s h;
    public final int i;
    public final int j;

    public b(w w0, List list0, int v, long v1, long v2, p p0, s s0, int v3, int v4) {
        super();
        this.b = w0;
        this.c = list0;
        this.d = v;
        this.e = v1;
        this.f = v2;
        this.g = p0;
        this.h = s0;
        this.i = v3;
        this.j = v4;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        ((Integer)object1).intValue();
        CafeHorizontalPagerKt.CafeTabRow-vRFhKjU(this.b, this.c, this.d, this.e, this.f, this.g, this.h, ((o)object0), (this.i | 1) & -920350135 | ((0x24924924 & (this.i | 1)) >> 1 | 306783378 & (this.i | 1)) | (306783378 & (this.i | 1)) << 1 & (0x24924924 & (this.i | 1)), this.j);
        return L.INSTANCE;
    }
}

