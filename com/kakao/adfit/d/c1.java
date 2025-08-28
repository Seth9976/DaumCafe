package com.kakao.adfit.d;

import android.content.Context;
import android.content.SharedPreferences;
import com.kakao.adfit.a.n;
import com.kakao.adfit.n.b0;
import com.kakao.adfit.n.d0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class c1 {
    public static final class a {
        private a() {
            super();
        }

        public a(s s0) {
            this();
        }
    }

    private final SharedPreferences a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    public static final a f;

    static {
        c1.f = new a(null);
    }

    public c1(Context context0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "adUnitId");
        super();
        this.a = b0.a(context0);
        this.b = s + "_refreshinterval";
        this.c = s + "_waitingtime";
        this.d = s + "_reqinterval";
        this.e = s + "_lastrequestedtime";
    }

    public static long a(c1 c10, String s, long v, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = 0L;
        }
        return c10.a(s, v);
    }

    private final long a(String s, long v) {
        return Math.max(this.a.getLong(s, v), 0L);
    }

    private final void a(Long long0) {
        if(long0 == null) {
            this.b(this.b);
            return;
        }
        this.c(((long)long0));
    }

    public static boolean a(c1 c10, long v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = d0.a.a().a();
        }
        return c10.a(v);
    }

    private final boolean a(String s) {
        return this.a.contains(s);
    }

    public final void a(n n0) {
        Long long0 = null;
        this.c((n0 == null ? null : n0.g()));
        this.a((n0 == null ? null : n0.b()));
        if(n0 != null) {
            long0 = n0.c();
        }
        this.b(long0);
    }

    public final boolean a() {
        return this.a(this.e);
    }

    public final boolean a(long v) {
        long v1 = this.e();
        if(v1 > 0L) {
            long v2 = v - this.c();
            return 0L <= v2 && v2 < v1;
        }
        return false;
    }

    private final void b(Long long0) {
        if(long0 != null && ((long)long0) > 0L) {
            this.d(((long)long0));
            if(!this.a()) {
                this.b(d0.a.a().a());
            }
            return;
        }
        this.b(this.d);
        this.b(this.e);
    }

    private final void b(String s) {
        this.a.edit().remove(s).apply();
    }

    private final void b(String s, long v) {
        this.a.edit().putLong(s, v).apply();
    }

    public final void b(long v) {
        this.b(this.e, v);
    }

    public final boolean b() {
        return this.a(this.d);
    }

    private final void c(Long long0) {
        if(long0 != null && ((long)long0) > 0L) {
            this.b(this.c, ((long)long0));
            return;
        }
        this.b(this.c);
    }

    public final long c() {
        return c1.a(this, this.e, 0L, 2, null);
    }

    public final void c(long v) {
        this.b(this.b, v);
    }

    public final long d() {
        return this.a(this.b, 60000L);
    }

    public final void d(long v) {
        this.b(this.d, v);
    }

    public final long e() {
        return c1.a(this, this.d, 0L, 2, null);
    }

    public final long f() {
        return Math.min(this.a(this.c, 1200L), 3000L);
    }

    public final void g() {
        if(this.b()) {
            this.b(d0.a.a().a());
        }
    }
}

