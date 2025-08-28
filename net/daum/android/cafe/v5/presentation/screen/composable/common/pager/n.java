package net.daum.android.cafe.v5.presentation.screen.composable.common.pager;

import U7.p;
import U7.r;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.j;
import androidx.compose.ui.e;
import androidx.compose.ui.w;
import kotlin.L;

public final class n implements p {
    public final w b;
    public final PagerState c;
    public final j d;
    public final O0 e;
    public final float f;
    public final int g;
    public final e h;
    public final boolean i;
    public final r j;
    public final int k;
    public final int l;

    public n(w w0, PagerState pagerState0, j j0, O0 o00, float f, int v, e e0, boolean z, r r0, int v1, int v2) {
        super();
        this.b = w0;
        this.c = pagerState0;
        this.d = j0;
        this.e = o00;
        this.f = f;
        this.g = v;
        this.h = e0;
        this.i = z;
        this.j = r0;
        this.k = v1;
        this.l = v2;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        ((Integer)object1).intValue();
        o.CafeVerticalPager-gNPyAyM(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, ((androidx.compose.runtime.o)object0), (this.k | 1) & -920350135 | ((0x24924924 & (this.k | 1)) >> 1 | 306783378 & (this.k | 1)) | (306783378 & (this.k | 1)) << 1 & (0x24924924 & (this.k | 1)), this.l);
        return L.INSTANCE;
    }
}

