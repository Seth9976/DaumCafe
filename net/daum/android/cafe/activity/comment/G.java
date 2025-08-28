package net.daum.android.cafe.activity.comment;

import U7.l;

public final class g implements A7.g {
    public final int b;
    public final l c;

    public g(l l0, int v) {
        this.b = v;
        this.c = l0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        l l0 = this.c;
        switch(this.b) {
            case 0: {
                ((f)l0).invoke(object0);
                return;
            }
            case 1: {
                ((t)l0).invoke(object0);
                return;
            }
            case 2: {
                ((e)l0).invoke(object0);
                return;
            }
            case 3: {
                ((m0)l0).invoke(object0);
                return;
            }
            default: {
                ((m0)l0).invoke(object0);
            }
        }
    }
}

