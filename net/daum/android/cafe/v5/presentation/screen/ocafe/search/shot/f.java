package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot;

import U7.a;
import hd.i;
import kotlin.L;

public final class f implements a {
    public final int b;
    public final Object c;

    public f(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        Object object0 = this.c;
        switch(this.b) {
            case 0: {
                return Boolean.valueOf(!((i)object0).getHasFocus());
            }
            case 1: {
                ((i)object0).requestFocus();
                return L.INSTANCE;
            }
            default: {
                ((OcafeSearchShotFragment)object0).p().refresh();
                return L.INSTANCE;
            }
        }
    }
}

