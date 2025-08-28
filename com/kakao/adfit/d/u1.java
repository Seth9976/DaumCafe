package com.kakao.adfit.d;

import android.os.SystemClock;
import android.view.View.OnAttachStateChangeListener;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver.OnPreDrawListener;
import android.view.ViewTreeObserver.OnWindowFocusChangeListener;
import androidx.lifecycle.Lifecycle.Event;
import androidx.lifecycle.y;
import com.kakao.adfit.a.c;
import com.kakao.adfit.a.l;
import com.kakao.adfit.n.j0;
import com.kakao.adfit.n.k0;
import com.kakao.adfit.n.k;
import com.kakao.adfit.n.v;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class u1 extends t1 implements View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnWindowFocusChangeListener {
    private final View b;
    private final j0 c;
    private k d;
    private k e;
    private k f;
    private k g;
    private k h;
    private k i;
    private final long j;
    private long k;
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;

    public u1(View view0, String s, y y0, c c0, l l0, boolean z) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(y0, "lifecycle");
        A.checkNotNullParameter(c0, "event");
        Float float0 = null;
        Long long0 = l0 == null ? null : l0.b();
        if(l0 != null) {
            float0 = l0.a();
        }
        this(view0, s, y0, c0, long0, float0, z);
    }

    public u1(View view0, String s, y y0, c c0, Long long0, Float float0, boolean z) {
        static final class a extends Lambda implements U7.l {
            final u1 a;
            final c b;

            public a(u1 u10, c c0) {
                this.a = u10;
                this.b = c0;
                super(1);
            }

            public final void a(float f) {
                if(f > 0.0f) {
                    k k0 = u1.a(this.a);
                    if(k0 != null) {
                        k0.a();
                    }
                    u1.a(this.a, null);
                    this.b.c().c();
                }
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((Number)object0).floatValue());
                return L.INSTANCE;
            }
        }


        public static final class b extends Lambda implements U7.l {
            final j0 a;
            final u1 b;
            final c c;

            public b(j0 j00, u1 u10, c c0) {
                this.a = j00;
                this.b = u10;
                this.c = c0;
                super(1);
            }

            public final void a(float f) {
                if(Float.compare(f, j0.a(this.a)) >= 0) {
                    long v = SystemClock.elapsedRealtime();
                    if(u1.c(this.b) <= 0L) {
                        u1.a(this.b, v);
                        return;
                    }
                    if(v - u1.c(this.b) >= u1.b(this.b)) {
                        k k0 = u1.d(this.b);
                        if(k0 != null) {
                            k0.a();
                        }
                        u1.b(this.b, null);
                        this.c.f().c();
                    }
                }
                else {
                    u1.a(this.b, 0L);
                }
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((Number)object0).floatValue());
                return L.INSTANCE;
            }
        }


        public static final class com.kakao.adfit.d.u1.c implements v {
            final u1 a;

            public com.kakao.adfit.d.u1.c(u1 u10, u1 u11) {
                this.a = u10;
                super();
            }

            @Override  // com.kakao.adfit.n.v
            public void a() {
            }

            public void a(Lifecycle.Event lifecycle$Event0) {
                A.checkNotNullParameter(lifecycle$Event0, "next");
                switch(com.kakao.adfit.common.lifecycle.a.a.a[lifecycle$Event0.ordinal()]) {
                    case 1: {
                        u1.a(this.a, true);
                        u1.e(this.a);
                        return;
                    }
                    case 2: {
                        u1.a(this.a, false);
                        u1.e(this.a);
                    }
                }
            }

            @Override  // com.kakao.adfit.n.v
            public void a(k k0) {
                com.kakao.adfit.n.v.a.a(this, k0);
            }

            @Override  // com.kakao.adfit.n.v
            public void a(Object object0) {
                this.a(((Lifecycle.Event)object0));
            }
        }

        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(y0, "lifecycle");
        A.checkNotNullParameter(c0, "event");
        super();
        this.b = view0;
        j0 j00 = new j0(s, view0, (float0 == null ? 0.5f : ((float)float0)), 0.0f, 0L, 24, null);
        this.c = j00;
        this.j = long0 == null ? 1000L : ((long)long0);
        if(!c0.c().b()) {
            this.d = j00.a(new a(this, c0));
        }
        if(!c0.f().b()) {
            this.e = j00.a(new b(j00, this, c0));
        }
        this.f = com.kakao.adfit.common.lifecycle.a.a(y0, new com.kakao.adfit.d.u1.c(this, this));
        this.g = k0.a(view0, this);
        if(view0.isAttachedToWindow()) {
            this.onViewAttachedToWindow(view0);
            if(view0.getVisibility() == 0) {
                view0.invalidate();
            }
        }
    }

    public static final k a(u1 u10) {
        return u10.d;
    }

    public static final void a(u1 u10, long v) {
        u10.k = v;
    }

    public static final void a(u1 u10, k k0) {
        u10.d = k0;
    }

    public static final void a(u1 u10, boolean z) {
        u10.l = z;
    }

    private final boolean a(View view0) {
        while(view0.getVisibility() == 0 && view0.getAlpha() > 0.0f) {
            ViewParent viewParent0 = view0.getParent();
            view0 = viewParent0 instanceof View ? ((View)viewParent0) : null;
            if(view0 == null) {
                return true;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    public static final long b(u1 u10) {
        return u10.j;
    }

    public static final void b(u1 u10, k k0) {
        u10.e = k0;
    }

    @Override  // com.kakao.adfit.d.t1
    public void b() {
        k k0 = this.d;
        if(k0 != null) {
            k0.a();
        }
        this.d = null;
        k k1 = this.e;
        if(k1 != null) {
            k1.a();
        }
        this.e = null;
        k k2 = this.f;
        if(k2 != null) {
            k2.a();
        }
        this.f = null;
        k k3 = this.g;
        if(k3 != null) {
            k3.a();
        }
        this.g = null;
        k k4 = this.h;
        if(k4 != null) {
            k4.a();
        }
        this.h = null;
        k k5 = this.i;
        if(k5 != null) {
            k5.a();
        }
        this.i = null;
        this.c.a(false);
    }

    public static final long c(u1 u10) {
        return u10.k;
    }

    public static final k d(u1 u10) {
        return u10.e;
    }

    public final j0 d() {
        return this.c;
    }

    private final void e() {
        if(this.a()) {
            this.c.a(this.l && this.m && this.n && this.o);
        }
    }

    public static final void e(u1 u10) {
        u10.e();
    }

    private static final void f(u1 u10) {
        A.checkNotNullParameter(u10, "this$0");
        u10.e();
    }

    public static void g(u1 u10) {
        u1.f(u10);
    }

    @Override  // android.view.ViewTreeObserver$OnPreDrawListener
    public boolean onPreDraw() {
        if(this.m) {
            boolean z = this.a(this.b);
            if(z != this.n) {
                this.n = z;
                if(z) {
                    D d0 = new D(this);
                    this.b.post(d0);
                    return true;
                }
                this.e();
            }
        }
        return true;
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view0) {
        A.checkNotNullParameter(view0, "v");
        this.m = true;
        this.n = false;
        this.o = view0.hasWindowFocus();
        k k0 = this.h;
        if(k0 != null) {
            k0.a();
        }
        this.h = k0.a(view0, this);
        k k1 = this.i;
        if(k1 != null) {
            k1.a();
        }
        this.i = k0.a(view0, this);
        this.e();
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view0) {
        A.checkNotNullParameter(view0, "v");
        this.m = false;
        this.n = false;
        this.o = false;
        k k0 = this.h;
        if(k0 != null) {
            k0.a();
        }
        this.h = null;
        k k1 = this.i;
        if(k1 != null) {
            k1.a();
        }
        this.i = null;
        this.e();
    }

    @Override  // android.view.ViewTreeObserver$OnWindowFocusChangeListener
    public void onWindowFocusChanged(boolean z) {
        if(this.m && this.o != z) {
            this.o = z;
            this.e();
        }
    }
}

