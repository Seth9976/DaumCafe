package com.kakao.adfit.j;

import com.kakao.adfit.common.matrix.MatrixItemType;
import com.kakao.adfit.f.h;
import com.kakao.adfit.g.c;
import com.kakao.adfit.n.f;
import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class b implements d, Closeable {
    static final class a implements ThreadFactory {
        private final AtomicInteger a;

        public a() {
            super();
            this.a = new AtomicInteger();
        }

        @Override
        public Thread newThread(Runnable runnable0) {
            A.checkNotNullParameter(runnable0, "r");
            Thread thread0 = new Thread(runnable0, "AdFitMatrix-AsyncConnection-" + this.a.getAndIncrement());
            thread0.setDaemon(true);
            return thread0;
        }
    }

    public static final class com.kakao.adfit.j.b.b {
        private com.kakao.adfit.j.b.b() {
            super();
        }

        public com.kakao.adfit.j.b.b(s s0) {
            this();
        }

        private final g a(int v, c c0) {
            k k0 = new k(c0);
            g g0 = new g(v, v, 30L, TimeUnit.SECONDS, new a(), k0);
            g0.allowCoreThreadTimeOut(true);
            return g0;
        }

        public static final g a(com.kakao.adfit.j.b.b b$b0, int v, c c0) {
            return b$b0.a(v, c0);
        }

        private static final void a(c c0, Runnable runnable0, ThreadPoolExecutor threadPoolExecutor0) {
            A.checkNotNullParameter(c0, "$eventCache");
            if(runnable0 instanceof com.kakao.adfit.j.b.c) {
                if(!(((com.kakao.adfit.j.b.c)runnable0).c() instanceof com.kakao.adfit.h.a)) {
                    c0.b(((com.kakao.adfit.j.b.c)runnable0).b());
                }
                Object object0 = ((com.kakao.adfit.j.b.c)runnable0).c();
                b.e.a(object0, true);
                f.e(("Event rejected: " + ((com.kakao.adfit.j.b.c)runnable0).b().g()));
            }
        }

        public static final void a(com.kakao.adfit.j.b.b b$b0, Object object0, boolean z) {
            b$b0.a(object0, z);
        }

        private final void a(Object object0, boolean z) {
            if(object0 instanceof com.kakao.adfit.h.d) {
                ((com.kakao.adfit.h.d)object0).a(false);
            }
            if(object0 instanceof com.kakao.adfit.h.c) {
                ((com.kakao.adfit.h.c)object0).b(z);
            }
        }
    }

    static final class com.kakao.adfit.j.b.c implements Runnable {
        private final e a;
        private final com.kakao.adfit.j.f b;
        private final c c;
        private final h d;
        private final Object e;
        private final j f;

        public com.kakao.adfit.j.b.c(e e0, com.kakao.adfit.j.f f0, c c0, h h0, Object object0) {
            A.checkNotNullParameter(e0, "transport");
            A.checkNotNullParameter(f0, "transportGate");
            A.checkNotNullParameter(c0, "eventCache");
            A.checkNotNullParameter(h0, "event");
            super();
            this.a = e0;
            this.b = f0;
            this.c = c0;
            this.d = h0;
            this.e = object0;
            this.f = j.c.a(-1);
        }

        private final j a() {
            j j0 = this.f;
            this.c.b(this.d);
            Object object0 = this.e;
            if(object0 instanceof com.kakao.adfit.h.b) {
                ((com.kakao.adfit.h.b)object0).a();
                f.a(("Disk flush event fired: " + this.d.g()));
            }
            if(this.b.a()) {
                try {
                    j0 = this.a.a(this.d);
                    if(!j0.b()) {
                        throw new IllegalStateException("The transport failed to send the event with response code " + j0.a());
                    }
                    this.c.a(this.d);
                    return j0;
                }
                catch(IOException iOException0) {
                    Object object1 = this.e;
                    if(object1 instanceof com.kakao.adfit.h.c) {
                        ((com.kakao.adfit.h.c)object1).b(true);
                    }
                    throw new IllegalStateException("Sending the event failed.", iOException0);
                }
            }
            Object object2 = this.e;
            if(object2 instanceof com.kakao.adfit.h.c) {
                ((com.kakao.adfit.h.c)object2).b(true);
            }
            return j0;
        }

        public final h b() {
            return this.d;
        }

        public final Object c() {
            return this.e;
        }

        @Override
        public void run() {
            j j1;
            j j0;
            try {
                try {
                    j0 = this.f;
                    j1 = this.a();
                }
                catch(Exception exception0) {
                    f.b(("Event submission failed: " + this.d.g()));
                    throw exception0;
                }
            }
            catch(Throwable throwable0) {
                if(this.e instanceof com.kakao.adfit.h.d) {
                    f.a(("Marking event submission result: " + j0.b()));
                    ((com.kakao.adfit.h.d)this.e).a(j0.b());
                }
                throw throwable0;
            }
            if(this.e instanceof com.kakao.adfit.h.d) {
                f.a(("Marking event submission result: " + j1.b()));
                ((com.kakao.adfit.h.d)this.e).a(j1.b());
            }
        }
    }

    private final e a;
    private final com.kakao.adfit.j.f b;
    private final c c;
    private final ExecutorService d;
    public static final com.kakao.adfit.j.b.b e;

    static {
        b.e = new com.kakao.adfit.j.b.b(null);
    }

    public b(e e0, com.kakao.adfit.j.f f0, c c0, int v) {
        A.checkNotNullParameter(e0, "transport");
        A.checkNotNullParameter(f0, "transportGate");
        A.checkNotNullParameter(c0, "eventCache");
        this(e0, f0, c0, com.kakao.adfit.j.b.b.a(b.e, v, c0));
        com.kakao.adfit.g.a a0 = new com.kakao.adfit.g.a(this, c0, 0L, 4, null);
        this.d.submit(a0);
    }

    public b(e e0, com.kakao.adfit.j.f f0, c c0, ExecutorService executorService0) {
        A.checkNotNullParameter(e0, "transport");
        A.checkNotNullParameter(f0, "transportGate");
        A.checkNotNullParameter(c0, "eventCache");
        A.checkNotNullParameter(executorService0, "executor");
        super();
        this.a = e0;
        this.b = f0;
        this.c = c0;
        this.d = executorService0;
    }

    @Override  // com.kakao.adfit.j.d
    public void a(h h0, Object object0) {
        c c1;
        boolean z;
        A.checkNotNullParameter(h0, "event");
        c c0 = this.c;
        if(object0 instanceof com.kakao.adfit.h.a) {
            z = true;
            c1 = com.kakao.adfit.g.d.a;
        }
        else {
            c1 = c0;
            z = false;
        }
        if(this.a.a(MatrixItemType.Event)) {
            if(z) {
                this.c.a(h0);
            }
            com.kakao.adfit.j.b.b.a(b.e, object0, false);
            return;
        }
        com.kakao.adfit.j.b.c b$c0 = new com.kakao.adfit.j.b.c(this.a, this.b, c1, h0, object0);
        this.d.submit(b$c0);
    }

    @Override
    public void close() {
        this.d.shutdown();
        f.a("Shutting down AsyncConnection");
        try {
            if(!this.d.awaitTermination(1L, TimeUnit.MINUTES)) {
                f.e("Failed to shutdown the async connection async sender within 1 minute. Trying to force it now.");
                this.d.shutdownNow();
            }
            this.a.close();
        }
        catch(InterruptedException unused_ex) {
            f.a("Thread interrupted while closing the connection.");
            Thread.currentThread().interrupt();
        }
    }
}

