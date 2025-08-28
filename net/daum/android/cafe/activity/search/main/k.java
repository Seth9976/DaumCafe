package net.daum.android.cafe.activity.search.main;

import U7.p;
import androidx.compose.runtime.o;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.composable.e;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables.composable.b;

public final class k implements p {
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public k(int v, int v1, int v2, int v3) {
        this.b = v3;
        this.c = v;
        this.d = v1;
        this.e = v2;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        ((Integer)object1).intValue();
        switch(this.b) {
            case 0: {
                l.b(this.c, this.d, ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)));
                return L.INSTANCE;
            }
            case 1: {
                net.daum.android.cafe.appwidget.trend.k.d(this.c, this.d, ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)));
                return L.INSTANCE;
            }
            case 2: {
                e.a(this.c, this.d, ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)));
                return L.INSTANCE;
            }
            default: {
                b.a(this.c, this.d, ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)));
                return L.INSTANCE;
            }
        }
    }
}

