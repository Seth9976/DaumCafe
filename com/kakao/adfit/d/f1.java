package com.kakao.adfit.d;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.kakao.adfit.a.c;
import com.kakao.adfit.a.n;
import java.util.List;
import kotlin.jvm.internal.A;

public abstract class f1 implements n1 {
    private final String a;
    private final String b;
    private final boolean c;
    private final Drawable d;
    private final int e;
    private final int f;
    private final Rect g;
    private final CharSequence h;
    private final String i;
    private final List j;
    private final String k;
    private final String l;
    private final Long m;
    private final Float n;
    private final boolean o;

    public f1(Context context0, String s, String s1, r0 r00, n n0, d d0, boolean z) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "adUnitId");
        A.checkNotNullParameter(s1, "id");
        A.checkNotNullParameter(r00, "nativeAd");
        A.checkNotNullParameter(d0, "imageAsset");
        super();
        this.a = s;
        this.b = s1;
        this.c = z;
        this.d = new BitmapDrawable(context0.getResources(), d0.b());
        this.e = d0.a().d();
        this.f = d0.a().a();
        j r0$j0 = r00.r();
        Float float0 = null;
        this.g = r0$j0 == null ? null : new Rect(r0$j0.c(), r0$j0.d(), r0$j0.b() + r0$j0.c(), r0$j0.a() + r0$j0.d());
        this.h = r00.d();
        this.i = r00.q();
        this.j = r00.j();
        this.k = r00.c();
        this.l = r00.o();
        this.m = n0 == null ? null : n0.f();
        if(n0 != null) {
            float0 = n0.e();
        }
        this.n = float0;
        this.o = r00.C();
    }

    @Override  // com.kakao.adfit.d.n1
    public void a() {
        this.v().f().c();
    }

    @Override  // com.kakao.adfit.d.n1
    public final String b() {
        return this.i;
    }

    @Override  // com.kakao.adfit.d.n1
    public final int c() {
        return this.f;
    }

    @Override  // com.kakao.adfit.d.n1
    public final String d() {
        return this.k;
    }

    @Override  // com.kakao.adfit.d.n1
    public final int e() {
        return this.e;
    }

    @Override  // com.kakao.adfit.d.n1
    public final Float f() {
        return this.n;
    }

    @Override  // com.kakao.adfit.d.n1
    public final CharSequence g() {
        return this.h;
    }

    @Override  // com.kakao.adfit.d.n1
    public final String getFeedbackUrl() {
        return this.l;
    }

    @Override  // com.kakao.adfit.d.n1
    public void h() {
        this.v().e().c();
    }

    @Override  // com.kakao.adfit.d.n1
    public void i() {
        this.v().d().c();
    }

    @Override  // com.kakao.adfit.d.n1
    public final Rect j() {
        return this.g;
    }

    @Override  // com.kakao.adfit.d.n1
    public void k() {
    }

    @Override  // com.kakao.adfit.d.n1
    public final Long l() {
        return this.m;
    }

    @Override  // com.kakao.adfit.d.n1
    public final boolean p() {
        return this.c;
    }

    @Override  // com.kakao.adfit.d.n1
    public final List q() {
        return this.j;
    }

    @Override  // com.kakao.adfit.d.n1
    public void r() {
        this.v().c().c();
    }

    @Override  // com.kakao.adfit.d.n1
    public final String s() {
        return this.a;
    }

    @Override  // com.kakao.adfit.d.n1
    public final Drawable t() {
        return this.d;
    }

    @Override  // com.kakao.adfit.d.n1
    public void u() {
        this.v().a().c();
    }

    public abstract c v();

    public final String w() {
        return this.b;
    }

    public final boolean x() {
        return this.o;
    }
}

