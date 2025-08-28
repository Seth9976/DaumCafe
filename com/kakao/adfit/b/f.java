package com.kakao.adfit.b;

import Ab.k;
import U7.a;
import U7.l;
import U7.q;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.State;
import com.kakao.adfit.a.n;
import com.kakao.adfit.ads.AdError;
import com.kakao.adfit.ads.AdListener;
import com.kakao.adfit.n.g;
import com.kakao.adfit.n.h0;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.text.T;

public final class f {
    private final c a;
    private final b b;
    private e c;
    private final g d;
    private final i e;
    private final h f;
    private final Handler g;
    private final Runnable h;
    private long i;
    private long j;
    private h0 k;

    public f(c c0, b b0) {
        static final class com.kakao.adfit.b.f.i extends Lambda implements a {
            final f a;

            public com.kakao.adfit.b.f.i(f f0) {
                this.a = f0;
                super(0);
            }

            public final void a() {
                f.c(this.a);
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }


        static final class j extends Lambda implements a {
            final f a;

            public j(f f0) {
                this.a = f0;
                super(0);
            }

            public final void a() {
                f.c(this.a);
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }

        A.checkNotNullParameter(c0, "view");
        A.checkNotNullParameter(b0, "config");
        super();
        this.a = c0;
        this.b = b0;
        this.d = new g(new j(this));
        this.e = new i();
        this.f = new h(new com.kakao.adfit.b.f.i(this));
        this.g = new Handler(Looper.getMainLooper());
        this.h = new k(this, 24);
    }

    public f(c c0, b b0, int v, s s0) {
        if((v & 2) != 0) {
            b0 = new b(c0);
        }
        this(c0, b0);
    }

    private final void a(e e0, a a0) {
        static final class com.kakao.adfit.b.f.a extends Lambda implements a {
            final f a;
            final a b;

            public com.kakao.adfit.b.f.a(f f0, a a0) {
                this.a = f0;
                this.b = a0;
                super(0);
            }

            public final void a() {
                f.a(this.a, null);
                this.b.invoke();
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }

        h0 h00 = this.k;
        if(h00 != null) {
            h00.d();
        }
        com.kakao.adfit.b.f.a f$a0 = new com.kakao.adfit.b.f.a(this, a0);
        h0 h01 = this.a.a(e0, f$a0);
        this.k = h01;
        if(this.f.a() && this.d.d()) {
            h01.c();
        }
    }

    public static final void a(f f0, h0 h00) {
        f0.k = h00;
    }

    public static void a(f f0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = false;
        }
        f0.a(z);
    }

    private final void a(boolean z) {
        public static final class com.kakao.adfit.b.f.c extends Lambda implements l {
            final f a;
            final String b;

            public com.kakao.adfit.b.f.c(f f0, String s) {
                this.a = f0;
                this.b = s;
                super(1);
            }

            public final void a(com.kakao.adfit.a.j j0) {
                A.checkNotNullParameter(j0, "it");
                Object object0 = j0.a().get(0);
                n n0 = j0.d();
                com.kakao.adfit.n.f.a(("Receive a banner ad: " + ((com.kakao.adfit.b.a)object0).c()));
                this.a.f.d(false);
                String s = ((com.kakao.adfit.b.a)object0).c();
                String s1 = ((com.kakao.adfit.b.a)object0).b();
                d a$d0 = ((com.kakao.adfit.b.a)object0).d();
                Context context0 = f.b(this.a).a().getApplicationContext();
                A.checkNotNullExpressionValue(context0, "view.context.applicationContext");
                com.kakao.adfit.a.c c0 = new com.kakao.adfit.a.c(context0, ((com.kakao.adfit.b.a)object0), null, 4, null);
                e e0 = new e(this.b, s, s1, a$d0, c0, n0);
                Long long0 = n0 == null ? null : n0.a();
                if(long0 != null && ((long)long0) > 0L) {
                    com.kakao.adfit.b.j.a.a(this.b, e0, ((long)long0));
                    com.kakao.adfit.a.c c1 = e0.c();
                    c1.f().b(new com.kakao.adfit.b.f.f(this.b, e0));
                    c1.d().b(new com.kakao.adfit.b.f.g(this.b, e0));
                }
                this.a.c = e0;
                if(e0.e() != null) {
                    this.a.a(((long)e0.e()));
                }
                this.a.b(e0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((com.kakao.adfit.a.j)object0));
                return L.INSTANCE;
            }
        }


        static final class com.kakao.adfit.b.f.d extends Lambda implements a {
            final f a;

            public com.kakao.adfit.b.f.d(f f0) {
                this.a = f0;
                super(0);
            }

            public final void a() {
                this.a.a(true);
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }


        static final class com.kakao.adfit.b.f.e extends Lambda implements l {
            final f a;

            public com.kakao.adfit.b.f.e(f f0) {
                this.a = f0;
                super(1);
            }

            public final void a(com.kakao.adfit.a.h h0) {
                A.checkNotNullParameter(h0, "it");
                com.kakao.adfit.n.f.a(("Request a banner ad: " + h0.q()));
                this.a.f.d(true);
                long v = SystemClock.elapsedRealtime();
                this.a.i = v;
                f.b(this.a, 0L);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((com.kakao.adfit.a.h)object0));
                return L.INSTANCE;
            }
        }


        static final class com.kakao.adfit.b.f.f extends Lambda implements a {
            final String a;
            final e b;

            public com.kakao.adfit.b.f.f(String s, e e0) {
                this.a = s;
                this.b = e0;
                super(0);
            }

            public final void a() {
                com.kakao.adfit.b.j.a.a(this.a, this.b);
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }


        static final class com.kakao.adfit.b.f.g extends Lambda implements a {
            final String a;
            final e b;

            public com.kakao.adfit.b.f.g(String s, e e0) {
                this.a = s;
                this.b = e0;
                super(0);
            }

            public final void a() {
                com.kakao.adfit.b.j.a.a(this.a, this.b);
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }


        static final class com.kakao.adfit.b.f.h extends Lambda implements q {
            final f a;

            public com.kakao.adfit.b.f.h(f f0) {
                this.a = f0;
                super(3);
            }

            public final void a(int v, String s, n n0) {
                A.checkNotNullParameter(s, "message");
                com.kakao.adfit.n.f.a(("Failed to receive a banner ad: " + v + ", " + s));
                this.a.f.d(false);
                this.a.a(null, v, s);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.a(((Number)object0).intValue(), ((String)object1), ((n)object2));
                return L.INSTANCE;
            }
        }

        if(!this.f.a()) {
            return;
        }
        if(this.g() > 0L && !this.h()) {
            this.o();
            return;
        }
        if(this.c != null) {
            if(this.e() <= 0L) {
                return;
            }
            if(this.j <= 0L) {
                return;
            }
            if(!z) {
                if(this.k == null) {
                    e e0 = this.c;
                    A.checkNotNull(e0);
                    this.a(e0, new com.kakao.adfit.b.f.d(this));
                }
                return;
            }
        }
        else if(this.f() > 0) {
            Context context0 = this.a.a();
            Activity activity0 = context0 instanceof Activity ? ((Activity)context0) : null;
            if(activity0 != null) {
                if(activity0 instanceof F) {
                    Lifecycle.State lifecycle$State0 = ((F)activity0).getLifecycle().getCurrentState();
                    A.checkNotNullExpressionValue(lifecycle$State0, "activity.lifecycle.currentState");
                    if(!lifecycle$State0.isAtLeast(Lifecycle.State.STARTED)) {
                        com.kakao.adfit.n.f.e(("Activity is not started. [clientId = " + this.b.k() + "] [activity = " + activity0.getClass().getName() + "] [state = " + lifecycle$State0 + ']'));
                        com.kakao.adfit.n.f.b("AdFit publisher should call \"pause()\" API when \"BannerAdView\" is running in the background.");
                        this.n();
                        return;
                    }
                }
                else if(!com.kakao.adfit.n.b.a.a(activity0)) {
                    com.kakao.adfit.n.f.e(("Activity is not started. [clientId = " + this.b.k() + "] [activity = " + activity0.getClass().getName() + ']'));
                    com.kakao.adfit.n.f.b("AdFit publisher should call \"pause()\" API when \"BannerAdView\" is running in the background.");
                    this.n();
                    return;
                }
            }
        }
        String s = this.b.k();
        if(s != null && !T.isBlank(s)) {
            com.kakao.adfit.b.j.a j$a0 = com.kakao.adfit.b.j.a.a(s);
            if(j$a0 != null) {
                com.kakao.adfit.n.f.a((j$a0.b() + " is cached."));
                this.i = SystemClock.elapsedRealtime();
                this.j = 0L;
                e e1 = j$a0.a();
                this.c = e1;
                if(e1.e() != null) {
                    this.a(((long)e1.e()));
                }
                this.b(e1);
                return;
            }
            com.kakao.adfit.n.f.c("Request Banner AD");
            this.a(this.f() + 1);
            com.kakao.adfit.b.f.e f$e0 = new com.kakao.adfit.b.f.e(this);
            com.kakao.adfit.b.f.h f$h0 = new com.kakao.adfit.b.f.h(this);
            com.kakao.adfit.b.f.c f$c0 = new com.kakao.adfit.b.f.c(this, s);
            this.e.a(this.b, 1, f$e0, f$c0, f$h0);
            return;
        }
        this.a(null, AdError.UNKNOWN_CLIENT_ID, "\"clientId\" is null");
    }

    public void a() {
        String s = this.c();
        if(s != null && !T.isBlank(s)) {
            if(!this.f.b()) {
                this.f.b(true);
            }
            return;
        }
        String s1 = AdError.UNKNOWN_CLIENT_ID.toString();
        A.checkNotNullExpressionValue(s1, "UNKNOWN_CLIENT_ID.toString()");
        com.kakao.adfit.n.f.b(s1);
    }

    public void a(int v) {
        this.b.b(v);
    }

    public void a(long v) {
        this.b.a(v);
    }

    public void a(AdListener adListener0) {
        this.b.a(adListener0);
    }

    public void a(e e0) {
        A.checkNotNullParameter(e0, "bannerAd");
        e0.c().a().c();
        this.b.n();
    }

    public void a(e e0, int v, String s) {
        A.checkNotNullParameter(s, "message");
        if(e0 != null) {
            com.kakao.adfit.b.j.a.a(e0.a(), e0);
        }
        this.b.a(v);
        this.j = this.e() + this.i;
        this.o();
    }

    public void a(e e0, AdError adError0, String s) {
        A.checkNotNullParameter(adError0, "error");
        A.checkNotNullParameter(s, "message");
        this.a(e0, adError0.getErrorCode(), s);
    }

    public void a(String s) {
        this.b.a(s);
    }

    public void a(String s, String s1) {
        this.b.a(s, s1);
    }

    public static final c b(f f0) {
        return f0.a;
    }

    public static final void b(f f0, long v) {
        f0.j = v;
    }

    public String b() {
        return this.b.k();
    }

    public void b(int v) {
        this.b.c(v);
    }

    public void b(e e0) {
        A.checkNotNullParameter(e0, "bannerAd");
        this.a.a(e0);
    }

    public void b(boolean z) {
        this.b.a(z);
    }

    public static final void c(f f0) {
        f0.k();
    }

    public String c() {
        return this.b.h();
    }

    public void c(e e0) {
        static final class com.kakao.adfit.b.f.b extends Lambda implements a {
            final f a;
            final e b;

            public com.kakao.adfit.b.f.b(f f0, e e0) {
                this.a = f0;
                this.b = e0;
                super(0);
            }

            public final void a() {
                this.a.d(this.b);
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }

        A.checkNotNullParameter(e0, "bannerAd");
        e0.c().e().c();
        this.b.o();
        this.a(e0, new com.kakao.adfit.b.f.b(this, e0));
    }

    private static final void d(f f0) {
        A.checkNotNullParameter(f0, "this$0");
        f.a(f0, false, 1, null);
    }

    public Bundle d() {
        return this.b.l();
    }

    public void d(e e0) {
        A.checkNotNullParameter(e0, "bannerAd");
        e0.c().f().c();
        this.j = this.e() + SystemClock.elapsedRealtime();
        this.o();
    }

    public long e() {
        return this.b.e();
    }

    public int f() {
        return this.b.b();
    }

    private final long g() {
        return this.j - SystemClock.elapsedRealtime();
    }

    public boolean h() {
        return this.b.j();
    }

    public void i() {
        boolean z = this.a.c();
        if(this.d.c() == z) {
            return;
        }
        this.d.a(z);
        if(z) {
            boolean z1 = this.a.g();
            this.d.e(z1);
            boolean z2 = this.a.h();
            this.d.f(z2);
            boolean z3 = this.a.b();
            this.d.d(z3);
            boolean z4 = this.a.d() > 0 && this.a.e() > 0;
            this.d.c(z4);
        }
    }

    public void j() {
        boolean z = this.a.d() > 0 && this.a.e() > 0;
        this.d.c(z);
    }

    private final void k() {
        if(this.f.a()) {
            this.o();
        }
        else {
            this.q();
        }
        if(!this.f.a() || !this.d.d()) {
            h0 h01 = this.k;
            if(h01 != null) {
                h01.d();
            }
        }
        else {
            h0 h00 = this.k;
            if(h00 != null) {
                h00.c();
            }
        }
    }

    public void l() {
        boolean z = this.a.g();
        this.d.e(z);
    }

    public void m() {
        boolean z = this.a.b();
        this.d.d(z);
    }

    public void n() {
        this.f.c(true);
    }

    private final void o() {
        this.g.removeCallbacks(this.h);
        long v = Math.max(this.g(), 0L);
        this.g.postDelayed(this.h, v);
    }

    public void p() {
        this.f.c(false);
    }

    private final void q() {
        this.g.removeCallbacks(this.h);
    }

    public void r() {
        if(!this.f.e()) {
            this.f.e(true);
            this.a.f();
        }
    }
}

