package hd;

import U7.a;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.O0;
import androidx.compose.runtime.o;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.f0;

public final class d implements p {
    public final int b;
    public final w c;
    public final O0 d;
    public final long e;
    public final long f;
    public final int g;
    public final int h;
    public final Object i;
    public final Object j;

    public d(w w0, long v, long v1, O0 o00, a a0, q q0, int v2, int v3) {
        this.b = 0;
        super();
        this.c = w0;
        this.e = v;
        this.f = v1;
        this.d = o00;
        this.i = a0;
        this.j = q0;
        this.g = v2;
        this.h = v3;
    }

    public d(w w0, String s, O0 o00, k0 k00, long v, long v1, int v2, int v3) {
        this.b = 1;
        super();
        this.c = w0;
        this.i = s;
        this.d = o00;
        this.j = k00;
        this.e = v;
        this.f = v1;
        this.g = v2;
        this.h = v3;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if(this.b != 0) {
            ((Integer)object1).getClass();
            f0.a(this.c, ((String)this.i), this.d, ((k0)this.j), this.e, this.f, ((o)object0), (this.g | 1) & -920350135 | ((0x24924924 & (this.g | 1)) >> 1 | 306783378 & (this.g | 1)) | (306783378 & (this.g | 1)) << 1 & (0x24924924 & (this.g | 1)), this.h);
            return L.INSTANCE;
        }
        ((Integer)object1).intValue();
        e.OcafeShotListItem-qi6gXK8(this.c, this.e, this.f, this.d, ((a)this.i), ((q)this.j), ((o)object0), (this.g | 1) & -920350135 | ((0x24924924 & (this.g | 1)) >> 1 | 306783378 & (this.g | 1)) | (306783378 & (this.g | 1)) << 1 & (0x24924924 & (this.g | 1)), this.h);
        return L.INSTANCE;
    }
}

