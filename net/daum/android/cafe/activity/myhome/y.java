package net.daum.android.cafe.activity.myhome;

import Hb.e;
import com.kakao.adfit.ads.media.NativeAdLoader;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import v7.N;
import za.n;

public final class y implements v {
    public static final int $stable = 8;
    public final n a;
    public final e b;
    public final NativeAdLoader c;
    public final RetrofitManager d;

    public y(n n0, e e0, NativeAdLoader nativeAdLoader0) {
        A.checkNotNullParameter(n0, "view");
        A.checkNotNullParameter(e0, "cafeApiService");
        A.checkNotNullParameter(nativeAdLoader0, "nativeAdLoader");
        super();
        this.a = n0;
        this.b = e0;
        this.c = nativeAdLoader0;
        this.d = new RetrofitManager();
    }

    public static final n access$getView$p(y y0) {
        return y0.a;
    }

    @Override  // net.daum.android.cafe.activity.myhome.v
    public void afterSetContentView() {
    }

    @Override  // net.daum.android.cafe.activity.myhome.v
    public void loadBizBoard() {
        x x0 = new x(this);
        this.c.load(1, x0);
    }

    @Override  // net.daum.android.cafe.activity.myhome.v
    public void loadCafes() {
        this.a.setRefresh(true);
        N n0 = this.b.getCafeLists();
        A.checkNotNullExpressionValue(n0, "getCafeLists(...)");
        w w0 = new w(this, 0);
        A.checkNotNull(w0, "null cannot be cast to non-null type io.reactivex.functions.Consumer<net.daum.android.cafe.model.Cafes>");
        w w1 = new w(this, 1);
        this.d.subscribe(n0, w0, w1);
    }

    @Override  // net.daum.android.cafe.activity.myhome.v
    public void unsubscribe() {
        this.d.unsubscribeAll();
    }
}

