package net.daum.android.cafe.v5.presentation.screen.composable.common.pager;

import U7.l;
import U7.p;
import U7.q;
import U7.r;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.j;
import androidx.compose.runtime.o;
import androidx.compose.ui.e;
import androidx.compose.ui.f;
import androidx.compose.ui.w;
import java.util.List;
import kotlin.L;
import kotlin.h;

public final class d implements p {
    public final int b;
    public final w c;
    public final PagerState d;
    public final O0 e;
    public final j f;
    public final float g;
    public final int h;
    public final boolean i;
    public final Object j;
    public final int k;
    public final int l;
    public final Object m;
    public final h n;

    public d(w w0, PagerState pagerState0, j j0, O0 o00, float f, int v, f f1, boolean z, l l0, r r0, int v1, int v2) {
        this.b = 0;
        super();
        this.c = w0;
        this.d = pagerState0;
        this.f = j0;
        this.e = o00;
        this.g = f;
        this.h = v;
        this.j = f1;
        this.i = z;
        this.m = l0;
        this.n = r0;
        this.k = v1;
        this.l = v2;
    }

    public d(w w0, List list0, PagerState pagerState0, O0 o00, j j0, float f, int v, e e0, boolean z, q q0, int v1, int v2) {
        this.b = 2;
        super();
        this.c = w0;
        this.j = list0;
        this.d = pagerState0;
        this.e = o00;
        this.f = j0;
        this.g = f;
        this.h = v;
        this.m = e0;
        this.i = z;
        this.n = q0;
        this.k = v1;
        this.l = v2;
    }

    public d(w w0, List list0, PagerState pagerState0, O0 o00, j j0, float f, int v, boolean z, f f1, q q0, int v1, int v2) {
        this.b = 1;
        super();
        this.c = w0;
        this.m = list0;
        this.d = pagerState0;
        this.e = o00;
        this.f = j0;
        this.g = f;
        this.h = v;
        this.i = z;
        this.j = f1;
        this.n = q0;
        this.k = v1;
        this.l = v2;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                ((Integer)object1).intValue();
                CafeHorizontalPagerKt.CafeHorizontalPager-Fsagccs(this.c, this.d, this.f, this.e, this.g, this.h, ((f)this.j), this.i, ((l)this.m), ((r)this.n), ((o)object0), (this.k | 1) & -920350135 | ((0x24924924 & (this.k | 1)) >> 1 | 306783378 & (this.k | 1)) | (306783378 & (this.k | 1)) << 1 & (0x24924924 & (this.k | 1)), this.l);
                return L.INSTANCE;
            }
            case 1: {
                ((Integer)object1).intValue();
                CafeHorizontalPagerKt.CafeInfiniteLoopHorizontalPager-zadm560(this.c, ((List)this.m), this.d, this.e, this.f, this.g, this.h, this.i, ((f)this.j), ((q)this.n), ((o)object0), (this.k | 1) & -920350135 | ((0x24924924 & (this.k | 1)) >> 1 | 306783378 & (this.k | 1)) | (306783378 & (this.k | 1)) << 1 & (0x24924924 & (this.k | 1)), this.l);
                return L.INSTANCE;
            }
            default: {
                ((Integer)object1).intValue();
                net.daum.android.cafe.v5.presentation.screen.composable.common.pager.o.CafeInfiniteLoopVerticalPager-zadm560(this.c, ((List)this.j), this.d, this.e, this.f, this.g, this.h, ((e)this.m), this.i, ((q)this.n), ((o)object0), (this.k | 1) & -920350135 | ((0x24924924 & (this.k | 1)) >> 1 | 306783378 & (this.k | 1)) | (306783378 & (this.k | 1)) << 1 & (0x24924924 & (this.k | 1)), this.l);
                return L.INSTANCE;
            }
        }
    }
}

