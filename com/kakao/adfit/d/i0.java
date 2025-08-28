package com.kakao.adfit.d;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.A;
import org.json.JSONObject;

public abstract class i0 implements v {
    private final Context a;
    private final u b;
    private final h0 c;
    private l0 d;
    private Drawable e;
    private final int f;
    private final int g;
    private final String h;
    private final Integer i;

    public i0(Context context0, u u0, h0 h00) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(u0, "view");
        A.checkNotNullParameter(h00, "imageAd");
        super();
        this.a = context0;
        this.b = u0;
        this.c = h00;
        this.d = l0.b;
        this.f = h00.e().d();
        this.g = h00.e().a();
        k r0$k0 = h00.c();
        Integer integer0 = null;
        this.h = r0$k0 == null ? null : r0$k0.c();
        k r0$k1 = h00.c();
        if(r0$k1 != null) {
            JSONObject jSONObject0 = r0$k1.a();
            if(jSONObject0 != null) {
                String s = jSONObject0.optString("color");
                if(s != null) {
                    integer0 = this.a(s);
                }
            }
        }
        this.i = integer0;
        this.g();
    }

    private final Integer a(String s) {
        try {
            return Color.parseColor(s);
        }
        catch(Exception unused_ex) {
            return null;
        }
    }

    @Override  // com.kakao.adfit.d.v
    public l0 a() {
        return this.d;
    }

    public void a(Drawable drawable0) {
        this.e = drawable0;
    }

    public void a(l0 l00) {
        A.checkNotNullParameter(l00, "<set-?>");
        this.d = l00;
    }

    @Override  // com.kakao.adfit.d.b0
    public String b() {
        return this.h;
    }

    @Override  // com.kakao.adfit.d.t
    public int c() {
        return this.g;
    }

    @Override  // com.kakao.adfit.d.b0
    public Integer d() {
        return this.i;
    }

    @Override  // com.kakao.adfit.d.t
    public int e() {
        return this.f;
    }

    @Override  // com.kakao.adfit.d.v
    public void f() {
        if(this.a() != l0.d) {
            return;
        }
        this.a(l0.b);
        this.g();
        if(this.a() == l0.b) {
            this.b.d();
        }
    }

    private final void g() {
        public static final class a implements c {
            final h0 a;
            final i0 b;

            public a(h0 h00, i0 i00, i0 i01) {
                this.a = h00;
                this.b = i00;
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
                BitmapDrawable bitmapDrawable0 = new BitmapDrawable(this.b.s().getResources(), bitmap0);
                this.b.a(bitmapDrawable0);
                this.b.a(l0.c);
                this.b.t().updateImageAdImage();
                this.b.t().d();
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
                this.b.a(l0.d);
                this.b.t().d();
            }
        }

        h0 h00 = this.c;
        Context context0 = this.a;
        Bitmap bitmap0 = h00.d();
        if(bitmap0 != null) {
            this.a(new BitmapDrawable(this.s().getResources(), bitmap0));
            this.a(l0.c);
            this.t().updateImageAdImage();
            this.t().d();
            return;
        }
        String s = h00.e().c();
        v0 v00 = h00.f();
        if(v00 == null) {
            v00 = new v0(context0, s);
            h00.a(v00);
        }
        v00.a(s, new a(h00, this, this));
    }

    @Override  // com.kakao.adfit.d.t
    public Drawable l() {
        return this.e;
    }

    @Override  // com.kakao.adfit.d.r
    public void n() {
    }

    @Override  // com.kakao.adfit.d.r
    public void p() {
        this.u();
    }

    @Override  // com.kakao.adfit.d.r
    public void r() {
    }

    public final Context s() {
        return this.a;
    }

    public final u t() {
        return this.b;
    }

    public abstract void u();

    @Override  // com.kakao.adfit.d.r
    public void x() {
    }
}

