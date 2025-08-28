package net.daum.android.cafe.v5.presentation.screen.composable.ad;

import com.kakao.adfit.ads.media.NativeAdBinder;
import kotlin.jvm.internal.A;

public final class g extends i {
    public static final int $stable = 8;
    public final NativeAdBinder a;

    public g(NativeAdBinder nativeAdBinder0) {
        A.checkNotNullParameter(nativeAdBinder0, "binder");
        super(null);
        this.a = nativeAdBinder0;
    }

    public final NativeAdBinder component1() {
        return this.a;
    }

    public final g copy(NativeAdBinder nativeAdBinder0) {
        A.checkNotNullParameter(nativeAdBinder0, "binder");
        return new g(nativeAdBinder0);
    }

    public static g copy$default(g g0, NativeAdBinder nativeAdBinder0, int v, Object object0) {
        if((v & 1) != 0) {
            nativeAdBinder0 = g0.a;
        }
        return g0.copy(nativeAdBinder0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof g ? A.areEqual(this.a, ((g)object0).a) : false;
    }

    public final NativeAdBinder getBinder() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "Ad(binder=" + this.a + ")";
    }
}

