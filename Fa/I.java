package Fa;

import U7.a;
import com.kakao.adfit.ads.media.NativeAdBinder.AdClickListener;
import com.kakao.adfit.ads.media.NativeAdBinder;
import kotlin.jvm.internal.A;

public final class i implements AdClickListener {
    public final a a;

    public i(a a0) {
        super();
        this.a = a0;
    }

    @Override  // com.kakao.adfit.ads.media.NativeAdBinder$AdClickListener
    public void onAdClicked(NativeAdBinder nativeAdBinder0) {
        A.checkNotNullParameter(nativeAdBinder0, "binder");
        this.a.invoke();
    }
}

