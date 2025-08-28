package androidx.fragment.app;

import android.content.res.Configuration;
import androidx.core.util.a;
import s0.C;
import s0.p1;

public final class d0 implements a {
    public final int b;
    public final A0 c;

    public d0(A0 a00, int v) {
        this.b = v;
        this.c = a00;
        super();
    }

    @Override  // androidx.core.util.a
    public final void accept(Object object0) {
        switch(this.b) {
            case 0: {
                A0 a01 = this.c;
                if(a01.I()) {
                    a01.i(false, ((Configuration)object0));
                }
                return;
            }
            case 1: {
                A0 a02 = this.c;
                if(a02.I() && ((int)(((Integer)object0))) == 80) {
                    a02.m(false);
                }
                return;
            }
            case 2: {
                A0 a03 = this.c;
                if(a03.I()) {
                    a03.n(((C)object0).isInMultiWindowMode(), false);
                }
                return;
            }
            default: {
                A0 a00 = this.c;
                if(a00.I()) {
                    a00.s(((p1)object0).isInPictureInPictureMode(), false);
                }
            }
        }
    }
}

