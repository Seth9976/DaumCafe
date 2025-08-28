package net.daum.android.cafe.v5.presentation.screen.composable.ocafe;

import U7.a;
import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import java.util.List;
import kotlin.L;
import wa.b;

public final class n implements p {
    public final int b;
    public final boolean c;
    public final int d;
    public final int e;
    public final Object f;
    public final Object g;

    public n(w w0, List list0, int v, boolean z, int v1) {
        this.b = 0;
        super();
        this.f = w0;
        this.g = list0;
        this.d = v;
        this.c = z;
        this.e = v1;
    }

    public n(boolean z, a a0, a a1, int v, int v1) {
        this.b = 1;
        super();
        this.c = z;
        this.f = a0;
        this.g = a1;
        this.d = v;
        this.e = v1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if(this.b != 0) {
            ((Integer)object1).intValue();
            b.MyHomeNavigationBar(this.c, ((a)this.f), ((a)this.g), ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)), this.e);
            return L.INSTANCE;
        }
        ((Integer)object1).getClass();
        net.daum.android.cafe.v5.presentation.screen.composable.ocafe.p.a(((w)this.f), ((List)this.g), this.d, this.c, ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)));
        return L.INSTANCE;
    }
}

