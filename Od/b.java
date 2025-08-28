package od;

import U7.l;
import U7.p;
import androidx.compose.runtime.o;
import kotlin.L;
import net.daum.android.cafe.v5.domain.feature.d;

public final class b implements p {
    public final boolean b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final d f;
    public final l g;
    public final int h;
    public final int i;

    public b(boolean z, int v, boolean z1, boolean z2, d d0, l l0, int v1, int v2) {
        super();
        this.b = z;
        this.c = v;
        this.d = z1;
        this.e = z2;
        this.f = d0;
        this.g = l0;
        this.h = v1;
        this.i = v2;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        ((Integer)object1).intValue();
        c.OtablePostBottomTabBar(this.b, this.c, this.d, this.e, this.f, this.g, ((o)object0), (this.h | 1) & -920350135 | ((0x24924924 & (this.h | 1)) >> 1 | 306783378 & (this.h | 1)) | (306783378 & (this.h | 1)) << 1 & (0x24924924 & (this.h | 1)), this.i);
        return L.INSTANCE;
    }
}

