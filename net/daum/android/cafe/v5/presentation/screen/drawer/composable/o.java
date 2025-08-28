package net.daum.android.cafe.v5.presentation.screen.drawer.composable;

import U7.a;
import U7.p;
import androidx.compose.ui.w;
import kotlin.L;

public final class o implements p {
    public final w b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final a g;
    public final int h;
    public final int i;

    public o(w w0, String s, boolean z, boolean z1, boolean z2, a a0, int v, int v1) {
        super();
        this.b = w0;
        this.c = s;
        this.d = z;
        this.e = z1;
        this.f = z2;
        this.g = a0;
        this.h = v;
        this.i = v1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        ((Integer)object1).intValue();
        net.daum.android.cafe.v5.presentation.screen.drawer.composable.p.SideMenuSectionItem(this.b, this.c, this.d, this.e, this.f, this.g, ((androidx.compose.runtime.o)object0), (this.h | 1) & -920350135 | ((0x24924924 & (this.h | 1)) >> 1 | 306783378 & (this.h | 1)) | (306783378 & (this.h | 1)) << 1 & (0x24924924 & (this.h | 1)), this.i);
        return L.INSTANCE;
    }
}

