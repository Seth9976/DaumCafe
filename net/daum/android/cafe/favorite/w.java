package net.daum.android.cafe.favorite;

import A7.g;
import U7.l;
import net.daum.android.cafe.model.RequestResult;

public final class w implements g {
    public final int b;
    public final l c;

    public w(l l0, int v) {
        this.b = v;
        this.c = l0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        switch(this.b) {
            case 0: {
                this.c.invoke(((RequestResult)object0));
                return;
            }
            case 1: {
                this.c.invoke(((Throwable)object0));
                return;
            }
            case 2: {
                this.c.invoke(((RequestResult)object0));
                return;
            }
            case 3: {
                this.c.invoke(((Throwable)object0));
                return;
            }
            case 4: {
                this.c.invoke(((RequestResult)object0));
                return;
            }
            default: {
                this.c.invoke(((Throwable)object0));
            }
        }
    }
}

