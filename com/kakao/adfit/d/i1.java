package com.kakao.adfit.d;

import android.content.Context;
import com.kakao.adfit.a.c;
import com.kakao.adfit.a.n;
import com.kakao.adfit.m.g;
import com.kakao.adfit.n.k;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.jvm.internal.s;
import kotlin.text.T;

public final class i1 extends f1 {
    private final String p;
    private final d1 q;
    private final o r;
    private final String s;
    private final boolean t;
    private final c u;
    private final j1 v;

    public i1(Context context0, String s, String s1, r0 r00, n n0, boolean z, d d0, com.kakao.adfit.a.d d1, com.kakao.adfit.a.d d2, boolean z1) {
        static final class a extends Lambda implements U7.a {
            final String a;
            final Context b;
            final String c;

            public a(String s, Context context0, String s1) {
                this.a = s;
                this.b = context0;
                this.c = s1;
                super(0);
            }

            public final void a() {
                g.d.a(this.a, "AR003");
                m1.b.a(this.b, this.a).f(this.c);
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }


        static final class b extends Lambda implements U7.a {
            final String a;
            final Context b;
            final String c;

            public b(String s, Context context0, String s1) {
                this.a = s;
                this.b = context0;
                this.c = s1;
                super(0);
            }

            public final void a() {
                g.d.a(this.a, "AR009");
                m1.b.a(this.b, this.a).d(this.c);
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }


        static final class com.kakao.adfit.d.i1.c extends Lambda implements U7.a {
            final i1 a;
            final String b;
            final Context c;
            final String d;

            public com.kakao.adfit.d.i1.c(i1 i10, String s, Context context0, String s1) {
                this.a = i10;
                this.b = s;
                this.c = context0;
                this.d = s1;
                super(0);
            }

            public final void a() {
                i1.a(this.a).f();
                g.d.a(this.b, "AR004");
                m1.b.a(this.c, this.b).g(this.d);
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }


        static final class com.kakao.adfit.d.i1.d extends Lambda implements U7.a {
            final i1 a;
            final String b;
            final String c;
            final Context d;

            public com.kakao.adfit.d.i1.d(i1 i10, String s, String s1, Context context0) {
                this.a = i10;
                this.b = s;
                this.c = s1;
                this.d = context0;
                super(0);
            }

            public final void a() {
                i1.a(this.a).e();
                o1.a.a(this.b, this.c);
                m1.b.a(this.d, this.b).h(this.c);
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }


        static final class e extends Lambda implements U7.a {
            final Context a;
            final String b;
            final String c;

            public e(Context context0, String s, String s1) {
                this.a = context0;
                this.b = s;
                this.c = s1;
                super(0);
            }

            public final void a() {
                m1.b.b(this.a, this.b).f(this.c);
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }


        static final class f extends Lambda implements U7.a {
            final Context a;
            final String b;
            final String c;

            public f(Context context0, String s, String s1) {
                this.a = context0;
                this.b = s;
                this.c = s1;
                super(0);
            }

            public final void a() {
                m1.b.b(this.a, this.b).d(this.c);
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }


        static final class com.kakao.adfit.d.i1.g extends Lambda implements U7.a {
            final Context a;
            final String b;
            final String c;

            public com.kakao.adfit.d.i1.g(Context context0, String s, String s1) {
                this.a = context0;
                this.b = s;
                this.c = s1;
                super(0);
            }

            public final void a() {
                m1.b.b(this.a, this.b).g(this.c);
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }


        public static final class h extends Lambda implements U7.a {
            final Ref.ObjectRef a;
            final String b;
            final Context c;
            final String d;

            public h(Ref.ObjectRef ref$ObjectRef0, String s, Context context0, String s1) {
                this.a = ref$ObjectRef0;
                this.b = s;
                this.c = context0;
                this.d = s1;
                super(0);
            }

            public final void a() {
                g.d.a(this.b, "AR016");
                m1.b.a(this.c, this.b).e(this.d);
                ((k)this.a.element).a();
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }


        public static final class i extends Lambda implements U7.a {
            final Ref.ObjectRef a;
            final Context b;
            final String c;
            final String d;

            public i(Ref.ObjectRef ref$ObjectRef0, Context context0, String s, String s1) {
                this.a = ref$ObjectRef0;
                this.b = context0;
                this.c = s;
                this.d = s1;
                super(0);
            }

            public final void a() {
                m1.b.b(this.b, this.c).e(this.d);
                ((k)this.a.element).a();
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }

        A.checkNotNullParameter(context0, "context");
        String s2;
        A.checkNotNullParameter(s, "adUnitId");
        A.checkNotNullParameter(s1, "id");
        A.checkNotNullParameter(r00, "nativeAd");
        A.checkNotNullParameter(d0, "imageAsset");
        super(context0, s, s1, r00, n0, d0, z1);
        this.p = r00.C() ? "TalkHouseAd(" + s + '/' + s1 + ')' : "TalkNativeAd(" + s + '/' + s1 + ')';
        this.q = e1.a.a(context0, d0);
        this.r = p.a.a(context0, s, s1, r00, r00.n(), d2);
        Long long0 = null;
        if(!z || n0 == null) {
            s2 = null;
        }
        else {
            s2 = n0.h();
            if(s2 == null || T.isBlank(s2)) {
                s2 = null;
            }
        }
        this.s = s2;
        this.t = d1 != null;
        this.u = new c(context0, r00, d1);
        Long long1 = n0 == null ? null : n0.a();
        if(n0 != null) {
            long0 = n0.d();
        }
        this.v = new j1(long1, long0, d1);
        if(r00.C()) {
            this.v().e().b(new e(context0, s, s1));
            this.v().c().b(new f(context0, s, s1));
            this.v().f().b(new com.kakao.adfit.d.i1.g(context0, s, s1));
            if(d1 == null || !d1.d()) {
                Ref.ObjectRef ref$ObjectRef1 = new Ref.ObjectRef();
                ref$ObjectRef1.element = k.a.a();
                ref$ObjectRef1.element = this.v().a().b(new i(ref$ObjectRef1, context0, s, s1));
            }
        }
        else {
            this.v().e().b(new a(s, context0, s1));
            this.v().c().b(new b(s, context0, s1));
            this.v().f().b(new com.kakao.adfit.d.i1.c(this, s, context0, s1));
            this.v().d().b(new com.kakao.adfit.d.i1.d(this, s, s1, context0));
            if(d1 == null || !d1.d()) {
                Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                ref$ObjectRef0.element = k.a.a();
                ref$ObjectRef0.element = this.v().a().b(new h(ref$ObjectRef0, s, context0, s1));
            }
        }
    }

    public i1(Context context0, String s, String s1, r0 r00, n n0, boolean z, d d0, com.kakao.adfit.a.d d1, com.kakao.adfit.a.d d2, boolean z1, int v, s s2) {
        this(context0, s, s1, r00, n0, z, d0, ((v & 0x80) == 0 ? d1 : null), ((v & 0x100) == 0 ? d2 : null), z1);
    }

    public final boolean A() {
        return this.v.a() == 2;
    }

    public final boolean B() {
        return this.t;
    }

    public final boolean C() {
        return this.v.a() == 3;
    }

    public final boolean D() {
        return this.v().f().b();
    }

    public static final j1 a(i1 i10) {
        return i10.v;
    }

    @Override  // com.kakao.adfit.d.f1
    public void a() {
        super.a();
        com.kakao.adfit.m.g.a g$a0 = g.d;
        g$a0.a(this.s(), "AR006");
        if(!this.x()) {
            g$a0.a(this.s(), "AR008");
            return;
        }
        g$a0.a(this.s(), "AR014");
    }

    @Override  // com.kakao.adfit.d.n1
    public String getName() {
        return this.p;
    }

    @Override  // com.kakao.adfit.d.f1
    public void h() {
        super.h();
        com.kakao.adfit.m.g.a g$a0 = g.d;
        g$a0.a(this.s(), "AR005");
        if(!this.x()) {
            g$a0.a(this.s(), "AR007");
            return;
        }
        g$a0.a(this.s(), "AR013");
    }

    @Override  // com.kakao.adfit.d.f1
    public void k() {
        super.k();
        com.kakao.adfit.m.g.a g$a0 = g.d;
        g$a0.a(this.s(), "AR017");
        if(!this.x()) {
            g$a0.a(this.s(), "AR018");
            return;
        }
        g$a0.a(this.s(), "AR019");
    }

    @Override  // com.kakao.adfit.d.n1
    public d1 m() {
        return this.q;
    }

    @Override  // com.kakao.adfit.d.n1
    public o n() {
        return this.r;
    }

    @Override  // com.kakao.adfit.d.n1
    public String o() {
        return this.s;
    }

    @Override  // com.kakao.adfit.d.f1
    public void r() {
        super.r();
        com.kakao.adfit.m.g.a g$a0 = g.d;
        g$a0.a(this.s(), "AR010");
        if(!this.x()) {
            g$a0.a(this.s(), "AR011");
            return;
        }
        g$a0.a(this.s(), "AR015");
    }

    @Override  // com.kakao.adfit.d.f1
    public c v() {
        return this.u;
    }

    public final long y() {
        return this.v.b();
    }

    // 去混淆评级： 低(20)
    public final boolean z() {
        return this.v.c() && !this.x();
    }
}

