package okio;

import java.util.concurrent.locks.ReentrantLock;

public final class d extends Thread {
    public d() {
        super("Okio Watchdog");
        this.setDaemon(true);
    }

    @Override
    public void run() {
        g g0;
        ReentrantLock reentrantLock0;
        while(true) {
            try {
            label_0:
                reentrantLock0 = g.Companion.getLock();
                reentrantLock0.lock();
            }
            catch(InterruptedException unused_ex) {
                goto label_0;
            }
            try {
                g0 = g.Companion.awaitTimeout$okio();
                if(g0 != g.k) {
                    goto label_4;
                }
                break;
            }
            catch(Throwable throwable0) {
                goto label_11;
            }
            try {
            label_4:
                reentrantLock0.unlock();
                if(g0 == null) {
                    goto label_0;
                }
                g0.b();
            }
            catch(InterruptedException unused_ex) {
            }
        }
        try {
            g.k = null;
            goto label_13;
        }
        catch(Throwable throwable0) {
            try {
            label_11:
                reentrantLock0.unlock();
                throw throwable0;
            label_13:
                reentrantLock0.unlock();
            }
            catch(InterruptedException unused_ex) {
                goto label_0;
            }
        }
    }
}

