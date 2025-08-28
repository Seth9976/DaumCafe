package com.kakao.adfit.common.volley;

import android.os.Process;
import com.kakao.adfit.p.d;
import com.kakao.adfit.p.f;
import java.util.concurrent.BlockingQueue;

public class b extends Thread {
    private final BlockingQueue a;
    private final BlockingQueue b;
    private final a c;
    private final f d;
    private volatile boolean e;
    private final i f;
    private static final boolean g;

    static {
        b.g = h.b;
    }

    public b(BlockingQueue blockingQueue0, BlockingQueue blockingQueue1, a a0, f f0) {
        super();
        this.e = false;
        this.a = blockingQueue0;
        this.b = blockingQueue1;
        this.c = a0;
        this.d = f0;
        this.f = new i(this, blockingQueue1, f0);
    }

    private void a() {
        this.a(((e)this.a.take()));
    }

    public void a(e e0) {
        class com.kakao.adfit.common.volley.b.a implements Runnable {
            final e a;
            final b b;

            public com.kakao.adfit.common.volley.b.a(b b0, e e0) {
                this.b = b0;
                this.a = e0;
                super();
            }

            @Override
            public void run() {
                try {
                    this.b.b.put(this.a);
                }
                catch(InterruptedException unused_ex) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        com.kakao.adfit.common.volley.a.a a$a0;
        e0.a("cache-queue-take");
        e0.a(1);
        try {
            if(!e0.s()) {
                String s = e0.e();
                a$a0 = this.c.a(s);
                if(a$a0 != null) {
                    long v = System.currentTimeMillis();
                    if(!a$a0.a(v)) {
                        e0.a("cache-hit");
                        g g0 = e0.a(new d(a$a0.a, a$a0.g));
                        e0.a("cache-hit-parsed");
                        if(g0.a()) {
                            if(a$a0.b(v)) {
                                e0.a("cache-hit-refresh-needed");
                                e0.a(a$a0);
                                g0.d = true;
                                if(this.f.b(e0)) {
                                    this.d.a(e0, g0);
                                }
                                else {
                                    com.kakao.adfit.common.volley.b.a b$a0 = new com.kakao.adfit.common.volley.b.a(this, e0);
                                    this.d.a(e0, g0, b$a0);
                                }
                            }
                            else {
                                this.d.a(e0, g0);
                            }
                            goto label_23;
                        }
                        goto label_25;
                    }
                    goto label_33;
                }
                goto label_39;
            }
            goto label_44;
        }
        catch(Throwable throwable0) {
            e0.a(2);
            throw throwable0;
        }
    label_23:
        e0.a(2);
        return;
        try {
        label_25:
            e0.a("cache-parsing-failed");
            String s1 = e0.e();
            this.c.a(s1, true);
            e0.a(null);
            if(!this.f.b(e0)) {
                this.b.put(e0);
            }
        }
        catch(Throwable throwable0) {
            e0.a(2);
            throw throwable0;
        }
        e0.a(2);
        return;
        try {
        label_33:
            e0.a("cache-hit-expired");
            e0.a(a$a0);
            if(!this.f.b(e0)) {
                this.b.put(e0);
            }
        }
        catch(Throwable throwable0) {
            e0.a(2);
            throw throwable0;
        }
        e0.a(2);
        return;
        try {
        label_39:
            e0.a("cache-miss");
            if(!this.f.b(e0)) {
                this.b.put(e0);
            }
        }
        catch(Throwable throwable0) {
            e0.a(2);
            throw throwable0;
        }
        e0.a(2);
        return;
        try {
        label_44:
            e0.c("cache-discard-canceled");
        }
        catch(Throwable throwable0) {
            e0.a(2);
            throw throwable0;
        }
        e0.a(2);
    }

    public void b() {
        this.e = true;
        this.interrupt();
    }

    @Override
    public void run() {
        if(b.g) {
            h.d("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        this.c.a();
        while(true) {
            try {
            label_4:
                this.a();
                goto label_4;
            }
            catch(InterruptedException unused_ex) {
            }
            if(this.e) {
                break;
            }
            h.c("Ignoring spurious interrupt of CacheDispatcher thread; use quit() to terminate it", new Object[0]);
        }
        Thread.currentThread().interrupt();
    }
}

