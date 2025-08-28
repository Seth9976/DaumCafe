package net.daum.android.cafe;

import dagger.internal.e;
import net.daum.android.cafe.activity.cafe.articlelist.read.ReadStateManager;

public final class r implements e {
    public final s a;
    public final int b;

    public r(s s0, int v) {
        super();
        this.a = s0;
        this.b = v;
    }

    @Override  // dagger.internal.e
    public Object get() {
        int v = this.b;
        switch(v) {
            case 0: {
                return new ReadStateManager(this.a.a);
            }
            case 1: {
                return new q(this);
            }
            default: {
                throw new AssertionError(v);
            }
        }
    }
}

