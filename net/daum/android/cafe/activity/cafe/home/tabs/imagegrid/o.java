package net.daum.android.cafe.activity.cafe.home.tabs.imagegrid;

import Hb.e;
import U7.l;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import v7.N;

public final class o {
    public static final int $stable = 8;
    public final String a;
    public int b;
    public final RetrofitManager c;
    public final e d;
    public boolean e;

    public o(String s) {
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
        A.checkNotNullParameter(l0, "onArticles");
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
        n n1 = new n(l0, this, 0);
        n n2 = new n(l1, this, 1);
        this.c.subscribe(n0, n1, n2);
    }

    public static void load$default(o o0, l l0, l l1, boolean z, int v, Object object0) {
        if((v & 4) != 0) {
            z = false;
        }
        o0.load(l0, l1, z);
    }
}

