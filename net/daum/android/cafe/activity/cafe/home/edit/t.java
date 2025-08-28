package net.daum.android.cafe.activity.cafe.home.edit;

import U7.a;
import kotlin.L;

public final class t implements a {
    public final int b;
    public final EditCafeHomeViewModel c;

    public t(EditCafeHomeViewModel editCafeHomeViewModel0, int v) {
        this.b = v;
        this.c = editCafeHomeViewModel0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            this.c.s.setValue(m.INSTANCE);
            return L.INSTANCE;
        }
        this.c.s.setValue(n.INSTANCE);
        return L.INSTANCE;
    }
}

