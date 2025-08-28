package net.daum.android.cafe.v5.presentation.screen.composable.ad;

import U7.p;
import U7.q;
import androidx.compose.runtime.o;
import androidx.compose.ui.g;
import androidx.compose.ui.w;
import kotlin.L;

public final class j implements p {
    public final w b;
    public final g c;
    public final CafeAdLoader d;
    public final long e;
    public final q f;
    public final q g;
    public final int h;
    public final int i;

    public j(w w0, g g0, CafeAdLoader cafeAdLoader0, long v, q q0, q q1, int v1, int v2) {
        super();
        this.b = w0;
        this.c = g0;
        this.d = cafeAdLoader0;
        this.e = v;
        this.f = q0;
        this.g = q1;
        this.h = v1;
        this.i = v2;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        ((Integer)object1).intValue();
        k.CafeAsyncAd(this.b, this.c, this.d, this.e, this.f, this.g, ((o)object0), (this.h | 1) & -920350135 | ((0x24924924 & (this.h | 1)) >> 1 | 306783378 & (this.h | 1)) | (306783378 & (this.h | 1)) << 1 & (0x24924924 & (this.h | 1)), this.i);
        return L.INSTANCE;
    }
}

