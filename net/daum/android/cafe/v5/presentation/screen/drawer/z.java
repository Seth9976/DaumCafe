package net.daum.android.cafe.v5.presentation.screen.drawer;

import U7.a;
import U7.l;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;

public final class z implements a {
    public final int b;
    public final OcafeProfile c;
    public final l d;

    public z(OcafeProfile ocafeProfile0, l l0, int v) {
        this.b = v;
        this.c = ocafeProfile0;
        this.d = l0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            OcafeProfile ocafeProfile0 = this.c;
            if(ocafeProfile0 != null) {
                e e0 = new e(ocafeProfile0);
                this.d.invoke(e0);
            }
            return L.INSTANCE;
        }
        OcafeProfile ocafeProfile1 = this.c;
        if(ocafeProfile1 != null) {
            i i0 = new i(ocafeProfile1);
            this.d.invoke(i0);
        }
        return L.INSTANCE;
    }
}

