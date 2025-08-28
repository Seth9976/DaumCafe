package Wc;

import U7.a;
import U7.p;
import androidx.compose.runtime.o;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.u;

public final class b implements p {
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final Object f;

    public b(int v, int v1, a a0, int v2) {
        this.b = 1;
        super();
        this.c = v;
        this.d = v1;
        this.f = a0;
        this.e = v2;
    }

    public b(String s, int v, int v1, int v2) {
        this.b = 0;
        super();
        this.f = s;
        this.c = v;
        this.d = v1;
        this.e = v2;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        ((Integer)object1).intValue();
        if(this.b != 0) {
            u.c(this.c, this.d, ((a)this.f), ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)));
            return L.INSTANCE;
        }
        e.HomeArticleThumbnailImage(((String)this.f), this.c, ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)), this.e);
        return L.INSTANCE;
    }
}

