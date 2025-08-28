package cd;

import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.material3.U2;
import androidx.compose.runtime.o;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.h;
import net.daum.android.cafe.v5.presentation.screen.composable.common.CafePullRefreshKt;
import net.daum.android.cafe.v5.presentation.screen.composable.common.F0;
import net.daum.android.cafe.v5.presentation.screen.composable.common.S0;
import net.daum.android.cafe.v5.presentation.screen.view.t;

public final class r implements p {
    public final int b;
    public final w c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final int g;
    public final Object h;
    public final Object i;
    public final h j;

    public r(w w0, U2 u20, boolean z, boolean z1, p p0, p p1, int v, int v1) {
        this.b = 3;
        super();
        this.c = w0;
        this.h = u20;
        this.d = z;
        this.e = z1;
        this.i = p0;
        this.j = p1;
        this.f = v;
        this.g = v1;
    }

    public r(w w0, Object object0, Object object1, boolean z, boolean z1, l l0, int v, int v1, int v2) {
        this.b = v2;
        this.c = w0;
        this.h = object0;
        this.i = object1;
        this.d = z;
        this.e = z1;
        this.j = l0;
        this.f = v;
        this.g = v1;
        super();
    }

    public r(w w0, boolean z, boolean z1, a a0, q q0, q q1, int v, int v1) {
        this.b = 1;
        super();
        this.c = w0;
        this.d = z;
        this.e = z1;
        this.h = a0;
        this.i = q0;
        this.j = q1;
        this.f = v;
        this.g = v1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                ((Integer)object1).intValue();
                u.OcafeMainTopBar(this.c, ((U2)this.h), ((t)this.i), this.d, this.e, ((l)this.j), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
            case 1: {
                ((Integer)object1).intValue();
                CafePullRefreshKt.CafePullRefreshContent(this.c, this.d, this.e, ((a)this.h), ((q)this.i), ((q)this.j), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
            case 2: {
                ((Integer)object1).intValue();
                F0.CafeSwitch(this.c, ((String)this.h), ((k0)this.i), this.d, this.e, ((l)this.j), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
            default: {
                ((Integer)object1).intValue();
                S0.CafeTopBar(this.c, ((U2)this.h), this.d, this.e, ((p)this.i), ((p)this.j), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
        }
    }
}

