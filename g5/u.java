package G5;

import c6.a;
import c6.b;
import c6.c;

public final class u implements b, c {
    public a a;
    public volatile c b;
    public static final A3.b c;
    public static final k d;

    static {
        u.c = new A3.b(19);
        u.d = new k(1);
    }

    public u(A3.b b0, c c0) {
        super();
        this.a = b0;
        this.b = c0;
    }

    @Override  // c6.c
    public Object get() {
        return this.b.get();
    }

    @Override  // c6.b
    public void whenAvailable(a a0) {
        c c2;
        c c1;
        c c0 = this.b;
        k k0 = u.d;
        if(c0 != k0) {
            a0.handle(c0);
            return;
        }
        __monitor_enter(this);
        try {
            c1 = this.b;
            if(c1 == k0) {
                this.a = new t(0, this.a, a0);
                c2 = null;
            }
            else {
                c2 = c1;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        if(c2 != null) {
            a0.handle(c1);
        }
    }
}

