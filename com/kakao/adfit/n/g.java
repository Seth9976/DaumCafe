package com.kakao.adfit.n;

import U7.a;
import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.z;

public final class g {
    private final a a;
    private final u b;
    private final u c;
    private final u d;
    private final u e;
    private final u f;
    private final u g;
    static final z[] h;

    static {
        g.h = new z[]{androidx.compose.ui.contentcapture.a.z(g.class, "isForeground", "isForeground()Z", 0), androidx.compose.ui.contentcapture.a.z(g.class, "isAttached", "isAttached()Z", 0), androidx.compose.ui.contentcapture.a.z(g.class, "isVisible", "isVisible()Z", 0), androidx.compose.ui.contentcapture.a.z(g.class, "isWindowVisible", "isWindowVisible()Z", 0), androidx.compose.ui.contentcapture.a.z(g.class, "hasWindowFocus", "getHasWindowFocus()Z", 0), androidx.compose.ui.contentcapture.a.z(g.class, "hasLayoutSize", "getHasLayoutSize()Z", 0)};
    }

    public g(a a0) {
        static final class com.kakao.adfit.n.g.a extends Lambda implements l {
            final g a;

            public com.kakao.adfit.n.g.a(g g0) {
                this.a = g0;
                super(1);
            }

            public final void a(boolean z) {
                g.b(this.a);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }
        }


        static final class b extends Lambda implements l {
            final g a;

            public b(g g0) {
                this.a = g0;
                super(1);
            }

            public final void a(boolean z) {
                g.b(this.a);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }
        }


        static final class c extends Lambda implements l {
            final g a;

            public c(g g0) {
                this.a = g0;
                super(1);
            }

            public final void a(boolean z) {
                g.b(this.a);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }
        }


        static final class d extends Lambda implements l {
            final g a;

            public d(g g0) {
                this.a = g0;
                super(1);
            }

            public final void a(boolean z) {
                g.a(this.a).invoke();
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }
        }


        static final class e extends Lambda implements l {
            final g a;

            public e(g g0) {
                this.a = g0;
                super(1);
            }

            public final void a(boolean z) {
                g.b(this.a);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }
        }


        static final class f extends Lambda implements l {
            final g a;

            public f(g g0) {
                this.a = g0;
                super(1);
            }

            public final void a(boolean z) {
                g.b(this.a);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }
        }

        A.checkNotNullParameter(a0, "onForegroundStateChanged");
        super();
        this.a = a0;
        this.b = new u(false, new d(this));
        this.c = new u(false, new c(this));
        this.d = new u(false, new e(this));
        this.e = new u(false, new f(this));
        this.f = new u(false, new b(this));
        this.g = new u(false, new com.kakao.adfit.n.g.a(this));
    }

    public static final a a(g g0) {
        return g0.a;
    }

    public final void a(boolean z) {
        this.c.setValue(this, g.h[1], Boolean.valueOf(z));
    }

    public final boolean a() {
        return ((Boolean)this.g.getValue(this, g.h[5])).booleanValue();
    }

    public static final void b(g g0) {
        g0.g();
    }

    private final void b(boolean z) {
        this.b.setValue(this, g.h[0], Boolean.valueOf(z));
    }

    public final boolean b() {
        return ((Boolean)this.f.getValue(this, g.h[4])).booleanValue();
    }

    public final void c(boolean z) {
        this.g.setValue(this, g.h[5], Boolean.valueOf(z));
    }

    public final boolean c() {
        return ((Boolean)this.c.getValue(this, g.h[1])).booleanValue();
    }

    public final void d(boolean z) {
        this.f.setValue(this, g.h[4], Boolean.valueOf(z));
    }

    public final boolean d() {
        return ((Boolean)this.b.getValue(this, g.h[0])).booleanValue();
    }

    public final void e(boolean z) {
        this.d.setValue(this, g.h[2], Boolean.valueOf(z));
    }

    public final boolean e() {
        return ((Boolean)this.d.getValue(this, g.h[2])).booleanValue();
    }

    public final void f(boolean z) {
        this.e.setValue(this, g.h[3], Boolean.valueOf(z));
    }

    public final boolean f() {
        return ((Boolean)this.e.getValue(this, g.h[3])).booleanValue();
    }

    // 去混淆评级： 低(25)
    private final void g() {
        this.b(this.c() && this.e() && this.f() && this.b() && this.a());
    }
}

