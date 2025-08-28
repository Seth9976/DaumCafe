package N4;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public final class q implements r {
    public final CountDownLatch b;

    public q() {
        super();
        this.b = new CountDownLatch(1);
    }

    @Override  // N4.r
    public final void onCanceled() {
        this.b.countDown();
    }

    @Override  // N4.r
    public final void onFailure(Exception exception0) {
        this.b.countDown();
    }

    @Override  // N4.r
    public final void onSuccess(Object object0) {
        this.b.countDown();
    }

    public final void zza() {
        this.b.await();
    }

    public final boolean zzb(long v, TimeUnit timeUnit0) {
        return this.b.await(v, timeUnit0);
    }
}

