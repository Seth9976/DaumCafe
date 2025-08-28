package com.kakao.adfit.g;

import com.kakao.adfit.f.h;
import com.kakao.adfit.h.b;
import com.kakao.adfit.h.c;
import com.kakao.adfit.h.d;
import com.kakao.adfit.n.f;
import java.io.IOException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class a implements Runnable {
    static final class com.kakao.adfit.g.a.a implements com.kakao.adfit.h.a, b, c, d {
        private final long a;
        private boolean b;
        private boolean c;
        private final CountDownLatch d;

        public com.kakao.adfit.g.a.a(long v) {
            super();
            this.a = v;
            this.d = new CountDownLatch(1);
        }

        @Override  // com.kakao.adfit.h.b
        public void a() {
        }

        @Override  // com.kakao.adfit.h.d
        public void a(boolean z) {
            this.c = z;
            this.d.countDown();
        }

        @Override  // com.kakao.adfit.h.c
        public void b(boolean z) {
            this.b = z;
        }

        public boolean b() {
            return this.b;
        }

        public boolean c() {
            try {
                return this.d.await(this.a, TimeUnit.MILLISECONDS);
            }
            catch(InterruptedException interruptedException0) {
                Thread.currentThread().interrupt();
                f.b("Exception while awaiting on lock.", interruptedException0);
                return false;
            }
        }
    }

    private final com.kakao.adfit.j.d a;
    private final com.kakao.adfit.g.c b;
    private final long c;

    public a(com.kakao.adfit.j.d d0, com.kakao.adfit.g.c c0, long v) {
        A.checkNotNullParameter(d0, "connection");
        A.checkNotNullParameter(c0, "eventCache");
        super();
        this.a = d0;
        this.b = c0;
        this.c = v;
    }

    public a(com.kakao.adfit.j.d d0, com.kakao.adfit.g.c c0, long v, int v1, s s0) {
        if((v1 & 4) != 0) {
            v = 15000L;
        }
        this(d0, c0, v);
    }

    @Override
    public void run() {
        for(Object object0: this.b) {
            h h0 = (h)object0;
            com.kakao.adfit.g.a.a a$a0 = new com.kakao.adfit.g.a.a(this.c);
            try {
                this.a.a(h0, a$a0);
                if(!a$a0.c()) {
                    f.e(("Timed out waiting for event submission: " + h0.g()));
                }
            }
            catch(IOException iOException0) {
                f.c(("Capturing cached event $" + h0.g() + " failed."), iOException0);
            }
            if(!a$a0.b()) {
                this.b.a(h0);
            }
        }
    }
}

