package hd;

import U7.a;
import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import kotlin.L;

public final class l implements p {
    public final int b;
    public final w c;
    public final i d;
    public final U7.l e;
    public final U7.l f;
    public final U7.l g;
    public final a h;
    public final int i;
    public final int j;

    public l(w w0, i i0, U7.l l0, U7.l l1, U7.l l2, a a0, int v, int v1, int v2) {
        this.b = v2;
        this.c = w0;
        this.d = i0;
        this.e = l0;
        this.f = l1;
        this.g = l2;
        this.h = a0;
        this.i = v;
        this.j = v1;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if(this.b != 0) {
            ((Integer)object1).intValue();
            m.SearchShotQueryTextScreen(this.c, this.d, this.e, this.f, this.g, this.h, ((o)object0), (this.i | 1) & -920350135 | ((0x24924924 & (this.i | 1)) >> 1 | 306783378 & (this.i | 1)) | (306783378 & (this.i | 1)) << 1 & (0x24924924 & (this.i | 1)), this.j);
            return L.INSTANCE;
        }
        ((Integer)object1).intValue();
        m.SearchShotQueryTextField(this.c, this.d, this.e, this.f, this.g, this.h, ((o)object0), (this.i | 1) & -920350135 | ((0x24924924 & (this.i | 1)) >> 1 | 306783378 & (this.i | 1)) | (306783378 & (this.i | 1)) << 1 & (0x24924924 & (this.i | 1)), this.j);
        return L.INSTANCE;
    }
}

