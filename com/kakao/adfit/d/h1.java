package com.kakao.adfit.d;

import android.content.Context;
import com.kakao.adfit.m.g;
import kotlin.jvm.internal.A;

public final class h1 extends g1 {
    private final String s;

    public h1(Context context0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "adUnitId");
        super(context0, s);
        this.s = "TalkDefaultAd(" + s + ')';
    }

    @Override  // com.kakao.adfit.d.g1
    public void a() {
        g.d.a(this.s(), "AR006");
    }

    @Override  // com.kakao.adfit.d.g1
    public String getName() {
        return this.s;
    }

    @Override  // com.kakao.adfit.d.g1
    public void h() {
        g.d.a(this.s(), "AR005");
    }

    @Override  // com.kakao.adfit.d.g1
    public void k() {
        g.d.a(this.s(), "AR017");
    }

    @Override  // com.kakao.adfit.d.g1
    public void r() {
        g.d.a(this.s(), "AR010");
    }
}

