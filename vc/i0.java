package Vc;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.runtime.o;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.OcafeMainNavigationBarKt;

public final class i0 implements p {
    public final int b;
    public final boolean c;
    public final a d;
    public final l e;
    public final int f;

    public i0(boolean z, a a0, l l0, int v, int v1) {
        this.b = v1;
        this.c = z;
        this.d = a0;
        this.e = l0;
        this.f = v;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        ((Integer)object1).intValue();
        if(this.b != 0) {
            OcafeMainNavigationBarKt.OcafeMainDropdownMenu(this.c, this.d, this.e, ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)));
            return L.INSTANCE;
        }
        o0.HomeDebugDropdownMenu(this.c, this.d, this.e, ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)));
        return L.INSTANCE;
    }
}

