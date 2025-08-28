package net.daum.android.cafe.activity.popular.usecase;

import com.kakao.adfit.ads.media.NativeAdLoader;
import java.util.List;
import kotlin.jvm.internal.A;

public final class e {
    public static final int $stable = 8;
    public final List a;
    public final NativeAdLoader b;

    public e(List list0, NativeAdLoader nativeAdLoader0) {
        A.checkNotNullParameter(list0, "nativeAds");
        A.checkNotNullParameter(nativeAdLoader0, "bannerAd");
        super();
        this.a = list0;
        this.b = nativeAdLoader0;
    }

    public final List component1() {
        return this.a;
    }

    public final NativeAdLoader component2() {
        return this.b;
    }

    public final e copy(List list0, NativeAdLoader nativeAdLoader0) {
        A.checkNotNullParameter(list0, "nativeAds");
        A.checkNotNullParameter(nativeAdLoader0, "bannerAd");
        return new e(list0, nativeAdLoader0);
    }

    public static e copy$default(e e0, List list0, NativeAdLoader nativeAdLoader0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = e0.a;
        }
        if((v & 2) != 0) {
            nativeAdLoader0 = e0.b;
        }
        return e0.copy(list0, nativeAdLoader0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof e)) {
            return false;
        }
        return A.areEqual(this.a, ((e)object0).a) ? A.areEqual(this.b, ((e)object0).b) : false;
    }

    public final NativeAdLoader getBannerAd() {
        return this.b;
    }

    public final List getNativeAds() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "PopularAdLoader(nativeAds=" + this.a + ", bannerAd=" + this.b + ")";
    }
}

