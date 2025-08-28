package n4;

import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public final class d extends Thread {
    public final WeakReference b;
    public final long c;
    public final CountDownLatch d;
    public boolean e;

    public d(b b0, long v) {
        super();
        this.b = new WeakReference(b0);
        this.c = v;
        this.d = new CountDownLatch(1);
        this.e = false;
        this.start();
    }

    @Override
    public final void run() {
        WeakReference weakReference0;
        try {
            weakReference0 = this.b;
            if(!this.d.await(this.c, TimeUnit.MILLISECONDS)) {
                b b0 = (b)weakReference0.get();
                if(b0 != null) {
                    b0.zza();
                    this.e = true;
                }
            }
        }
        catch(InterruptedException unused_ex) {
            b b1 = (b)weakReference0.get();
            if(b1 != null) {
                b1.zza();
                this.e = true;
            }
        }
    }
}

