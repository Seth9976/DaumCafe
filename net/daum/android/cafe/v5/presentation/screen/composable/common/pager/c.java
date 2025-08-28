package net.daum.android.cafe.v5.presentation.screen.composable.common.pager;

import U7.p;
import U7.r;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import kotlin.L;

public final class c implements p {
    public final w b;
    public final PagerState c;
    public final float d;
    public final float e;
    public final O0 f;
    public final float g;
    public final int h;
    public final r i;
    public final int j;
    public final int k;

    public c(w w0, PagerState pagerState0, float f, float f1, O0 o00, float f2, int v, r r0, int v1, int v2) {
        super();
        this.b = w0;
        this.c = pagerState0;
        this.d = f;
        this.e = f1;
        this.f = o00;
        this.g = f2;
        this.h = v;
        this.i = r0;
        this.j = v1;
        this.k = v2;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        ((Integer)object1).intValue();
        CafeHorizontalPagerKt.CafeCenterHorizontalPager-ghGYof4(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, ((o)object0), (this.j | 1) & -920350135 | ((0x24924924 & (this.j | 1)) >> 1 | 306783378 & (this.j | 1)) | (306783378 & (this.j | 1)) << 1 & (0x24924924 & (this.j | 1)), this.k);
        return L.INSTANCE;
    }
}

