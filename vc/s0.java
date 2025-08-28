package Vc;

import U7.a;
import U7.p;
import androidx.compose.runtime.o;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.screen.composable.common.E0;

public final class s0 implements p {
    public final int b;
    public final boolean c;
    public final boolean d;
    public final a e;
    public final int f;

    public s0(boolean z, boolean z1, a a0, int v, int v1) {
        this.b = v1;
        this.c = z;
        this.d = z1;
        this.e = a0;
        this.f = v;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        ((Integer)object1).intValue();
        if(this.b != 0) {
            E0.CafeSubTabBarQuickButton(this.c, this.d, this.e, ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)));
            return L.INSTANCE;
        }
        z0.HomeTopLoggedOut(this.c, this.d, this.e, ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)));
        return L.INSTANCE;
    }
}

