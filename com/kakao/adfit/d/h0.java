package com.kakao.adfit.d;

import android.content.Context;
import android.graphics.Bitmap;
import com.kakao.adfit.a.c;
import kotlin.jvm.internal.A;

public final class h0 extends o {
    private final d b;
    private final k c;
    private final c d;
    private v0 e;
    private Bitmap f;

    public h0(Context context0, d r0$d0, k r0$k0, c c0) {
        public static final class a implements com.kakao.adfit.d.v0.c {
            final h0 a;

            public a(h0 h00) {
                this.a = h00;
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
        A.checkNotNullParameter(r0$d0, "imageAd");
        A.checkNotNullParameter(c0, "event");
        super();
        this.b = r0$d0;
        this.c = r0$k0;
        this.d = c0;
        if(this.d() == null) {
            String s = this.e().c();
            v0 v00 = this.f();
            if(v00 == null) {
                v00 = new v0(context0, s);
                this.a(v00);
            }
            v00.a(s, new a(this));
        }
    }

    public h0(Context context0, e r0$e0, c c0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(r0$e0, "expandable");
        A.checkNotNullParameter(c0, "event");
        this(context0, r0$e0.c(), r0$e0.b(), c0);
    }

    @Override  // com.kakao.adfit.d.o
    public c a() {
        return this.d;
    }

    public final void a(Bitmap bitmap0) {
        this.f = bitmap0;
    }

    public final void a(v0 v00) {
        this.e = v00;
    }

    public final k c() {
        return this.c;
    }

    public final Bitmap d() {
        return this.f;
    }

    public final d e() {
        return this.b;
    }

    public final v0 f() {
        return this.e;
    }
}

