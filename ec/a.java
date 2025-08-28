package Ec;

import com.kakao.adfit.ads.media.NativeAdLoader;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.CafeAdLoaderCompat;

public final class a extends BaseUseCase {
    public static final int $stable;
    public final CafeAdLoaderCompat a;

    public a(CafeAdLoaderCompat cafeAdLoaderCompat0) {
        A.checkNotNullParameter(cafeAdLoaderCompat0, "adLoader");
        super();
        this.a = cafeAdLoaderCompat0;
    }

    public final CafeAdLoaderCompat getAdLoader() {
        return this.a;
    }

    public final h invoke(NativeAdLoader nativeAdLoader0, int v) {
        A.checkNotNullParameter(nativeAdLoader0, "nativeAdLoader");
        return BaseUseCase.toAsyncState$default(this, this.a.invoke(nativeAdLoader0, v), false, 1, null);
    }
}

