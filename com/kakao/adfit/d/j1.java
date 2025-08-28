package com.kakao.adfit.d;

import com.kakao.adfit.a.d;
import com.kakao.adfit.a.n;
import com.kakao.adfit.n.d0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class j1 {
    public static final class a {
        private a() {
            super();
        }

        public a(s s0) {
            this();
        }
    }

    private final Long a;
    private long b;
    private Long c;
    private int d;
    public static final a e;

    static {
        j1.e = new a(null);
    }

    public j1(n n0, d d0) {
        A.checkNotNullParameter(d0, "timestamps");
        Long long0 = null;
        Long long1 = n0 == null ? null : n0.a();
        if(n0 != null) {
            long0 = n0.d();
        }
        this(long1, long0, d0);
    }

    public j1(Long long0, Long long1, d d0) {
        super();
        this.a = long1;
        long v = long0 == null ? 3600000L : Math.max(((long)long0), 1000L);
        if(d0 == null) {
            this.b = d0.a.b().a() + v;
            this.c = null;
            return;
        }
        if(d0.b() == null) {
            this.c = null;
        }
        else {
            long v1 = d0.a.a().a();
            this.c = (long)(d0.a.b().a() - (v1 - ((long)d0.b())) + (long1 == null ? -1L : ((long)long1)));
            long v2 = d0.a.b().a();
            Long long2 = this.c;
            A.checkNotNull(long2);
            if(v2 > ((long)long2)) {
                this.a(3);
            }
        }
        long v3 = d0.a.a().a();
        this.b = d0.a.b().a() - (v3 - d0.a()) + v;
        if(d0.a.b().a() > this.b) {
            this.a(2);
        }
    }

    private final void a(int v) {
        if(this.d == 0 || this.d == 3) {
            this.d = v;
        }
    }

    public final int a() {
        if(this.d == 0 || this.d == 3) {
            if(this.d() && this.d == 0) {
                long v = d0.a.b().a();
                Long long0 = this.c;
                A.checkNotNull(long0);
                if(v > ((long)long0)) {
                    this.a(3);
                }
            }
            if(d0.a.b().a() > this.b) {
                this.a(2);
            }
        }
        return this.d;
    }

    public final long b() {
        return this.b;
    }

    public final boolean c() {
        switch(this.a()) {
            case 0: 
            case 3: {
                return true;
            }
            default: {
                return false;
            }
        }
    }

    public final boolean d() {
        return this.c != null;
    }

    public final void e() {
        if(this.c()) {
            this.a(1);
        }
    }

    public final void f() {
        if(!this.d() && this.c()) {
            this.c = (long)(d0.a.b().a() + (this.a == null ? -1L : ((long)this.a)));
        }
    }
}

