package N4;

import java.util.concurrent.Executor;

public final class z implements I {
    public final Executor b;
    public final Object c;
    public d d;

    public z(Executor executor0, d d0) {
        super();
        this.c = new Object();
        this.b = executor0;
        this.d = d0;
    }

    @Override  // N4.I
    public final void zzc() {
        __monitor_enter(this.c);
        this.d = null;
        __monitor_exit(this.c);
    }

    @Override  // N4.I
    public final void zzd(j j0) {
        if(j0.isCanceled()) {
            Object object0 = this.c;
            __monitor_enter(object0);
            if(this.d == null) {
                __monitor_exit(object0);
                return;
            }
            __monitor_exit(object0);
            y y0 = new y(this);
            this.b.execute(y0);
        }
    }
}

