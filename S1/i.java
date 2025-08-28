package S1;

import W1.G;
import X1.d;
import android.content.Intent;
import android.os.PowerManager.WakeLock;
import androidx.work.z;
import java.util.ArrayList;
import java.util.concurrent.Executor;

public final class i implements Runnable {
    public final m b;

    public i(m m0) {
        super();
        this.b = m0;
    }

    @Override
    public void run() {
        l l0;
        Executor executor0;
        ArrayList arrayList0 = this.b.h;
        __monitor_enter(arrayList0);
        try {
            this.b.i = (Intent)this.b.h.get(0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(arrayList0);
            throw throwable0;
        }
        __monitor_exit(arrayList0);
        Intent intent0 = this.b.i;
        if(intent0 != null) {
            String s = intent0.getAction();
            int v = this.b.i.getIntExtra("KEY_START_ID", 0);
            z z0 = z.get();
            String s1 = m.l;
            z0.debug(s1, "Processing command " + this.b.i + ", " + v);
            PowerManager.WakeLock powerManager$WakeLock0 = G.newWakeLock(this.b.b, s + " (" + v + ")");
            try {
                z.get().debug(s1, "Acquiring operation wake lock (" + s + ") " + powerManager$WakeLock0);
                powerManager$WakeLock0.acquire();
                this.b.g.a(v, this.b, this.b.i);
            }
            catch(Throwable throwable1) {
                try {
                    z.get().error(m.l, "Unexpected error in onHandleIntent", throwable1);
                }
                catch(Throwable throwable2) {
                    z.get().debug(m.l, "Releasing operation wake lock (" + s + ") " + powerManager$WakeLock0);
                    powerManager$WakeLock0.release();
                    ((d)this.b.c).getMainThreadExecutor().execute(new l(this.b));
                    throw throwable2;
                }
                z.get().debug(m.l, "Releasing operation wake lock (" + s + ") " + powerManager$WakeLock0);
                powerManager$WakeLock0.release();
                executor0 = ((d)this.b.c).getMainThreadExecutor();
                l0 = new l(this.b);
                executor0.execute(l0);
                return;
            }
            z.get().debug(s1, "Releasing operation wake lock (" + s + ") " + powerManager$WakeLock0);
            powerManager$WakeLock0.release();
            executor0 = ((d)this.b.c).getMainThreadExecutor();
            l0 = new l(this.b);
            executor0.execute(l0);
        }
    }
}

