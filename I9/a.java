package i9;

import A7.g;

public final class a implements g {
    public final int b;
    public final g c;

    public a(g g0, int v) {
        this.b = v;
        this.c = g0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        switch(this.b) {
            case 0: {
                this.c.accept(((Throwable)object0));
                return;
            }
            case 1: {
                this.c.accept(((Throwable)object0));
                return;
            }
            case 2: {
                this.c.accept(((Throwable)object0));
                return;
            }
            default: {
                this.c.accept(((Throwable)object0));
            }
        }
    }
}

