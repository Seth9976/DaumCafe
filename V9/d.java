package v9;

import com.kakao.adfit.ads.media.NativeAdBinder;
import com.kakao.adfit.ads.media.NativeAdLoader.AdLoadListener;
import com.kakao.adfit.ads.media.NativeAdLoader;
import java.util.List;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.ViewKt;

public final class d implements AdLoadListener {
    public final e a;

    public d(e e0) {
        super();
        this.a = e0;
    }

    @Override  // com.kakao.adfit.ads.media.NativeAdLoader$AdLoadListener
    public void onAdLoadError(NativeAdLoader nativeAdLoader0, int v) {
        A.checkNotNullParameter(nativeAdLoader0, "loader");
        ViewKt.setVisible(e.access$getBinding$p(this.a).ivPlaceholder);
    }

    @Override  // com.kakao.adfit.ads.media.NativeAdLoader$AdLoadListener
    public void onAdLoaded(NativeAdLoader nativeAdLoader0, List list0) {
        L l0;
        A.checkNotNullParameter(nativeAdLoader0, "loader");
        A.checkNotNullParameter(list0, "binders");
        NativeAdBinder nativeAdBinder0 = (NativeAdBinder)s0.firstOrNull(list0);
        e e0 = this.a;
        if(nativeAdBinder0 == null) {
            l0 = null;
        }
        else {
            nativeAdBinder0.bind(e.access$getLayout$p(e0));
            ViewKt.setGone(e.access$getBinding$p(e0).ivPlaceholder);
            l0 = L.INSTANCE;
        }
        if(l0 == null) {
            ViewKt.setVisible(e.access$getBinding$p(e0).ivPlaceholder);
        }
    }
}

