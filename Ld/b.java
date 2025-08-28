package ld;

import U7.p;
import androidx.compose.runtime.o;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.model.LatestPostItem.AdItem.Ad;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.a;

public final class b implements p {
    public final int b;
    public final Ad c;
    public final int d;

    public b(Ad latestPostItem$AdItem$Ad0, int v, int v1) {
        this.b = v1;
        this.c = latestPostItem$AdItem$Ad0;
        this.d = v;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        ((Integer)object1).intValue();
        if(this.b != 0) {
            a.AdNativeLayout(this.c, ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
            return L.INSTANCE;
        }
        c.a(this.c, ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
        return L.INSTANCE;
    }
}

