package com.kakao.adfit.d;

import com.kakao.adfit.a.a;
import com.kakao.adfit.a.e;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import org.json.JSONObject;

public final class r0 implements a {
    public static final class com.kakao.adfit.d.r0.a {
        private com.kakao.adfit.d.r0.a() {
            super();
        }

        public com.kakao.adfit.d.r0.a(s s0) {
            this();
        }
    }

    public static final class b {
        private final d a;
        private final d b;
        private final d c;

        public b(d r0$d0, d r0$d1, d r0$d2) {
            A.checkNotNullParameter(r0$d0, "backgroundImage");
            A.checkNotNullParameter(r0$d1, "textImage");
            super();
            this.a = r0$d0;
            this.b = r0$d1;
            this.c = r0$d2;
        }

        public final d a() {
            return this.a;
        }

        public final d b() {
            return this.c;
        }

        public final d c() {
            return this.b;
        }
    }

    public static abstract class c {
        private final e a;

        public c(e e0) {
            A.checkNotNullParameter(e0, "trackers");
            super();
            this.a = e0;
        }

        public final e a() {
            return this.a;
        }
    }

    public static final class d implements g {
        private final String a;
        private final int b;
        private final int c;
        private final f d;

        public d(String s, int v, int v1, f r0$f0) {
            A.checkNotNullParameter(s, "url");
            super();
            this.a = s;
            this.b = v;
            this.c = v1;
            this.d = r0$f0;
        }

        public final int a() {
            return this.c;
        }

        public final f b() {
            return this.d;
        }

        public final String c() {
            return this.a;
        }

        public final int d() {
            return this.b;
        }
    }

    public static final class com.kakao.adfit.d.r0.e extends c {
        private final d b;
        private final k c;

        public com.kakao.adfit.d.r0.e(d r0$d0, k r0$k0, e e0) {
            A.checkNotNullParameter(r0$d0, "image");
            A.checkNotNullParameter(e0, "trackers");
            super(e0);
            this.b = r0$d0;
            this.c = r0$k0;
        }

        public final k b() {
            return this.c;
        }

        public final d c() {
            return this.b;
        }
    }

    public static final class f {
        private final String a;
        private final List b;

        public f(String s, List list0) {
            A.checkNotNullParameter(s, "url");
            A.checkNotNullParameter(list0, "trackers");
            super();
            this.a = s;
            this.b = list0;
        }

        public final List a() {
            return this.b;
        }

        public final String b() {
            return this.a;
        }
    }

    public interface g {
    }

    public static final class h {
        private final l a;
        private final d b;
        private final d c;
        private final List d;
        private final long e;
        private final String f;

        public h(l r0$l0, d r0$d0, d r0$d1, List list0, long v, String s) {
            A.checkNotNullParameter(r0$l0, "video");
            A.checkNotNullParameter(r0$d0, "backgroundImage");
            A.checkNotNullParameter(r0$d1, "textImage");
            A.checkNotNullParameter(list0, "objectImages");
            super();
            this.a = r0$l0;
            this.b = r0$d0;
            this.c = r0$d1;
            this.d = list0;
            this.e = v;
            this.f = s;
        }

        public final d a() {
            return this.b;
        }

        public final long b() {
            return this.e;
        }

        public final String c() {
            return this.f;
        }

        public final List d() {
            return this.d;
        }

        public final d e() {
            return this.c;
        }

        public final l f() {
            return this.a;
        }
    }

    public static final class i extends c {
        public static final class com.kakao.adfit.d.r0.i.a {
            private final d a;
            private final String b;
            private final String c;
            private final String d;
            private final k e;
            private final String f;
            private final e g;

            public com.kakao.adfit.d.r0.i.a(d r0$d0, String s, String s1, String s2, k r0$k0, String s3, e e0) {
                A.checkNotNullParameter(r0$d0, "image");
                A.checkNotNullParameter(s3, "landingUrl");
                A.checkNotNullParameter(e0, "trackers");
                super();
                this.a = r0$d0;
                this.b = s;
                this.c = s1;
                this.d = s2;
                this.e = r0$k0;
                this.f = s3;
                this.g = e0;
            }

            public final k a() {
                return this.e;
            }

            public final String b() {
                return this.d;
            }

            public final d c() {
                return this.a;
            }

            public final String d() {
                return this.f;
            }

            public final String e() {
                return this.c;
            }

            public final String f() {
                return this.b;
            }

            public final e g() {
                return this.g;
            }
        }

        private final List b;

        public i(List list0, e e0) {
            A.checkNotNullParameter(list0, "items");
            A.checkNotNullParameter(e0, "trackers");
            super(e0);
            this.b = list0;
        }

        public final List b() {
            return this.b;
        }
    }

    public static final class j {
        private final int a;
        private final int b;
        private final int c;
        private final int d;

        public j(int v, int v1, int v2, int v3) {
            super();
            this.a = v;
            this.b = v1;
            this.c = v2;
            this.d = v3;
        }

        public final int a() {
            return this.d;
        }

        public final int b() {
            return this.c;
        }

        public final int c() {
            return this.a;
        }

        public final int d() {
            return this.b;
        }
    }

    public static final class k {
        private final String a;
        private final f b;
        private final JSONObject c;

        public k(String s, f r0$f0, JSONObject jSONObject0) {
            A.checkNotNullParameter(s, "text");
            super();
            this.a = s;
            this.b = r0$f0;
            this.c = jSONObject0;
        }

        public final JSONObject a() {
            return this.c;
        }

        public final f b() {
            return this.b;
        }

        public final String c() {
            return this.a;
        }
    }

    public static final class l implements g {
        private final com.kakao.adfit.o.e a;
        private final d b;

        public l(com.kakao.adfit.o.e e0, d r0$d0) {
            A.checkNotNullParameter(e0, "vast");
            super();
            this.a = e0;
            this.b = r0$d0;
        }

        public final d a() {
            return this.b;
        }

        public final com.kakao.adfit.o.e b() {
            return this.a;
        }
    }

    public static final class m extends c {
        private final l b;
        private final k c;

        public m(l r0$l0, k r0$k0, e e0) {
            A.checkNotNullParameter(r0$l0, "video");
            A.checkNotNullParameter(e0, "trackers");
            super(e0);
            this.b = r0$l0;
            this.c = r0$k0;
        }

        public final k b() {
            return this.c;
        }

        public final l c() {
            return this.b;
        }
    }

    private final String A;
    public static final com.kakao.adfit.d.r0.a B;
    private static final AtomicInteger C;
    private final String a;
    private final f b;
    private final String c;
    private final f d;
    private final JSONObject e;
    private final d f;
    private final String g;
    private final f h;
    private final g i;
    private final String j;
    private final h k;
    private final b l;
    private final c m;
    private final d n;
    private final String o;
    private final boolean p;
    private final boolean q;
    private final j r;
    private final String s;
    private final String t;
    private final String u;
    private final String v;
    private final boolean w;
    private final String x;
    private final String y;
    private final e z;

    static {
        r0.B = new com.kakao.adfit.d.r0.a(null);
        r0.C = new AtomicInteger(1);
    }

    public r0(String s, f r0$f0, String s1, f r0$f1, JSONObject jSONObject0, d r0$d0, String s2, f r0$f2, g r0$g0, String s3, h r0$h0, b r0$b0, c r0$c0, d r0$d1, String s4, boolean z, boolean z1, j r0$j0, String s5, String s6, String s7, String s8, boolean z2, String s9, String s10, e e0) {
        A.checkNotNullParameter(s4, "adInfoUrl");
        A.checkNotNullParameter(s8, "landingUrl");
        A.checkNotNullParameter(s9, "dspId");
        A.checkNotNullParameter(e0, "tracker");
        super();
        this.a = s;
        this.b = r0$f0;
        this.c = s1;
        this.d = r0$f1;
        this.e = jSONObject0;
        this.f = r0$d0;
        this.g = s2;
        this.h = r0$f2;
        this.i = r0$g0;
        this.j = s3;
        this.k = r0$h0;
        this.l = r0$b0;
        this.m = r0$c0;
        this.n = r0$d1;
        this.o = s4;
        this.p = z;
        this.q = z1;
        this.r = r0$j0;
        this.s = s5;
        this.t = s6;
        this.u = s7;
        this.v = s8;
        this.w = z2;
        this.x = s9;
        this.y = s10;
        this.z = e0;
        this.A = "NativeAd-" + r0.C.getAndIncrement();
    }

    public final boolean A() {
        return this.p;
    }

    public final boolean B() {
        return this.q;
    }

    public final boolean C() {
        return this.w;
    }

    @Override  // com.kakao.adfit.a.a
    public e a() {
        return this.z;
    }

    public final d b() {
        return this.n;
    }

    public final String c() {
        return this.o;
    }

    public final String d() {
        return this.s;
    }

    public final String e() {
        return this.c;
    }

    public final JSONObject f() {
        return this.e;
    }

    public final f g() {
        return this.d;
    }

    public final String h() {
        return this.j;
    }

    public final String i() {
        return this.u;
    }

    public ArrayList j() {
        return com.kakao.adfit.a.a.a.a(this);
    }

    public final b k() {
        return this.l;
    }

    public final String l() {
        return this.y;
    }

    public final String m() {
        return this.x;
    }

    public final c n() {
        return this.m;
    }

    public final String o() {
        return this.t;
    }

    // 去混淆评级： 低(20)
    public final d p() {
        return this.i instanceof d ? ((d)this.i) : null;
    }

    public final String q() {
        return this.v;
    }

    public final j r() {
        return this.r;
    }

    public final g s() {
        return this.i;
    }

    public final int t() {
        g r0$g0 = this.i;
        if(r0$g0 instanceof l) {
            return 2;
        }
        return r0$g0 instanceof d ? 1 : 0;
    }

    public final h u() {
        return this.k;
    }

    public final d v() {
        return this.f;
    }

    public final String w() {
        return this.g;
    }

    public final f x() {
        return this.h;
    }

    public final String y() {
        return this.a;
    }

    public final f z() {
        return this.b;
    }
}

