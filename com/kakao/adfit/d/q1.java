package com.kakao.adfit.d;

import android.content.Context;
import android.graphics.Bitmap;
import com.kakao.adfit.a.c;
import kotlin.jvm.internal.A;

public final class q1 extends o {
    private final k b;
    private final c c;
    private final f d;
    private Bitmap e;
    private v0 f;

    public q1(Context context0, l r0$l0, k r0$k0, c c0) {
        public static final class a implements com.kakao.adfit.d.v0.c {
            final q1 a;

            public a(q1 q10) {
                this.a = q10;
                super();
            }

            @Override  // com.kakao.adfit.d.v0$c
            public void a(String s) {
                com.kakao.adfit.d.v0.c.a.a(this, s);
            }

            @Override  // com.kakao.adfit.d.v0$c
            public void a(String s, Bitmap bitmap0) {
                A.checkNotNullParameter(s, "url");
                A.checkNotNullParameter(bitmap0, "image");
                this.a.a(bitmap0);
                this.a.a(null);
            }

            @Override  // com.kakao.adfit.d.v0$c
            public void a(String s, com.kakao.adfit.n.k k0) {
                A.checkNotNullParameter(s, "url");
                A.checkNotNullParameter(k0, "loadingDisposer");
            }

            @Override  // com.kakao.adfit.d.v0$c
            public void a(String s, Exception exception0) {
                A.checkNotNullParameter(s, "url");
                A.checkNotNullParameter(exception0, "e");
            }
        }

        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(r0$l0, "video");
        A.checkNotNullParameter(c0, "event");
        super();
        this.b = r0$k0;
        this.c = c0;
        this.d = x0.x.a(r0$l0);
        if(this.f() == null) {
            b x0$b0 = this.e().b();
            if(x0$b0 != null) {
                String s = x0$b0.b();
                if(s != null) {
                    v0 v00 = this.d();
                    if(v00 == null) {
                        v00 = new v0(context0, s);
                        this.a(v00);
                    }
                    v00.a(s, new a(this));
                }
            }
        }
    }

    public q1(Context context0, m r0$m0, c c0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(r0$m0, "expandable");
        A.checkNotNullParameter(c0, "event");
        this(context0, r0$m0.c(), r0$m0.b(), c0);
    }

    @Override  // com.kakao.adfit.d.o
    public c a() {
        return this.c;
    }

    public final void a(Bitmap bitmap0) {
        this.e = bitmap0;
    }

    public final void a(v0 v00) {
        this.f = v00;
    }

    public final k c() {
        return this.b;
    }

    public final v0 d() {
        return this.f;
    }

    public final f e() {
        return this.d;
    }

    public final Bitmap f() {
        return this.e;
    }
}

