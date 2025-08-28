package net.daum.android.cafe.v5.presentation.screen.composable.common;

import U7.a;
import U7.p;
import U7.q;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.h;
import net.daum.android.cafe.v5.presentation.screen.home.create.l;

public final class r0 implements p {
    public final int b;
    public final long c;
    public final int d;
    public final long e;
    public final int f;
    public final Object g;
    public final Object h;
    public final h i;

    public r0(long v, int v1, String s, long v2, String s1, a a0, int v3) {
        this.b = 1;
        super();
        this.c = v;
        this.d = v1;
        this.g = s;
        this.e = v2;
        this.h = s1;
        this.i = a0;
        this.f = v3;
    }

    public r0(w w0, long v, long v1, p p0, q q0, int v2, int v3) {
        this.b = 0;
        super();
        this.g = w0;
        this.c = v;
        this.e = v1;
        this.h = p0;
        this.i = q0;
        this.d = v2;
        this.f = v3;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if(this.b != 0) {
            ((Integer)object1).intValue();
            l.a(this.c, this.d, ((String)this.g), this.e, ((String)this.h), ((a)this.i), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)));
            return L.INSTANCE;
        }
        ((Integer)object1).intValue();
        t0.CafeScaffold-DTcfvLk(((w)this.g), this.c, this.e, ((p)this.h), ((q)this.i), ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)), this.f);
        return L.INSTANCE;
    }
}

