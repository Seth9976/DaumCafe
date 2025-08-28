package com.kakao.adfit.ads.ba;

import com.kakao.adfit.a.m.d;
import com.kakao.adfit.a.m.e;
import com.kakao.adfit.a.m.f;
import com.kakao.adfit.a.m.g;
import com.kakao.adfit.a.m;

public final class b implements d, e, f, g {
    public final int a;
    public final m b;
    public final BannerAdView c;
    public final com.kakao.adfit.b.e d;

    public b(m m0, BannerAdView bannerAdView0, com.kakao.adfit.b.e e0, int v) {
        this.a = v;
        this.b = m0;
        this.c = bannerAdView0;
        this.d = e0;
        super();
    }

    @Override  // com.kakao.adfit.a.m$g
    public void a() {
        BannerAdView.a(this.b, this.c, this.d);
    }

    @Override  // com.kakao.adfit.a.m$f, com.kakao.adfit.a.m$e, com.kakao.adfit.a.m$d
    public void a(String s) {
        switch(this.a) {
            case 0: {
                BannerAdView.b(this.b, this.c, this.d, s);
                return;
            }
            case 1: {
                BannerAdView.c(this.b, this.c, this.d, s);
                return;
            }
            default: {
                BannerAdView.a(this.b, this.c, this.d, s);
            }
        }
    }
}

