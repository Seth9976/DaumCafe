package com.kakao.adfit.b;

import U7.a;
import U7.l;
import com.kakao.adfit.n.u;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.z;

public final class h {
    private final a a;
    private final u b;
    private final u c;
    private final u d;
    private final u e;
    private final u f;
    static final z[] g;

    static {
        h.g = new z[]{androidx.compose.ui.contentcapture.a.z(h.class, "isAvailable", "isAvailable()Z", 0), androidx.compose.ui.contentcapture.a.z(h.class, "isExecuted", "isExecuted()Z", 0), androidx.compose.ui.contentcapture.a.z(h.class, "isRequesting", "isRequesting()Z", 0), androidx.compose.ui.contentcapture.a.z(h.class, "isPaused", "isPaused()Z", 0), androidx.compose.ui.contentcapture.a.z(h.class, "isTerminated", "isTerminated()Z", 0)};
    }

    public h(a a0) {
        static final class com.kakao.adfit.b.h.a extends Lambda implements l {
            final h a;

            public com.kakao.adfit.b.h.a(h h0) {
                this.a = h0;
                super(1);
            }

            public final void a(boolean z) {
                h.a(this.a).invoke();
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }
        }


        static final class b extends Lambda implements l {
            final h a;

            public b(h h0) {
                this.a = h0;
                super(1);
            }

            public final void a(boolean z) {
                h.b(this.a);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }
        }


        static final class c extends Lambda implements l {
            final h a;

            public c(h h0) {
                this.a = h0;
                super(1);
            }

            public final void a(boolean z) {
                h.b(this.a);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }
        }


        static final class d extends Lambda implements l {
            final h a;

            public d(h h0) {
                this.a = h0;
                super(1);
            }

            public final void a(boolean z) {
                h.b(this.a);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }
        }


        static final class e extends Lambda implements l {
            final h a;

            public e(h h0) {
                this.a = h0;
                super(1);
            }

            public final void a(boolean z) {
                h.b(this.a);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }
        }

        A.checkNotNullParameter(a0, "onAvailableStateChanged");
        super();
        this.a = a0;
        this.b = new u(false, new com.kakao.adfit.b.h.a(this));
        this.c = new u(false, new b(this));
        this.d = new u(false, new d(this));
        this.e = new u(false, new c(this));
        this.f = new u(false, new e(this));
    }

    public static final a a(h h0) {
        return h0.a;
    }

    private final void a(boolean z) {
        this.b.setValue(this, h.g[0], Boolean.valueOf(z));
    }

    public final boolean a() {
        return ((Boolean)this.b.getValue(this, h.g[0])).booleanValue();
    }

    public static final void b(h h0) {
        h0.f();
    }

    public final void b(boolean z) {
        this.c.setValue(this, h.g[1], Boolean.valueOf(z));
    }

    public final boolean b() {
        return ((Boolean)this.c.getValue(this, h.g[1])).booleanValue();
    }

    public final void c(boolean z) {
        this.e.setValue(this, h.g[3], Boolean.valueOf(z));
    }

    public final boolean c() {
        return ((Boolean)this.e.getValue(this, h.g[3])).booleanValue();
    }

    public final void d(boolean z) {
        this.d.setValue(this, h.g[2], Boolean.valueOf(z));
    }

    public final boolean d() {
        return ((Boolean)this.d.getValue(this, h.g[2])).booleanValue();
    }

    public final void e(boolean z) {
        this.f.setValue(this, h.g[4], Boolean.valueOf(z));
    }

    public final boolean e() {
        return ((Boolean)this.f.getValue(this, h.g[4])).booleanValue();
    }

    // 去混淆评级： 低(20)
    private final void f() {
        this.a(this.b() && !this.d() && !this.c() && !this.e());
    }
}

