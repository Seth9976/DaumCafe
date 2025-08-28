package ra;

import D9.q;
import Hb.s;
import U7.l;
import U7.p;
import com.kakao.adfit.ads.media.NativeAdLoader;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.myfeed.subscribe.entity.FilterType;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.repository.d;
import net.daum.android.cafe.util.setting.SettingManager;
import v7.N;

public final class c {
    public static final int $stable = 8;
    public final RetrofitManager a;
    public final s b;
    public final AtomicBoolean c;
    public N d;

    public c() {
        super();
        this.a = new RetrofitManager();
        this.b = v.INSTANCE.getMyFeedApi();
        this.c = new AtomicBoolean(true);
    }

    public final void checkHasNewFeed(String s, l l0, l l1) {
        A.checkNotNullParameter(s, "feedId");
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onError");
        N n0 = this.d;
        RetrofitManager retrofitManager0 = this.a;
        if(n0 != null) {
            retrofitManager0.unsubscribeSingle(n0);
        }
        N n1 = s.getNewFeedCount$default(this.b, s, null, null, 6, null);
        retrofitManager0.subscribe(n1, new a(l0, this, 0), new a(l1, this, 1));
        this.d = n1;
    }

    public final void delete(String s, l l0, l l1) {
        A.checkNotNullParameter(s, "feedId");
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onError");
        N n0 = this.b.delete(s);
        d d0 = new d(l0, 3);
        d d1 = new d(l1, 4);
        this.a.subscribe(n0, d0, d1);
    }

    public final String getFirstFeedId() {
        return SettingManager.getFirstFeedId();
    }

    public final boolean isLoadMyFeedListRequestIdle() {
        return this.c.get();
    }

    public final void loadAd(NativeAdLoader nativeAdLoader0, l l0, l l1) {
        A.checkNotNullParameter(nativeAdLoader0, "nativeAdLoader");
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onError");
        nativeAdLoader0.load(1, new b(l0, l1));
    }

    public final void loadMyFeedList(FilterType filterType0, String s, p p0, l l0, String s1) {
        A.checkNotNullParameter(filterType0, "type");
        A.checkNotNullParameter(s, "keyword");
        A.checkNotNullParameter(p0, "onSuccess");
        A.checkNotNullParameter(l0, "onError");
        if(this.c.getAndSet(false)) {
            N n0 = filterType0.isDefault() ? this.b.getMyFeedList(s1) : this.b.getMyFeedListByCategory(filterType0.toCategory(), s, s1);
            q q0 = new q(25, p0, this);
            a a0 = new a(l0, this, 2);
            this.a.subscribe(n0, q0, a0);
        }
    }

    public static void loadMyFeedList$default(c c0, FilterType filterType0, String s, p p0, l l0, String s1, int v, Object object0) {
        if((v & 16) != 0) {
            s1 = null;
        }
        c0.loadMyFeedList(filterType0, s, p0, l0, s1);
    }

    public final void loadPopularCategoryArticleList(l l0, l l1) {
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onError");
        N n0 = this.b.getPopularCategoryArticleList();
        d d0 = new d(l0, 1);
        d d1 = new d(l1, 2);
        this.a.subscribe(n0, d0, d1);
    }

    public final void setFirstFeedId(String s) {
        A.checkNotNullParameter(s, "value");
        SettingManager.setFirstFeedId(s);
    }
}

