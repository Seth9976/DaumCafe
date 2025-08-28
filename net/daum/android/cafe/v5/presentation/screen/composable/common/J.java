package net.daum.android.cafe.v5.presentation.screen.composable.common;

import U7.a;
import U7.p;
import androidx.compose.runtime.o;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.Q;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.n0;

public final class j implements p {
    public final int b;
    public final String c;
    public final a d;
    public final int e;

    public j(int v, String s, a a0, int v1) {
        this.b = v1;
        this.c = s;
        this.d = a0;
        this.e = v;
        super();
    }

    public j(a a0, String s, int v) {
        this.b = 0;
        super();
        this.d = a0;
        this.c = s;
        this.e = v;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        ((Integer)object1).intValue();
        switch(this.b) {
            case 0: {
                m.CafeBottomSheetTopBar(this.d, this.c, ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)));
                return L.INSTANCE;
            }
            case 1: {
                Q.b(this.d, this.c, ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)));
                return L.INSTANCE;
            }
            default: {
                n0.b(this.d, this.c, ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)));
                return L.INSTANCE;
            }
        }
    }
}

