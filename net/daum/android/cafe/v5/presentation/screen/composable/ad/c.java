package net.daum.android.cafe.v5.presentation.screen.composable.ad;

import com.kakao.adfit.ads.media.NativeAdLoader.AdLoadListener;
import com.kakao.adfit.ads.media.NativeAdLoader;
import java.util.List;
import kotlin.collections.G0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.s;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success;

public final class c implements AdLoadListener {
    public final s a;
    public final List b;

    public c(s s0, List list0) {
        super();
        this.a = s0;
        this.b = list0;
    }

    @Override  // com.kakao.adfit.ads.media.NativeAdLoader$AdLoadListener
    public void onAdLoadError(NativeAdLoader nativeAdLoader0, int v) {
        A.checkNotNullParameter(nativeAdLoader0, "loader");
        Error cafeAsyncState$Error0 = new Error(null, null, false, 7, null);
        this.a.resumeWith(cafeAsyncState$Error0);
    }

    @Override  // com.kakao.adfit.ads.media.NativeAdLoader$AdLoadListener
    public void onAdLoaded(NativeAdLoader nativeAdLoader0, List list0) {
        A.checkNotNullParameter(nativeAdLoader0, "loader");
        A.checkNotNullParameter(list0, "binders");
        Success cafeAsyncState$Success0 = new Success(G0.toMap(s0.zip(this.b, list0)));
        this.a.resumeWith(cafeAsyncState$Success0);
    }
}

