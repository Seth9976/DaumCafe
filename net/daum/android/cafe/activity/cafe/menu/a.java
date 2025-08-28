package net.daum.android.cafe.activity.cafe.menu;

import Hb.e;
import M8.c;
import U7.l;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import v7.N;

public final class a {
    public static final int $stable = 8;
    public final RetrofitManager a;
    public final e b;

    public a() {
        super();
        this.a = new RetrofitManager();
        this.b = v.getCafeApi();
    }

    public final void getBoardList(String s, l l0, l l1) {
        A.checkNotNullParameter(s, "grpcode");
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onError");
        N n0 = this.b.getBoardsList(s);
        A.checkNotNullExpressionValue(n0, "getBoardsList(...)");
        c c0 = new c(l0, 13, l1, this);
        Pa.e e0 = new Pa.e(l1, 17);
        this.a.subscribe(n0, c0, e0);
    }
}

