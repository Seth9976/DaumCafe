package N4;

public final class y implements Runnable {
    public final z b;

    public y(z z0) {
        super();
        this.b = z0;
    }

    @Override
    public final void run() {
        Object object0 = this.b.c;
        __monitor_enter(object0);
        try {
            d d0 = this.b.d;
            if(d0 != null) {
                d0.onCanceled();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }
}

