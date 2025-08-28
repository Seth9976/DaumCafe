package io.reactivex.internal.schedulers;

import io.reactivex.internal.operators.parallel.F;
import java.util.concurrent.ThreadFactory;

public final class b implements v {
    public final int b;
    public final c[] c;
    public long d;

    public b(ThreadFactory threadFactory0, int v) {
        super();
        this.b = v;
        this.c = new c[v];
        for(int v1 = 0; v1 < v; ++v1) {
            this.c[v1] = new c(threadFactory0);  // 初始化器: Lio/reactivex/internal/schedulers/r;-><init>(Ljava/util/concurrent/ThreadFactory;)V
        }
    }

    @Override  // io.reactivex.internal.schedulers.v
    public void createWorkers(int v, u u0) {
        int v2 = this.b;
        if(v2 == 0) {
            for(int v1 = 0; v1 < v; ++v1) {
                ((F)u0).onWorker(v1, d.i);
            }
            return;
        }
        int v3 = ((int)this.d) % v2;
        for(int v4 = 0; v4 < v; ++v4) {
            ((F)u0).onWorker(v4, new a(this.c[v3]));
            ++v3;
            v3 = v3 == v2 ? 0 : v3 + 1;
        }
        this.d = (long)v3;
    }

    public c getEventLoop() {
        int v = this.b;
        if(v == 0) {
            return d.i;
        }
        long v1 = this.d;
        this.d = v1 + 1L;
        return this.c[((int)(v1 % ((long)v)))];
    }

    public void shutdown() {
        c[] arr_c = this.c;
        for(int v = 0; v < arr_c.length; ++v) {
            arr_c[v].dispose();
        }
    }
}

