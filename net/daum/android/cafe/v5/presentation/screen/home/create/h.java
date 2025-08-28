package net.daum.android.cafe.v5.presentation.screen.home.create;

import U7.a;
import U7.p;
import androidx.compose.runtime.o;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.profileguide.d;

public final class h implements p {
    public final int b;
    public final a c;
    public final a d;
    public final a e;
    public final int f;

    public h(a a0, int v, int v1, a a1, a a2) {
        this.b = v1;
        this.c = a0;
        this.d = a1;
        this.e = a2;
        this.f = v;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        ((Integer)object1).intValue();
        if(this.b != 0) {
            d.OcafeProfileGuideScreen(this.c, this.d, this.e, ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)));
            return L.INSTANCE;
        }
        l.CreateGuideScreen(this.c, this.d, this.e, ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)));
        return L.INSTANCE;
    }
}

