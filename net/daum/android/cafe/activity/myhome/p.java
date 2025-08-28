package net.daum.android.cafe.activity.myhome;

import Hb.e;
import com.kakao.adfit.ads.media.NativeAdLoader;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import v7.j;
import za.l;

public final class p implements m {
    public static final int $stable = 8;
    public final l a;
    public final e b;
    public final NativeAdLoader c;
    public RetrofitManager d;

    public p(l l0, e e0, NativeAdLoader nativeAdLoader0) {
        A.checkNotNullParameter(l0, "view");
        A.checkNotNullParameter(e0, "cafeApiService");
        A.checkNotNullParameter(nativeAdLoader0, "nativeAdLoader");
        super();
        this.a = l0;
        this.b = e0;
        this.c = nativeAdLoader0;
        this.d = new RetrofitManager();
    }

    public static final l access$getView$p(p p0) {
        return p0.a;
    }

    public final RetrofitManager getRetrofitManager() {
        return this.d;
    }

    @Override  // net.daum.android.cafe.activity.myhome.m
    public void loadBizBoard() {
        n n0 = new n(this);
        this.c.load(1, n0);
    }

    @Override  // net.daum.android.cafe.activity.myhome.m
    public void loadBoards() {
        this.a.setRefresh(true);
        RetrofitManager retrofitManager0 = this.d;
        j j0 = this.b.getUserFavoriteBoardsList();
        A.checkNotNullExpressionValue(j0, "getUserFavoriteBoardsList(...)");
        retrofitManager0.subscribe(j0, new o(this));
    }

    public final void setRetrofitManager(RetrofitManager retrofitManager0) {
        A.checkNotNullParameter(retrofitManager0, "<set-?>");
        this.d = retrofitManager0;
    }

    @Override  // net.daum.android.cafe.activity.myhome.m
    public void unsubscribe() {
        this.d.unsubscribeAll();
    }
}

