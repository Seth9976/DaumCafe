package net.daum.android.cafe.activity.myhome;

import com.kakao.adfit.ads.media.NativeAdBinder;
import com.kakao.adfit.ads.media.NativeAdLoader.AdLoadListener;
import com.kakao.adfit.ads.media.NativeAdLoader;
import java.util.List;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public final class n implements AdLoadListener {
    public final p a;

    public n(p p0) {
        super();
        this.a = p0;
    }

    @Override  // com.kakao.adfit.ads.media.NativeAdLoader$AdLoadListener
    public void onAdLoadError(NativeAdLoader nativeAdLoader0, int v) {
        A.checkNotNullParameter(nativeAdLoader0, "loader");
        p.access$getView$p(this.a).hideBizBoard();
    }

    @Override  // com.kakao.adfit.ads.media.NativeAdLoader$AdLoadListener
    public void onAdLoaded(NativeAdLoader nativeAdLoader0, List list0) {
        A.checkNotNullParameter(nativeAdLoader0, "loader");
        A.checkNotNullParameter(list0, "binders");
        p.access$getView$p(this.a).showBizBoard(((NativeAdBinder)s0.first(list0)));
    }
}

