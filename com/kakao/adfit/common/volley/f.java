package com.kakao.adfit.common.volley;

import android.os.Handler;
import android.os.Looper;
import com.kakao.adfit.p.c;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class f {
    private final AtomicInteger a;
    private final Set b;
    private final PriorityBlockingQueue c;
    private final PriorityBlockingQueue d;
    private final a e;
    private final c f;
    private final com.kakao.adfit.p.f g;
    private final d[] h;
    private b i;
    private final List j;

    public f(a a0, c c0) {
        this(a0, c0, 4);
    }

    public f(a a0, c c0, int v) {
        this(a0, c0, v, new com.kakao.adfit.common.volley.c(new Handler(Looper.getMainLooper())));
    }

    public f(a a0, c c0, int v, com.kakao.adfit.p.f f0) {
        super();
        this.a = new AtomicInteger();
        this.b = new HashSet();
        this.c = new PriorityBlockingQueue();
        this.d = new PriorityBlockingQueue();
        this.j = new ArrayList();
        this.e = a0;
        this.f = c0;
        this.h = new d[v];
        this.g = f0;
    }

    public int a() {
        return this.a.incrementAndGet();
    }

    public e a(e e0) {
        e0.a(this);
        Set set0 = this.b;
        __monitor_enter(set0);
        try {
            this.b.add(e0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(set0);
            throw throwable0;
        }
        __monitor_exit(set0);
        e0.b(this.a());
        e0.a("add-to-queue");
        this.a(e0, 0);
        this.b(e0);
        return e0;
    }

    public void a(e e0, int v) {
        List list0 = this.j;
        __monitor_enter(list0);
        try {
            Iterator iterator0 = this.j.iterator();
            if(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                com.kakao.adfit.p.e.a(object0);
                throw null;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(list0);
            throw throwable0;
        }
        __monitor_exit(list0);
    }

    public void b() {
        this.c();
        b b0 = new b(this.c, this.d, this.e, this.g);
        this.i = b0;
        b0.start();
        for(int v = 0; v < this.h.length; ++v) {
            d d0 = new d(this.d, this.f, this.e, this.g);
            this.h[v] = d0;
            d0.start();
        }
    }

    public void b(e e0) {
        if(!e0.v()) {
            this.d(e0);
            return;
        }
        this.c.add(e0);
    }

    public void c() {
        b b0 = this.i;
        if(b0 != null) {
            b0.b();
        }
        d[] arr_d = this.h;
        for(int v = 0; v < arr_d.length; ++v) {
            d d0 = arr_d[v];
            if(d0 != null) {
                d0.b();
            }
        }
    }

    public void c(e e0) {
        Set set0 = this.b;
        __monitor_enter(set0);
        try {
            this.b.remove(e0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(set0);
            throw throwable0;
        }
        __monitor_exit(set0);
        this.a(e0, 5);
    }

    public void d(e e0) {
        this.d.add(e0);
    }
}

