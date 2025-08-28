package net.daum.android.cafe.activity.cafe.home.tabs.gallery;

import Hb.e;
import U7.l;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import v7.N;

public final class r {
    public static final int $stable = 8;
    public final String a;
    public int b;
    public final RetrofitManager c;
    public final e d;
    public boolean e;

    public r(String s) {
        A.checkNotNullParameter(s, "grpCode");
        super();
        this.a = s;
        this.c = new RetrofitManager();
        this.d = v.getCafeApi();
    }

    public final String getGrpCode() {
        return this.a;
    }

    public final void load(l l0, l l1, boolean z) {
        A.checkNotNullParameter(l0, "onPhotoGallery");
        A.checkNotNullParameter(l1, "onError");
        if(z) {
            this.b = 1;
            this.e = false;
        }
        if(this.e) {
            return;
        }
        this.e = true;
        N n0 = this.d.getPhotoArticles(this.a, this.b);
        A.checkNotNullExpressionValue(n0, "getPhotoArticles(...)");
        q q0 = new q(this, l0);
        q q1 = new q(l1, this);
        this.c.subscribe(n0, q0, q1);
    }

    public static void load$default(r r0, l l0, l l1, boolean z, int v, Object object0) {
        if((v & 4) != 0) {
            z = false;
        }
        r0.load(l0, l1, z);
    }
}

