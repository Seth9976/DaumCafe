package net.daum.android.cafe.v5.presentation.screen.composable.common.pager;

import U7.a;
import U7.p;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import kotlin.L;

public final class h implements p {
    public final int b;
    public final w c;
    public final int d;
    public final long e;
    public final long f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final int k;
    public final int l;
    public final Object m;

    public h(w w0, int v, Object object0, long v1, long v2, float f, float f1, float f2, float f3, int v3, int v4, int v5) {
        this.b = v5;
        this.c = w0;
        this.d = v;
        this.m = object0;
        this.e = v1;
        this.f = v2;
        this.g = f;
        this.h = f1;
        this.i = f2;
        this.j = f3;
        this.k = v3;
        this.l = v4;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if(this.b != 0) {
            ((Integer)object1).intValue();
            CafeHorizontalPagerKt.CafeHorizontalPagerIndicator-l69fT-s(this.c, this.d, ((a)this.m), this.e, this.f, this.g, this.h, this.i, this.j, ((o)object0), (this.k | 1) & -920350135 | ((0x24924924 & (this.k | 1)) >> 1 | 306783378 & (this.k | 1)) | (306783378 & (this.k | 1)) << 1 & (0x24924924 & (this.k | 1)), this.l);
            return L.INSTANCE;
        }
        ((Integer)object1).intValue();
        CafeHorizontalPagerKt.CafeHorizontalPagerIndicator-l69fT-s(this.c, this.d, ((PagerState)this.m), this.e, this.f, this.g, this.h, this.i, this.j, ((o)object0), (this.k | 1) & -920350135 | ((0x24924924 & (this.k | 1)) >> 1 | 306783378 & (this.k | 1)) | (306783378 & (this.k | 1)) << 1 & (0x24924924 & (this.k | 1)), this.l);
        return L.INSTANCE;
    }
}

