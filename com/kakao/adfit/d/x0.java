package com.kakao.adfit.d;

import android.content.Context;
import com.kakao.adfit.a.n;
import com.kakao.adfit.n.p;
import java.util.List;
import java.util.Map;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import org.json.JSONObject;

public final class x0 {
    public static final class a {
        private a() {
            super();
        }

        public a(s s0) {
            this();
        }

        public final b a(d r0$d0) {
            A.checkNotNullParameter(r0$d0, "image");
            return new b(r0$d0.c(), r0$d0.d(), r0$d0.a(), this.a(r0$d0.b()));
        }

        public final c a(f r0$f0) {
            if(r0$f0 != null) {
                String s = r0$f0.b();
                return s == null ? null : new c(s, r0$f0.a());
            }
            return null;
        }

        public final com.kakao.adfit.d.x0.d a(g r0$g0) {
            if(r0$g0 instanceof l) {
                return this.b(((l)r0$g0));
            }
            return r0$g0 instanceof d ? this.b(((d)r0$g0)) : null;
        }

        public final e a(String s, f r0$f0, JSONObject jSONObject0) {
            if(s == null && r0$f0 == null && jSONObject0 == null) {
                return null;
            }
            c x0$c0 = this.a(r0$f0);
            if(jSONObject0 != null) {
                Map map0 = p.a(jSONObject0);
                return map0 == null ? new e(s, x0$c0, G0.emptyMap()) : new e(s, x0$c0, map0);
            }
            return new e(s, x0$c0, G0.emptyMap());
        }

        public final com.kakao.adfit.d.x0.f a(l r0$l0) {
            A.checkNotNullParameter(r0$l0, "video");
            return new com.kakao.adfit.d.x0.f(r0$l0.b(), this.b(r0$l0.a()));
        }

        public final x0 a(Context context0, String s, String s1, int v, r0 r00, n n0, boolean z) {
            A.checkNotNullParameter(context0, "context");
            A.checkNotNullParameter(s, "adUnitId");
            A.checkNotNullParameter(s1, "responseId");
            A.checkNotNullParameter(r00, "nativeAd");
            return new x0(context0, s, s1, v, r00, n0, z);
        }

        public final b b(d r0$d0) {
            return r0$d0 == null ? null : this.a(r0$d0);
        }

        public final com.kakao.adfit.d.x0.f b(l r0$l0) {
            return r0$l0 == null ? null : this.a(r0$l0);
        }
    }

    public static final class b implements com.kakao.adfit.d.x0.d {
        private final String a;
        private final int b;
        private final int c;
        private final c d;

        public b(String s, int v, int v1, c x0$c0) {
            A.checkNotNullParameter(s, "url");
            super();
            this.a = s;
            this.b = v;
            this.c = v1;
            this.d = x0$c0;
        }

        public final int a() {
            return this.c;
        }

        public final String b() {
            return this.a;
        }

        public final int c() {
            return this.b;
        }
    }

    public static final class c {
        private final String a;
        private final List b;

        public c(String s, List list0) {
            A.checkNotNullParameter(s, "url");
            A.checkNotNullParameter(list0, "trackers");
            super();
            this.a = s;
            this.b = list0;
        }
    }

    public interface com.kakao.adfit.d.x0.d {
    }

    public static final class e {
        private final String a;
        private final c b;
        private final Map c;

        public e(String s, c x0$c0, Map map0) {
            A.checkNotNullParameter(map0, "ext");
            super();
            this.a = s;
            this.b = x0$c0;
            this.c = map0;
        }

        public final Map a() {
            return this.c;
        }

        public final String b() {
            return this.a;
        }
    }

    public static final class com.kakao.adfit.d.x0.f implements com.kakao.adfit.d.x0.d {
        private final com.kakao.adfit.o.e a;
        private final b b;
        private int c;
        private int d;
        private boolean e;

        public com.kakao.adfit.d.x0.f(com.kakao.adfit.o.e e0, b x0$b0) {
            A.checkNotNullParameter(e0, "vast");
            super();
            this.a = e0;
            this.b = x0$b0;
            this.c = (int)com.kakao.adfit.o.f.a(e0.a());
            this.e = true;
        }

        public final int a() {
            return this.c;
        }

        public final void a(int v) {
            this.c = v;
        }

        public final void a(boolean z) {
            this.e = z;
        }

        public final b b() {
            return this.b;
        }

        public final void b(int v) {
            this.d = v;
        }

        public final boolean c() {
            return this.e;
        }

        public final int d() {
            return this.d;
        }

        public final com.kakao.adfit.o.e e() {
            return this.a;
        }
    }

    private final String a;
    private final boolean b;
    private final String c;
    private final String d;
    private final int e;
    private final e f;
    private final e g;
    private final b h;
    private final e i;
    private final com.kakao.adfit.d.x0.d j;
    private final String k;
    private final e l;
    private final String m;
    private final b n;
    private final String o;
    private final boolean p;
    private final boolean q;
    private final String r;
    private final String s;
    private final String t;
    private final String u;
    private final com.kakao.adfit.a.l v;
    private final com.kakao.adfit.a.c w;
    public static final a x;

    static {
        x0.x = new a(null);
    }

    public x0(Context context0, String s, String s1, int v, r0 r00, n n0, boolean z) {
        A.checkNotNullParameter(context0, "context");
        Object object0;
        A.checkNotNullParameter(s, "adUnitId");
        A.checkNotNullParameter(s1, "responseId");
        A.checkNotNullParameter(r00, "nativeAd");
        super();
        this.a = s;
        this.b = z;
        StringBuilder stringBuilder0 = new StringBuilder("NativeAd(");
        stringBuilder0.append(s);
        stringBuilder0.append('/');
        stringBuilder0.append(s1);
        stringBuilder0.append('/');
        this.c = B.e.r(stringBuilder0, v, ')');
        this.d = r00.m();
        this.e = r00.t();
        String s2 = null;
        this.f = x0.x.a(r00.y(), r00.z(), null);
        e x0$e0 = x0.x.a(r00.e(), r00.g(), r00.f());
        this.g = x0$e0;
        this.h = x0.x.b(r00.v());
        this.i = x0.x.a(r00.w(), r00.x(), null);
        this.j = x0.x.a(r00.s());
        this.k = r00.d();
        this.l = x0.x.a(r00.h(), null, null);
        this.m = r00.q();
        this.n = x0.x.b(r00.b());
        this.o = r00.c();
        this.p = r00.A();
        this.q = r00.B();
        if(x0$e0 == null) {
            object0 = null;
        }
        else {
            Map map0 = x0$e0.a();
            object0 = map0 == null ? null : map0.get("text");
        }
        if(object0 instanceof String) {
            s2 = (String)object0;
        }
        this.r = s2;
        this.s = r00.l();
        this.t = r00.i();
        this.u = r00.o();
        this.v = com.kakao.adfit.a.l.c.a(n0);
        this.w = new com.kakao.adfit.a.c(context0, r00, null, 4, null);
    }

    public final b a() {
        return this.n;
    }

    public final String b() {
        return this.o;
    }

    public final String c() {
        return this.a;
    }

    public final String d() {
        return this.k;
    }

    public final e e() {
        return this.g;
    }

    public final e f() {
        return this.l;
    }

    public final String g() {
        return this.s;
    }

    public final String h() {
        return this.d;
    }

    public final com.kakao.adfit.a.c i() {
        return this.w;
    }

    public final String j() {
        return this.u;
    }

    public final String k() {
        return this.t;
    }

    public final String l() {
        return this.m;
    }

    public final com.kakao.adfit.d.x0.d m() {
        return this.j;
    }

    public final int n() {
        return this.e;
    }

    public final String o() {
        return this.c;
    }

    public final b p() {
        return this.h;
    }

    public final e q() {
        return this.i;
    }

    public final String r() {
        return this.r;
    }

    public final e s() {
        return this.f;
    }

    public final boolean t() {
        return this.p;
    }

    public final boolean u() {
        return this.q;
    }

    public final com.kakao.adfit.a.l v() {
        return this.v;
    }

    public final boolean w() {
        return this.b;
    }
}

