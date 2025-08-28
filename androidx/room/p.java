package androidx.room;

import U7.a;
import kotlin.L;

public final class P implements a {
    public final int b;
    public final Runnable c;

    public P(Runnable runnable0, int v) {
        this.b = v;
        this.c = runnable0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                this.c.run();
                return L.INSTANCE;
            }
            case 1: {
                this.c.run();
                return L.INSTANCE;
            }
            default: {
                Runnable runnable0 = this.c;
                if(runnable0 != null) {
                    runnable0.run();
                }
                return L.INSTANCE;
            }
        }
    }
}

