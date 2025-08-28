package net.daum.android.cafe.v5.presentation.base;

import Kd.d;
import U7.a;

public final class k implements a {
    public final int b;
    public final Object c;

    public k(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                k k0 = new k(((CafeNewBaseAppCompatActivity)this.c), 1);
                return new CommonViewModelEventCollector(((CafeNewBaseAppCompatActivity)this.c), k0);
            }
            case 1: {
                return (CafeNewBaseAppCompatActivity)this.c;
            }
            default: {
                return new d(((CommonViewModelEventCollector)this.c).a);
            }
        }
    }
}

