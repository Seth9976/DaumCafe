package cd;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material3.W2;
import kotlin.L;
import net.daum.android.cafe.activity.popular.read.b;
import net.daum.android.cafe.v5.presentation.base.s;
import net.daum.android.cafe.v5.presentation.screen.ocafe.latest.C;
import net.daum.android.cafe.v5.presentation.screen.ocafe.latest.h;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.v;
import net.daum.android.cafe.v5.presentation.screen.ocafe.t;

public final class o implements p {
    public final int b;
    public final Object c;
    public final a d;
    public final a e;
    public final a f;
    public final l g;
    public final l h;
    public final int i;
    public final s j;
    public final Object k;
    public final Object l;

    public o(h h0, b b0, a a0, a a1, a a2, l l0, l l1, l l2, l l3, int v) {
        this.b = 1;
        super();
        this.j = h0;
        this.c = b0;
        this.d = a0;
        this.e = a1;
        this.f = a2;
        this.g = l0;
        this.h = l1;
        this.k = l2;
        this.l = l3;
        this.i = v;
    }

    public o(v v0, a a0, a a1, a a2, l l0, l l1, l l2, a a3, a a4, int v1) {
        this.b = 2;
        super();
        this.j = v0;
        this.d = a0;
        this.e = a1;
        this.f = a2;
        this.g = l0;
        this.h = l1;
        this.k = l2;
        this.l = a3;
        this.c = a4;
        this.i = v1;
    }

    public o(t t0, W2 w20, LazyListState lazyListState0, b b0, a a0, a a1, a a2, l l0, l l1, int v) {
        this.b = 0;
        super();
        this.j = t0;
        this.k = w20;
        this.l = lazyListState0;
        this.c = b0;
        this.d = a0;
        this.e = a1;
        this.f = a2;
        this.g = l0;
        this.h = l1;
        this.i = v;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                ((Integer)object1).intValue();
                u.OcafeMainScreen(((t)this.j), ((W2)this.k), ((LazyListState)this.l), ((b)this.c), this.d, this.e, this.f, this.g, this.h, ((androidx.compose.runtime.o)object0), (this.i | 1) & -920350135 | ((0x24924924 & (this.i | 1)) >> 1 | 306783378 & (this.i | 1)) | (306783378 & (this.i | 1)) << 1 & (0x24924924 & (this.i | 1)));
                return L.INSTANCE;
            }
            case 1: {
                ((Integer)object1).intValue();
                C.OcafeLatestPostScreen(((h)this.j), ((b)this.c), this.d, this.e, this.f, this.g, this.h, ((l)this.k), ((l)this.l), ((androidx.compose.runtime.o)object0), (this.i | 1) & -920350135 | ((0x24924924 & (this.i | 1)) >> 1 | 306783378 & (this.i | 1)) | (306783378 & (this.i | 1)) << 1 & (0x24924924 & (this.i | 1)));
                return L.INSTANCE;
            }
            default: {
                ((Integer)object1).intValue();
                net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.l.OcafeSearchShotResultScreen(((v)this.j), this.d, this.e, this.f, this.g, this.h, ((l)this.k), ((a)this.l), ((a)this.c), ((androidx.compose.runtime.o)object0), (this.i | 1) & -920350135 | ((0x24924924 & (this.i | 1)) >> 1 | 306783378 & (this.i | 1)) | (306783378 & (this.i | 1)) << 1 & (0x24924924 & (this.i | 1)));
                return L.INSTANCE;
            }
        }
    }
}

