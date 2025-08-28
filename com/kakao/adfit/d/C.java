package com.kakao.adfit.d;

import android.content.Context;
import com.kakao.adfit.a.n;
import kotlin.jvm.internal.A;

public final class c extends f1 {
    private final String p;
    private final com.kakao.adfit.a.c q;
    private final d1 r;
    private final o s;
    private final String t;

    public c(Context context0, String s, String s1, r0 r00, n n0, d d0, boolean z) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "adUnitId");
        A.checkNotNullParameter(s1, "id");
        A.checkNotNullParameter(r00, "nativeAd");
        A.checkNotNullParameter(d0, "imageAsset");
        super(context0, s, s1, r00, n0, d0, z);
        this.p = r00.C() ? "BizBoardHouseAd(" + s + '/' + s1 + ')' : "BizBoardAd(" + s + '/' + s1 + ')';
        this.q = new com.kakao.adfit.a.c(context0, r00, null, 4, null);
    }

    @Override  // com.kakao.adfit.d.n1
    public String getName() {
        return this.p;
    }

    @Override  // com.kakao.adfit.d.n1
    public d1 m() {
        return this.r;
    }

    @Override  // com.kakao.adfit.d.n1
    public o n() {
        return this.s;
    }

    @Override  // com.kakao.adfit.d.n1
    public String o() {
        return this.t;
    }

    @Override  // com.kakao.adfit.d.f1
    public com.kakao.adfit.a.c v() {
        return this.q;
    }
}

