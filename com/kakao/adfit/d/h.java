package com.kakao.adfit.d;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.lifecycle.Lifecycle.Event;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.y;
import com.google.common.base.z;
import com.kakao.adfit.a.n;
import com.kakao.adfit.ads.AdError;
import com.kakao.adfit.ads.OnPrivateAdEventListener;
import com.kakao.adfit.ads.R.id;
import com.kakao.adfit.ads.talk.TalkNativeAdBinder.AdClickListener;
import com.kakao.adfit.ads.talk.TalkNativeAdBinder;
import com.kakao.adfit.n.d0;
import com.kakao.adfit.n.g;
import com.kakao.adfit.n.k;
import com.kakao.adfit.n.v;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.text.T;

public final class h {
    public static final class a {
        private a() {
            super();
        }

        public a(s s0) {
            this();
        }
    }

    public interface b {
        Context a();

        void a(TalkNativeAdBinder arg1, y arg2);
    }

    public abstract class c {
        public static final int[] a;

        static {
            int[] arr_v = new int[Lifecycle.Event.values().length];
            try {
                arr_v[Lifecycle.Event.ON_START.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[Lifecycle.Event.ON_STOP.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[Lifecycle.Event.ON_DESTROY.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            c.a = arr_v;
        }
    }

    private final String a;
    private final b b;
    private final t0 c;
    private final f d;
    private TalkNativeAdBinder e;
    private U7.a f;
    private OnPrivateAdEventListener g;
    private final Handler h;
    private String i;
    private c1 j;
    private long k;
    private long l;
    private long m;
    private final g n;
    private final y0 o;
    private final com.kakao.adfit.d.b p;
    private final y q;
    public static final a r;

    static {
        h.r = new a(null);
    }

    public h(String s, b h$b0) {
        static final class d extends Lambda implements U7.a {
            public static final d a;

            static {
                d.a = new d();
            }

            public d() {
                super(0);
            }

            // 去混淆评级： 低(20)
            public final Boolean a() {
                return com.kakao.adfit.n.b.a.b() || com.kakao.adfit.n.b.a.a();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.a();
            }
        }


        public static final class e implements v {
            final h a;

            public e(h h0) {
                this.a = h0;
                super();
            }

            @Override  // com.kakao.adfit.n.v
            public void a() {
            }

            public void a(Lifecycle.Event lifecycle$Event0) {
                A.checkNotNullParameter(lifecycle$Event0, "next");
                switch(c.a[lifecycle$Event0.ordinal()]) {
                    case 1: {
                        h.f(this.a);
                        return;
                    }
                    case 2: {
                        h.e(this.a);
                        return;
                    }
                    case 3: {
                        this.a.b();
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


        static final class i extends Lambda implements U7.a {
            final h a;

            public i(h h0) {
                this.a = h0;
                super(0);
            }

            public final void a() {
                h.g(this.a);
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }


        static final class com.kakao.adfit.d.h.k extends Lambda implements U7.a {
            final h a;

            public com.kakao.adfit.d.h.k(h h0) {
                this.a = h0;
                super(0);
            }

            public final void a() {
                h.g(this.a);
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }

        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(h$b0, "view");
        super();
        this.a = s;
        this.b = h$b0;
        t0 t00 = new t0(this.e());
        t00.a(d.a);
        this.c = t00;
        this.d = new f(s, t00, false, 4, null);
        this.h = new Handler(Looper.getMainLooper(), new com.kakao.adfit.d.A(this));
        this.n = new g(new com.kakao.adfit.d.h.k(this));
        this.o = new y0(new i(this));
        com.kakao.adfit.d.b b0 = new com.kakao.adfit.d.b(this.e());
        this.p = b0;
        y y0 = b0.getLifecycle();
        com.kakao.adfit.common.lifecycle.a.a(y0, new e(this));
        this.q = y0;
    }

    public static final t0 a(h h0) {
        return h0.c;
    }

    private final void a(long v) {
        this.h.removeMessages(200);
        this.h.sendEmptyMessageDelayed(200, v);
    }

    private static final void a(h h0, com.kakao.adfit.d.g.a g$a0, boolean z) {
        A.checkNotNullParameter(h0, "this$0");
        if(h0.o.b()) {
            return;
        }
        h0.a(g$a0.a(), h0.q, z, g$a0.b() + " is cached.");
    }

    private final void a(n1 n10, y y0, boolean z, String s) {
        static final class com.kakao.adfit.d.h.g extends Lambda implements U7.a {
            final h a;

            public com.kakao.adfit.d.h.g(h h0) {
                this.a = h0;
                super(0);
            }

            public final void a() {
                h.h(this.a);
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }


        public static final class com.kakao.adfit.d.h.h implements AdClickListener {
            final U7.a a;

            public com.kakao.adfit.d.h.h(U7.a a0) {
                this.a = a0;
                super();
            }

            @Override  // com.kakao.adfit.ads.talk.TalkNativeAdBinder$AdClickListener
            public void onAdClicked(TalkNativeAdBinder talkNativeAdBinder0) {
                A.checkNotNullParameter(talkNativeAdBinder0, "binder");
                this.a.invoke();
            }
        }

        if(this.o.b()) {
            return;
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        z.z(stringBuilder0, this.a, " loading is finished. ", s, " [elapsed = ");
        stringBuilder0.append(this.h());
        stringBuilder0.append("ms]");
        com.kakao.adfit.n.f.a(stringBuilder0.toString());
        if(z) {
            if(!this.m()) {
                return;
            }
            this.c();
        }
        k1 k10 = new k1(this.e(), n10, new com.kakao.adfit.d.h.g(this));
        U7.a a0 = this.f;
        if(a0 != null) {
            k10.setAdClickListener(new com.kakao.adfit.d.h.h(a0));
        }
        k10.setPrivateAdEventListener(this.g);
        this.e = k10;
        if(this.l()) {
            this.b.a(k10, y0);
        }
    }

    private static final boolean a(h h0, Message message0) {
        A.checkNotNullParameter(h0, "this$0");
        A.checkNotNullParameter(message0, "it");
        switch(message0.what) {
            case 100: {
                h0.s();
                return true;
            }
            case 200: {
                h0.o();
                return true;
            }
            default: {
                return true;
            }
        }
    }

    public final void a() {
        TalkNativeAdBinder talkNativeAdBinder0 = this.e;
        if(talkNativeAdBinder0 != null) {
            talkNativeAdBinder0.block();
        }
    }

    public final void a(int v, int v1) {
        this.n.c(v > 0 && v1 > 0);
    }

    public final void a(int v, Object object0) {
        if(v == id.adfit_private && (object0 == null || object0 instanceof OnPrivateAdEventListener)) {
            this.g = (OnPrivateAdEventListener)object0;
            TalkNativeAdBinder talkNativeAdBinder0 = this.e;
            if(talkNativeAdBinder0 != null) {
                talkNativeAdBinder0.setPrivateAdEventListener(((OnPrivateAdEventListener)object0));
            }
        }
    }

    public final void a(U7.a a0) {
        public static final class j implements AdClickListener {
            final U7.a a;

            public j(U7.a a0) {
                this.a = a0;
                super();
            }

            @Override  // com.kakao.adfit.ads.talk.TalkNativeAdBinder$AdClickListener
            public void onAdClicked(TalkNativeAdBinder talkNativeAdBinder0) {
                A.checkNotNullParameter(talkNativeAdBinder0, "binder");
                this.a.invoke();
            }
        }

        this.f = a0;
        TalkNativeAdBinder talkNativeAdBinder0 = this.e;
        if(talkNativeAdBinder0 != null) {
            if(a0 == null) {
                talkNativeAdBinder0.setAdClickListener(null);
                return;
            }
            talkNativeAdBinder0.setAdClickListener(new j(a0));
        }
    }

    public final void a(String s) {
        this.i = s;
    }

    public final void a(String s, String s1) {
        this.c.a(s, s1);
    }

    public final void a(boolean z) {
        this.n.a(z);
    }

    public static boolean b(h h0, Message message0) {
        return h.a(h0, message0);
    }

    public final void b() {
        if(this.o.b()) {
            return;
        }
        this.o.b(true);
        this.p.a();
        TalkNativeAdBinder talkNativeAdBinder0 = this.e;
        if(talkNativeAdBinder0 != null) {
            talkNativeAdBinder0.unbind();
        }
        this.e = null;
        com.kakao.adfit.n.f.c((this.a + " is destroyed."));
    }

    public final void b(boolean z) {
        this.n.e(z);
    }

    private final void c() {
        this.l = 0L;
        this.h.removeMessages(100);
    }

    public final void c(boolean z) {
        this.n.d(z);
    }

    private final void d() {
        this.m = 0L;
        this.h.removeMessages(200);
    }

    public final void d(boolean z) {
        this.n.f(z);
    }

    private final Context e() {
        return this.b.a();
    }

    public static final void e(h h0) {
        h0.p();
    }

    public static final void f(h h0) {
        h0.q();
    }

    public final Bundle f() {
        return this.c.l();
    }

    public static final void g(h h0) {
        h0.r();
    }

    public final String g() {
        return this.e == null ? null : this.e.getFeedbackUrl();
    }

    private final long h() {
        return SystemClock.elapsedRealtime() - this.k;
    }

    public static final void h(h h0) {
        h0.x();
    }

    private final long i() {
        c1 c10 = this.j;
        if(c10 == null) {
            A.throwUninitializedPropertyAccessException("requestCondition");
            c10 = null;
        }
        return c10.d();
    }

    private final long j() {
        c1 c10 = this.j;
        if(c10 == null) {
            A.throwUninitializedPropertyAccessException("requestCondition");
            c10 = null;
        }
        return c10.f();
    }

    // 去混淆评级： 低(20)
    public final boolean k() {
        return this.e != null && this.e.isBound();
    }

    private final boolean l() {
        return this.q.getCurrentState().isAtLeast(Lifecycle.State.STARTED);
    }

    private final boolean m() {
        return this.e == null && this.l > 0L;
    }

    private final boolean n() {
        return this.m > 0L && this.i() > 0L;
    }

    public final void o() {
        public static final class com.kakao.adfit.d.h.f implements com.kakao.adfit.d.f.a {
            final h a;
            final String b;
            final boolean c;

            public com.kakao.adfit.d.h.f(h h0, String s, boolean z) {
                this.a = h0;
                this.b = s;
                this.c = z;
                super();
            }

            @Override  // com.kakao.adfit.d.f$a
            public void a() {
            }

            @Override  // com.kakao.adfit.d.f$a
            public void a(int v, String s, n n0) {
                A.checkNotNullParameter(s, "message");
                g1 g10 = new g1(this.a.e(), this.b);
                if(v == AdError.NO_AD.getErrorCode() && n0 != null) {
                    c1 c10 = this.a.j;
                    if(c10 == null) {
                        A.throwUninitializedPropertyAccessException("requestCondition");
                        c10 = null;
                    }
                    c10.a(n0);
                }
                this.a.a(g10, this.a.q, this.c, s);
            }

            @Override  // com.kakao.adfit.d.f$a
            public void a(com.kakao.adfit.d.f.b f$b0, String s) {
                static final class com.kakao.adfit.d.h.f.a extends Lambda implements U7.a {
                    final String a;
                    final String b;

                    public com.kakao.adfit.d.h.f.a(String s, String s1) {
                        this.a = s;
                        this.b = s1;
                        super(0);
                    }

                    public final void a() {
                        com.kakao.adfit.d.g.a.a(this.a, this.b);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.a();
                        return L.INSTANCE;
                    }
                }


                static final class com.kakao.adfit.d.h.f.b extends Lambda implements U7.a {
                    final String a;
                    final String b;

                    public com.kakao.adfit.d.h.f.b(String s, String s1) {
                        this.a = s;
                        this.b = s1;
                        super(0);
                    }

                    public final void a() {
                        com.kakao.adfit.d.g.a.a(this.a, this.b);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.a();
                        return L.INSTANCE;
                    }
                }

                A.checkNotNullParameter(f$b0, "response");
                A.checkNotNullParameter(s, "message");
                String s1 = f$b0.b();
                com.kakao.adfit.d.c c0 = new com.kakao.adfit.d.c(this.a.e(), this.b, s1, f$b0.d(), f$b0.e(), f$b0.c(), false);
                n n0 = f$b0.e();
                c1 c10 = null;
                Long long0 = n0 == null ? null : n0.a();
                if(long0 != null && ((long)long0) > 0L) {
                    com.kakao.adfit.d.g.a.a(this.b, s1, c0, ((long)long0));
                    com.kakao.adfit.a.c c1 = c0.v();
                    c1.f().b(new com.kakao.adfit.d.h.f.a(this.b, s1));
                    c1.d().b(new com.kakao.adfit.d.h.f.b(this.b, s1));
                }
                c1 c11 = this.a.j;
                if(c11 == null) {
                    A.throwUninitializedPropertyAccessException("requestCondition");
                }
                else {
                    c10 = c11;
                }
                c10.a(f$b0.e());
                this.a.a(c0, this.a.q, this.c, s);
            }
        }

        String s = this.i;
        if(s != null && !T.isBlank(s)) {
            if(this.q.getCurrentState() == Lifecycle.State.DESTROYED) {
                com.kakao.adfit.n.f.b((this.a + " owner is destroyed."));
                return;
            }
            if(this.d.a()) {
                com.kakao.adfit.n.f.e((this.a + " loading is already started."));
                return;
            }
            if(!A.areEqual(this.c.k(), s)) {
                this.c.a(s);
                this.j = new c1(this.e(), s);
            }
            boolean z = this.e == null;
            if(!z) {
                if(!this.n() || !this.l()) {
                    return;
                }
                long v = this.m - d0.a.b().a();
                if(v > 0L) {
                    this.a(v);
                    return;
                }
            }
            com.kakao.adfit.n.f.a((this.a + " loading is started."));
            this.k = SystemClock.elapsedRealtime();
            this.c.b(this.c.b() + 1);
            long v1 = this.i();
            this.c.a(v1);
            if(z) {
                this.w();
            }
            else {
                this.d();
            }
            com.kakao.adfit.d.g.a g$a0 = com.kakao.adfit.d.g.a.a(s);
            if(g$a0 != null) {
                Q9.h h0 = new Q9.h(this, g$a0, z, 1);
                this.h.post(h0);
                return;
            }
            com.kakao.adfit.d.h.f h$f0 = new com.kakao.adfit.d.h.f(this, s, z);
            this.d.a(h$f0);
            return;
        }
        com.kakao.adfit.n.f.b("adUnitId is null, Please provide your adUnitId.");
    }

    private final void p() {
        com.kakao.adfit.n.f.c((this.a + " is paused."));
        if(this.c.k() == null) {
            return;
        }
        if(this.n()) {
            this.u();
        }
    }

    private final void q() {
        com.kakao.adfit.n.f.c((this.a + " is resumed."));
        if(this.c.k() == null) {
            return;
        }
        if(this.n()) {
            long v = this.m - d0.a.b().a();
            if(v > 0L) {
                this.a(v);
            }
            else {
                this.o();
            }
        }
        TalkNativeAdBinder talkNativeAdBinder0 = this.e;
        if(talkNativeAdBinder0 != null && !talkNativeAdBinder0.isBound()) {
            this.b.a(talkNativeAdBinder0, this.q);
        }
    }

    private final void r() {
        if(this.n.d() && this.o.a()) {
            this.p.b();
            return;
        }
        this.p.c();
    }

    private final void s() {
        if(!this.m()) {
            return;
        }
        Context context0 = this.e();
        String s = this.c.k();
        A.checkNotNull(s);
        this.a(new g1(context0, s), this.q, true, "Timeout!");
    }

    public final void t() {
        this.o.c(true);
    }

    private final void u() {
        this.h.removeMessages(200);
    }

    public final void v() {
        this.o.c(false);
    }

    private final void w() {
        this.l = d0.a.b().a();
        this.h.removeMessages(100);
        long v = this.j();
        this.h.sendEmptyMessageDelayed(100, v);
    }

    private final void x() {
        long v = this.i();
        if(v <= 0L) {
            return;
        }
        this.m = d0.a.b().a() + v;
        this.a(v);
    }
}

