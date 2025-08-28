package net.daum.android.cafe.v5.presentation.screen.drawer;

import androidx.compose.runtime.o;
import kotlin.L;

public final class p implements U7.p {
    public final int b;
    public final OcafeDrawerFragment c;
    public final int d;

    public p(OcafeDrawerFragment ocafeDrawerFragment0, int v, int v1) {
        this.b = v1;
        this.c = ocafeDrawerFragment0;
        this.d = v;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        OcafeDrawerFragment ocafeDrawerFragment0 = this.c;
        int v = this.d;
        ((Integer)object1).intValue();
        if(this.b != 0) {
            ocafeDrawerFragment0.o(((o)object0), (v | 1) & -920350135 | ((0x24924924 & (v | 1)) >> 1 | 306783378 & (v | 1)) | (306783378 & (v | 1)) << 1 & (0x24924924 & (v | 1)));
            return L.INSTANCE;
        }
        ocafeDrawerFragment0.ComposeView(((o)object0), (v | 1) & -920350135 | ((0x24924924 & (v | 1)) >> 1 | 306783378 & (v | 1)) | (306783378 & (v | 1)) << 1 & (0x24924924 & (v | 1)));
        return L.INSTANCE;
    }
}

