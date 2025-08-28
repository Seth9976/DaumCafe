package net.daum.android.cafe.v5.presentation.screen.otable;

import U7.a;
import kotlin.L;

public final class m implements a {
    public final int b;
    public final OtableActivity c;

    public m(OtableActivity otableActivity0, int v) {
        this.b = v;
        this.c = otableActivity0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        OtableActivity otableActivity0 = this.c;
        switch(this.b) {
            case 0: {
                otableActivity0.finish();
                return L.INSTANCE;
            }
            case 1: {
                otableActivity0.finish();
                return L.INSTANCE;
            }
            default: {
                otableActivity0.h();
                return L.INSTANCE;
            }
        }
    }
}

