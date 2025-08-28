package be;

import java.util.logging.Level;
import kotlin.jvm.internal.A;

public final class j implements Runnable {
    public final k b;

    public j(k k0) {
        super();
        this.b = k0;
    }

    @Override
    public void run() {
        long v;
        a a0;
        while(true) {
            k k0 = this.b;
            __monitor_enter(k0);
            try {
                a0 = k0.awaitTaskToRun();
            }
            catch(Throwable throwable0) {
                __monitor_exit(k0);
                throw throwable0;
            }
            __monitor_exit(k0);
            if(a0 == null) {
                return;
            }
            f f0 = a0.getQueue$okhttp();
            A.checkNotNull(f0);
            k k1 = this.b;
            boolean z = k.Companion.getLogger().isLoggable(Level.FINE);
            if(z) {
                v = ((i)f0.getTaskRunner$okhttp().getBackend()).nanoTime();
                b.access$log(a0, f0, "starting");
            }
            else {
                v = -1L;
            }
            try {
                k.access$runTask(k1, a0);
                if(!z) {
                    continue;
                }
            }
            catch(Throwable throwable1) {
                try {
                    ((i)k1.getBackend()).execute(this);
                    throw throwable1;
                }
                catch(Throwable throwable2) {
                    if(z) {
                        b.access$log(a0, f0, "failed a run in " + b.formatDuration(((i)f0.getTaskRunner$okhttp().getBackend()).nanoTime() - v));
                    }
                    throw throwable2;
                }
            }
            b.access$log(a0, f0, "finished run in " + b.formatDuration(((i)f0.getTaskRunner$okhttp().getBackend()).nanoTime() - v));
        }
    }
}

