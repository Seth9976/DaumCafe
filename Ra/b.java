package ra;

import U7.l;
import android.util.Log;
import com.kakao.adfit.ads.AdError;
import com.kakao.adfit.ads.media.NativeAdBinder;
import com.kakao.adfit.ads.media.NativeAdLoader.AdLoadListener;
import com.kakao.adfit.ads.media.NativeAdLoader;
import java.util.List;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import qa.d;

public final class b implements AdLoadListener {
    public final l a;
    public final l b;

    public b(l l0, l l1) {
        super();
        this.a = l0;
        this.b = l1;
    }

    @Override  // com.kakao.adfit.ads.media.NativeAdLoader$AdLoadListener
    public void onAdLoadError(NativeAdLoader nativeAdLoader0, int v) {
        A.checkNotNullParameter(nativeAdLoader0, "loader");
        Log.e("onAdLoadError", String.valueOf(v));
        this.b.invoke(v);
        if(v != AdError.NO_AD.getErrorCode()) {
            AdError.HTTP_FAILED.getErrorCode();
        }
    }

    @Override  // com.kakao.adfit.ads.media.NativeAdLoader$AdLoadListener
    public void onAdLoaded(NativeAdLoader nativeAdLoader0, List list0) {
        A.checkNotNullParameter(nativeAdLoader0, "loader");
        A.checkNotNullParameter(list0, "binders");
        NativeAdBinder nativeAdBinder0 = (NativeAdBinder)s0.first(list0);
        d d0 = sa.b.INSTANCE.toAd(nativeAdBinder0);
        this.a.invoke(d0);
    }
}

