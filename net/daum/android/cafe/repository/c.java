package net.daum.android.cafe.repository;

import A7.g;
import Hb.j;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import v7.N;

public final class c {
    public static final int $stable = 8;
    public final RetrofitManager a;
    public final j b;

    public c() {
        super();
        this.a = new RetrofitManager();
        this.b = v.INSTANCE.getHotArticleApi();
    }

    public final void delete(String s, String s1, g g0, g g1) {
        A.checkNotNullParameter(s, "grpId");
        A.checkNotNullParameter(s1, "fldId");
        A.checkNotNullParameter(g0, "onSuccess");
        A.checkNotNullParameter(g1, "onError");
        N n0 = this.b.delete(s, s1);
        this.a.subscribe(n0, g0, g1);
    }
}

