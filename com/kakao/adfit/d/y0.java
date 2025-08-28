package com.kakao.adfit.d;

import U7.a;
import U7.l;
import com.kakao.adfit.n.u;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.z;

public final class y0 {
    private final a a;
    private final u b;
    private final u c;
    private final u d;
    static final z[] e;

    static {
        y0.e = new z[]{androidx.compose.ui.contentcapture.a.z(y0.class, "isAvailable", "isAvailable()Z", 0), androidx.compose.ui.contentcapture.a.z(y0.class, "isPaused", "isPaused()Z", 0), androidx.compose.ui.contentcapture.a.z(y0.class, "isDestroyed", "isDestroyed()Z", 0)};
    }

    public y0(a a0) {
        static final class com.kakao.adfit.d.y0.a extends Lambda implements l {
            final y0 a;

            public com.kakao.adfit.d.y0.a(y0 y00) {
                this.a = y00;
                super(1);
            }

            public final void a(boolean z) {
                y0.a(this.a).invoke();
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }
        }


        static final class b extends Lambda implements l {
            final y0 a;

            public b(y0 y00) {
                this.a = y00;
                super(1);
            }

            public final void a(boolean z) {
                y0.b(this.a);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }
        }


        static final class c extends Lambda implements l {
            final y0 a;

            public c(y0 y00) {
                this.a = y00;
                super(1);
            }

            public final void a(boolean z) {
                y0.b(this.a);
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
        this.b = new u(true, new com.kakao.adfit.d.y0.a(this));
        this.c = new u(false, new c(this));
        this.d = new u(false, new b(this));
    }

    public static final a a(y0 y00) {
        return y00.a;
    }

    private final void a(boolean z) {
        this.b.setValue(this, y0.e[0], Boolean.valueOf(z));
    }

    public final boolean a() {
        return ((Boolean)this.b.getValue(this, y0.e[0])).booleanValue();
    }

    public static final void b(y0 y00) {
        y00.d();
    }

    public final void b(boolean z) {
        this.d.setValue(this, y0.e[2], Boolean.valueOf(z));
    }

    public final boolean b() {
        return ((Boolean)this.d.getValue(this, y0.e[2])).booleanValue();
    }

    public final void c(boolean z) {
        this.c.setValue(this, y0.e[1], Boolean.valueOf(z));
    }

    public final boolean c() {
        return ((Boolean)this.c.getValue(this, y0.e[1])).booleanValue();
    }

    private final void d() {
        this.a(!this.c() && !this.b());
    }
}

