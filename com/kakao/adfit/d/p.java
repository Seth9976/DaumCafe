package com.kakao.adfit.d;

import android.content.Context;
import com.kakao.adfit.a.c;
import com.kakao.adfit.a.d;
import com.kakao.adfit.a.e;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class p {
    public static final p a;

    static {
        p.a = new p();
    }

    private p() {
        super();
    }

    private final c a(Context context0, String s, String s1, r0 r00, e e0, d d0) {
        static final class a extends Lambda implements U7.a {
            final Context a;
            final String b;
            final String c;

            public a(Context context0, String s, String s1) {
                this.a = context0;
                this.b = s;
                this.c = s1;
                super(0);
            }

            public final void a() {
                m1.b.a(this.a, this.b).b(this.c);
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }


        static final class b extends Lambda implements U7.a {
            final Context a;
            final String b;
            final String c;

            public b(Context context0, String s, String s1) {
                this.a = context0;
                this.b = s;
                this.c = s1;
                super(0);
            }

            public final void a() {
                m1.b.a(this.a, this.b).a(this.c);
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }


        static final class com.kakao.adfit.d.p.c extends Lambda implements U7.a {
            final Context a;
            final String b;
            final String c;

            public com.kakao.adfit.d.p.c(Context context0, String s, String s1) {
                this.a = context0;
                this.b = s;
                this.c = s1;
                super(0);
            }

            public final void a() {
                m1.b.a(this.a, this.b).c(this.c);
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }


        static final class com.kakao.adfit.d.p.d extends Lambda implements U7.a {
            final Context a;
            final String b;
            final String c;

            public com.kakao.adfit.d.p.d(Context context0, String s, String s1) {
                this.a = context0;
                this.b = s;
                this.c = s1;
                super(0);
            }

            public final void a() {
                m1.b.b(this.a, this.b).b(this.c);
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }


        static final class com.kakao.adfit.d.p.e extends Lambda implements U7.a {
            final Context a;
            final String b;
            final String c;

            public com.kakao.adfit.d.p.e(Context context0, String s, String s1) {
                this.a = context0;
                this.b = s;
                this.c = s1;
                super(0);
            }

            public final void a() {
                m1.b.b(this.a, this.b).a(this.c);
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
                m1.b.b(this.a, this.b).c(this.c);
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }

        c c0 = new c(context0, e0, d0);
        if(!r00.C()) {
            c0.e().b(new a(context0, s, s1));
            c0.c().b(new b(context0, s, s1));
            c0.f().b(new com.kakao.adfit.d.p.c(context0, s, s1));
            return c0;
        }
        c0.e().b(new com.kakao.adfit.d.p.d(context0, s, s1));
        c0.c().b(new com.kakao.adfit.d.p.e(context0, s, s1));
        c0.f().b(new f(context0, s, s1));
        return c0;
    }

    public final o a(Context context0, String s, String s1, r0 r00, com.kakao.adfit.d.r0.c r0$c0, d d0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "adUnitId");
        A.checkNotNullParameter(s1, "id");
        A.checkNotNullParameter(r00, "nativeAd");
        if(r0$c0 == null) {
            return null;
        }
        c c0 = this.a(context0, s, s1, r00, r0$c0.a(), d0);
        if(r0$c0 instanceof m) {
            return new q1(context0, ((m)r0$c0), c0);
        }
        if(r0$c0 instanceof com.kakao.adfit.d.r0.e) {
            return new h0(context0, ((com.kakao.adfit.d.r0.e)r0$c0), c0);
        }
        return r0$c0 instanceof i ? new p0(context0, ((i)r0$c0), c0) : null;
    }
}

