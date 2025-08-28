package W1;

public final class x implements Runnable {
    public final y b;
    public final Runnable c;

    public x(y y0, Runnable runnable0) {
        super();
        this.b = y0;
        this.c = runnable0;
    }

    @Override
    public void run() {
        try {
            this.c.run();
        }
        catch(Throwable throwable0) {
            Object object0 = this.b.e;
            __monitor_enter(object0);
            try {
                this.b.a();
            }
            catch(Throwable throwable1) {
                __monitor_exit(object0);
                throw throwable1;
            }
            __monitor_exit(object0);
            throw throwable0;
        }
        Object object1 = this.b.e;
        __monitor_enter(object1);
        try {
            this.b.a();
        }
        catch(Throwable throwable2) {
            __monitor_exit(object1);
            throw throwable2;
        }
        __monitor_exit(object1);
    }
}

