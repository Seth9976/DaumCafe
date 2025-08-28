package cd;

import U7.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.OcafeMainNavigationBarKt;
import net.daum.android.cafe.v5.presentation.screen.view.t;

public final class p implements U7.p {
    public final t b;
    public final boolean c;
    public final boolean d;
    public final float e;
    public final l f;

    public p(t t0, boolean z, boolean z1, float f, l l0) {
        super();
        this.b = t0;
        this.c = z;
        this.d = z1;
        this.e = f;
        this.f = l0;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        OcafeMainNavigationBarKt.OcafeMainNavigationBar(this.b, this.c, this.d, false, this.e, this.f, ((o)object0), 0, 8);
        return L.INSTANCE;
    }
}

