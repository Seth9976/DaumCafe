package net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable;

import Tc.n;
import U7.l;
import U7.p;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material3.U2;
import androidx.compose.runtime.o;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.h;
import net.daum.android.cafe.activity.popular.read.b;
import net.daum.android.cafe.v5.domain.feature.r;
import net.daum.android.cafe.v5.presentation.model.Shots;
import net.daum.android.cafe.v5.presentation.screen.otable.shot.q;
import sd.a;

public final class z implements p {
    public final int b;
    public final l c;
    public final int d;
    public final boolean e;
    public final int f;
    public final int g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final Object k;
    public final Object l;
    public final Object m;
    public final h n;
    public final Object o;
    public final h p;

    public z(Y y0, l l0, a a0, Shots shots0, int v, net.daum.android.cafe.v5.presentation.screen.otable.shot.h h0, boolean z, l l1, l l2, l l3, r r0, l l4, int v1, int v2) {
        this.b = 1;
        super();
        this.h = y0;
        this.c = l0;
        this.i = a0;
        this.j = shots0;
        this.d = v;
        this.k = h0;
        this.e = z;
        this.l = l1;
        this.m = l2;
        this.n = l3;
        this.o = r0;
        this.p = l4;
        this.f = v1;
        this.g = v2;
    }

    public z(w w0, boolean z, U2 u20, LazyListState lazyListState0, n n0, String s, b b0, U7.a a0, U7.a a1, U7.a a2, l l0, int v, int v1, int v2) {
        this.b = 0;
        super();
        this.h = w0;
        this.e = z;
        this.i = u20;
        this.j = lazyListState0;
        this.k = n0;
        this.l = s;
        this.m = b0;
        this.n = a0;
        this.o = a1;
        this.p = a2;
        this.c = l0;
        this.d = v;
        this.f = v1;
        this.g = v2;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if(this.b != 0) {
            ((Integer)object1).intValue();
            q.OtableAddShotScreen(((Y)this.h), this.c, ((a)this.i), ((Shots)this.j), this.d, ((net.daum.android.cafe.v5.presentation.screen.otable.shot.h)this.k), this.e, ((l)this.l), ((l)this.m), ((l)this.n), ((r)this.o), ((l)this.p), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g & -920350135 | ((0x24924924 & this.g) >> 1 | 306783378 & this.g) | (306783378 & this.g) << 1 & (0x24924924 & this.g));
            return L.INSTANCE;
        }
        ((Integer)object1).intValue();
        B.MainListContent(((w)this.h), this.e, ((U2)this.i), ((LazyListState)this.j), ((n)this.k), ((String)this.l), ((b)this.m), ((U7.a)this.n), ((U7.a)this.o), ((U7.a)this.p), this.c, ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)), this.f & -920350135 | ((0x24924924 & this.f) >> 1 | 306783378 & this.f) | (306783378 & this.f) << 1 & (0x24924924 & this.f), this.g);
        return L.INSTANCE;
    }
}

