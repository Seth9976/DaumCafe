package Ca;

import U7.a;
import U7.p;
import Vc.z0;
import androidx.compose.runtime.o;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.model.home.HomeTopItem;

public final class g implements p {
    public final int b;
    public final boolean c;
    public final boolean d;
    public final a e;
    public final int f;
    public final Object g;

    public g(HomeTopItem homeTopItem0, boolean z, boolean z1, a a0, int v) {
        this.b = 1;
        super();
        this.g = homeTopItem0;
        this.c = z;
        this.d = z1;
        this.e = a0;
        this.f = v;
    }

    public g(boolean z, boolean z1, a a0, a a1, int v) {
        this.b = 0;
        super();
        this.c = z;
        this.d = z1;
        this.e = a0;
        this.g = a1;
        this.f = v;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if(this.b != 0) {
            ((Integer)object1).intValue();
            z0.HomeTopContent(((HomeTopItem)this.g), this.c, this.d, this.e, ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)));
            return L.INSTANCE;
        }
        ((Integer)object1).intValue();
        h.a(this.c, this.d, this.e, ((a)this.g), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)));
        return L.INSTANCE;
    }
}

