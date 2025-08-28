package hd;

import Tc.n;
import U7.a;
import U7.l;
import U7.q;
import androidx.compose.foundation.gestures.E;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.s;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.o;
import androidx.compose.ui.f;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.h;
import net.daum.android.cafe.v5.presentation.model.OcafeShotSearchPost;
import net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyRowKt;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.composable.g;

public final class p implements U7.p {
    public final int b;
    public final w c;
    public final l d;
    public final int e;
    public final int f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final Object k;
    public final h l;

    public p(w w0, LazyListState lazyListState0, O0 o00, s s0, f f0, E e0, q q0, l l0, int v, int v1) {
        this.b = 1;
        super();
        this.c = w0;
        this.g = lazyListState0;
        this.h = o00;
        this.i = s0;
        this.j = f0;
        this.k = e0;
        this.l = q0;
        this.d = l0;
        this.e = v;
        this.f = v1;
    }

    public p(w w0, Integer integer0, n n0, LazyListState lazyListState0, a a0, a a1, l l0, l l1, int v, int v1) {
        this.b = 2;
        super();
        this.c = w0;
        this.g = integer0;
        this.h = n0;
        this.j = lazyListState0;
        this.k = a0;
        this.l = a1;
        this.d = l0;
        this.i = l1;
        this.e = v;
        this.f = v1;
    }

    public p(w w0, String s, OcafeShotSearchPost ocafeShotSearchPost0, l l0, l l1, l l2, l l3, l l4, int v, int v1) {
        this.b = 0;
        super();
        this.c = w0;
        this.g = s;
        this.h = ocafeShotSearchPost0;
        this.d = l0;
        this.i = l1;
        this.j = l2;
        this.k = l3;
        this.l = l4;
        this.e = v;
        this.f = v1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                ((Integer)object1).intValue();
                r.SearchShotResultListItem(this.c, ((String)this.g), ((OcafeShotSearchPost)this.h), this.d, ((l)this.i), ((l)this.j), ((l)this.k), ((l)this.l), ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)), this.f);
                return L.INSTANCE;
            }
            case 1: {
                ((Integer)object1).intValue();
                CafeLazyRowKt.CafeLazyRow(this.c, ((LazyListState)this.g), ((O0)this.h), ((s)this.i), ((f)this.j), ((E)this.k), ((q)this.l), this.d, ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)), this.f);
                return L.INSTANCE;
            }
            default: {
                ((Integer)object1).intValue();
                g.OcafeProfilePostListContent(this.c, ((Integer)this.g), ((n)this.h), ((LazyListState)this.j), ((a)this.k), ((a)this.l), this.d, ((l)this.i), ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)), this.f);
                return L.INSTANCE;
            }
        }
    }
}

