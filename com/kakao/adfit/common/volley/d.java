package com.kakao.adfit.common.volley;

import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import com.kakao.adfit.p.c;
import com.kakao.adfit.p.f;
import java.util.concurrent.BlockingQueue;

public class d extends Thread {
    private final BlockingQueue a;
    private final c b;
    private final a c;
    private final f d;
    private volatile boolean e;

    public d(BlockingQueue blockingQueue0, c c0, a a0, f f0) {
        super();
        this.e = false;
        this.a = blockingQueue0;
        this.b = c0;
        this.c = a0;
        this.d = f0;
    }

    private void a() {
        this.b(((e)this.a.take()));
    }

    private void a(e e0) {
        TrafficStats.setThreadStatsTag(e0.p());
    }

    private void a(e e0, VolleyError volleyError0) {
        this.d.a(e0, volleyError0);
    }

    public void b() {
        this.e = true;
        this.interrupt();
    }

    public void b(e e0) {
        long v = SystemClock.elapsedRealtime();
        e0.a(3);
        try {
            e0.a("network-queue-take");
            if(!e0.s()) {
                this.a(e0);
                com.kakao.adfit.p.d d0 = this.b.a(e0);
                e0.a("network-http-complete");
                if(!d0.e || !e0.r()) {
                    g g0 = e0.a(d0);
                    e0.a("network-parse-complete");
                    if(e0.v() && g0.b != null) {
                        String s = e0.e();
                        this.c.a(s, g0.b);
                        e0.a("network-cache-written");
                    }
                    e0.t();
                    this.d.a(e0, g0);
                    e0.a(g0);
                    goto label_36;
                }
                e0.c("not-modified");
                e0.u();
                goto label_20;
            }
            goto label_22;
        }
        catch(VolleyError volleyError0) {
            goto label_26;
        }
        catch(Exception exception0) {
            goto label_31;
        }
        catch(Throwable throwable0) {
            e0.a(4);
            throw throwable0;
        }
    label_20:
        e0.a(4);
        return;
        try {
            try {
            label_22:
                e0.c("network-discard-cancelled");
                e0.u();
                goto label_41;
            }
            catch(VolleyError volleyError0) {
            label_26:
                volleyError0.a(SystemClock.elapsedRealtime() - v);
                this.a(e0, volleyError0);
                e0.u();
            }
            catch(Exception exception0) {
            label_31:
                h.a(exception0, "Unhandled exception %s", new Object[]{exception0.toString()});
                VolleyError volleyError1 = new VolleyError(exception0);
                volleyError1.a(SystemClock.elapsedRealtime() - v);
                this.d.a(e0, volleyError1);
                e0.u();
            }
        }
        catch(Throwable throwable0) {
            e0.a(4);
            throw throwable0;
        }
    label_36:
        e0.a(4);
        return;
    label_41:
        e0.a(4);
    }

    @Override
    public void run() {
        Process.setThreadPriority(10);
        while(true) {
            try {
            label_1:
                this.a();
                goto label_1;
            }
            catch(InterruptedException unused_ex) {
            }
            if(this.e) {
                break;
            }
            h.c("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
        }
        Thread.currentThread().interrupt();
    }
}

