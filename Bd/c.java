package bd;

import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.r;
import androidx.compose.material3.n;
import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import kotlin.L;
import net.daum.android.cafe.v5.domain.model.OtableRankingInfoModel;
import net.daum.android.cafe.v5.presentation.model.OtableExploreItem;
import net.daum.android.cafe.v5.presentation.screen.composable.common.e;

public final class c implements p {
    public final int b;
    public final w c;
    public final boolean d;
    public final int e;
    public final int f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final Object k;
    public final Object l;

    public c(X0 x00, w w0, String s, boolean z, n n0, O0 o00, k0 k00, a a0, int v, int v1) {
        this.b = 2;
        super();
        this.g = x00;
        this.c = w0;
        this.h = s;
        this.d = z;
        this.i = n0;
        this.j = o00;
        this.k = k00;
        this.l = a0;
        this.e = v;
        this.f = v1;
    }

    public c(X0 x00, w w0, boolean z, n n0, O0 o00, k0 k00, a a0, q q0, int v, int v1) {
        this.b = 3;
        super();
        this.g = x00;
        this.c = w0;
        this.d = z;
        this.h = n0;
        this.i = o00;
        this.j = k00;
        this.k = a0;
        this.l = q0;
        this.e = v;
        this.f = v1;
    }

    public c(w w0, Object object0, Integer integer0, String s, boolean z, B b0, r r0, w1 w10, int v, int v1) {
        this.b = 1;
        super();
        this.c = w0;
        this.g = object0;
        this.h = integer0;
        this.i = s;
        this.d = z;
        this.j = b0;
        this.k = r0;
        this.l = w10;
        this.e = v;
        this.f = v1;
    }

    public c(w w0, boolean z, OtableRankingInfoModel otableRankingInfoModel0, OtableExploreItem otableExploreItem0, l l0, l l1, p p0, p p1, int v, int v1) {
        this.b = 0;
        super();
        this.c = w0;
        this.d = z;
        this.g = otableRankingInfoModel0;
        this.h = otableExploreItem0;
        this.i = l0;
        this.j = l1;
        this.k = p0;
        this.l = p1;
        this.e = v;
        this.f = v1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                ((Integer)object1).intValue();
                d.OtableExploreContent(this.c, this.d, ((OtableRankingInfoModel)this.g), ((OtableExploreItem)this.h), ((l)this.i), ((l)this.j), ((p)this.k), ((p)this.l), ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)), this.f);
                return L.INSTANCE;
            }
            case 1: {
                ((Integer)object1).intValue();
                e.CafeAsyncImage(this.c, this.g, ((Integer)this.h), ((String)this.i), this.d, ((B)this.j), ((r)this.k), ((w1)this.l), null, ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)), this.f);
                return L.INSTANCE;
            }
            case 2: {
                ((Integer)object1).intValue();
                net.daum.android.cafe.v5.presentation.screen.composable.common.w.CafeBottomTextButton(((X0)this.g), this.c, ((String)this.h), this.d, ((n)this.i), ((O0)this.j), ((k0)this.k), ((a)this.l), ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)), this.f);
                return L.INSTANCE;
            }
            default: {
                ((Integer)object1).intValue();
                net.daum.android.cafe.v5.presentation.screen.composable.common.w.CafeBottomTabBarButton(((X0)this.g), this.c, this.d, ((n)this.h), ((O0)this.i), ((k0)this.j), ((a)this.k), ((q)this.l), ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)), this.f);
                return L.INSTANCE;
            }
        }
    }
}

