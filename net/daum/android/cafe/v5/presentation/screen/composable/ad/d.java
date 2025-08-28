package net.daum.android.cafe.v5.presentation.screen.composable.ad;

import android.util.Log;
import com.kakao.adfit.ads.media.NativeAdLoader.AdLoadListener;
import com.kakao.adfit.ads.media.NativeAdLoader;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.channels.y;

public final class d implements AdLoadListener {
    public final y a;

    public d(y y0) {
        super();
        this.a = y0;
    }

    @Override  // com.kakao.adfit.ads.media.NativeAdLoader$AdLoadListener
    public void onAdLoadError(NativeAdLoader nativeAdLoader0, int v) {
        A.checkNotNullParameter(nativeAdLoader0, "loader");
        Log.e("onAdLoadError", String.valueOf(v));
        this.a.trySend-JP2dKIU(h0.emptyList());
    }

    @Override  // com.kakao.adfit.ads.media.NativeAdLoader$AdLoadListener
    public void onAdLoaded(NativeAdLoader nativeAdLoader0, List list0) {
        A.checkNotNullParameter(nativeAdLoader0, "loader");
        A.checkNotNullParameter(list0, "binders");
        this.a.trySend-JP2dKIU(list0);
    }
}

