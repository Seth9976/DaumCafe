package net.daum.android.cafe.v5.presentation.screen.view;

import U7.p;
import androidx.compose.runtime.o;

public final class l implements p {
    public final int b;
    public final OcafeInputTextLayoutComposeView c;

    public l(OcafeInputTextLayoutComposeView ocafeInputTextLayoutComposeView0, int v) {
        this.b = v;
        this.c = ocafeInputTextLayoutComposeView0;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        int v = (int)(((Integer)object1));
        switch(this.b) {
            case 0: {
                return OcafeInputTextLayoutComposeView.e(this.c, ((o)object0), v);
            }
            case 1: {
                return OcafeInputTextLayoutComposeView.g(this.c, ((o)object0), v);
            }
            default: {
                return OcafeInputTextLayoutComposeView.d(this.c, ((o)object0), v);
            }
        }
    }
}

