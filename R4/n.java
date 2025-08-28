package r4;

public final class n implements Runnable {
    public final r zza;

    public n(r r0) {
        super();
        this.zza = r0;
    }

    @Override
    public final void run() {
        r r0 = this.zza;
        __monitor_enter(r0);
        try {
            if(r0.b == 1) {
                r0.a(1, "Timed out while binding");
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(r0);
            throw throwable0;
        }
        __monitor_exit(r0);
    }
}

