package androidx.activity;

import kotlin.jvm.internal.A;

public final class o implements Runnable {
    public final int b;
    public final Object c;

    public o(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override
    public final void run() {
        switch(this.b) {
            case 0: {
                p p0 = (p)this.c;
                A.checkNotNullParameter(p0, "this$0");
                Runnable runnable0 = p0.c;
                if(runnable0 != null) {
                    A.checkNotNull(runnable0);
                    runnable0.run();
                    p0.c = null;
                }
                return;
            }
            case 1: {
                t.a(((t)this.c));
                return;
            }
            default: {
                B b0 = (B)this.c;
                A.checkNotNullParameter(b0, "this$0");
                Object object0 = b0.c;
                __monitor_enter(object0);
                try {
                    b0.e = false;
                    if(b0.d == 0 && !b0.f) {
                        b0.b.invoke();
                        b0.fullyDrawnReported();
                    }
                }
                catch(Throwable throwable0) {
                    __monitor_exit(object0);
                    throw throwable0;
                }
                __monitor_exit(object0);
            }
        }
    }
}

