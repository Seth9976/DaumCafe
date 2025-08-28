package net.daum.android.cafe.activity.notice.ocafe;

import L5.t;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import v7.N;
import y7.c;

public final class j implements e {
    public static final int $stable = 8;
    public final n a;
    public final Hb.e b;
    public final RetrofitManager c;

    public j(n n0, Hb.e e0) {
        A.checkNotNullParameter(n0, "view");
        A.checkNotNullParameter(e0, "cafeApiService");
        super();
        this.a = n0;
        this.b = e0;
        this.c = new RetrofitManager();
    }

    public static final n access$getView$p(j j0) {
        return j0.a;
    }

    @Override  // net.daum.android.cafe.activity.notice.ocafe.e
    public void loadData(boolean z) {
        v7.j j0 = this.b.getOcafeActionLists();
        A.checkNotNullExpressionValue(j0, "getOcafeActionLists(...)");
        i i0 = new i(this, z);
        this.c.subscribe(j0, i0);
    }

    @Override  // net.daum.android.cafe.activity.notice.ocafe.e
    public void onDestory() {
        this.c.unsubscribeAll();
    }

    @Override  // net.daum.android.cafe.activity.notice.ocafe.e
    public void removeData(List list0) {
        A.checkNotNullParameter(list0, "noticeOcafeActions");
        this.a.setRefresh(true);
        N.fromCallable(new t(6, this, list0)).subscribeOn(G7.j.io()).observeOn(c.mainThread()).subscribe(new g(new f(this, 0), 0), new g(new f(this, 1), 1));
    }

    @Override  // net.daum.android.cafe.activity.notice.ocafe.e
    public void resetAllData() {
        this.a.setRefresh(true);
        N n0 = this.b.removeAllNoticeOcafeAction();
        A.checkNotNullExpressionValue(n0, "removeAllNoticeOcafeAction(...)");
        h h0 = new h(this, 0);
        h h1 = new h(this, 1);
        this.c.subscribe(n0, h0, h1);
    }
}

