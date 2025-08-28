package qa;

import com.kakao.adfit.ads.media.NativeAdBinder;
import kotlin.jvm.internal.A;

public final class d extends f {
    public static final int $stable = 8;
    public final NativeAdBinder b;

    public d(NativeAdBinder nativeAdBinder0) {
        A.checkNotNullParameter(nativeAdBinder0, "nativeAdBinder");
        super(null);
        this.b = nativeAdBinder0;
    }

    public final NativeAdBinder component1() {
        return this.b;
    }

    public final d copy(NativeAdBinder nativeAdBinder0) {
        A.checkNotNullParameter(nativeAdBinder0, "nativeAdBinder");
        return new d(nativeAdBinder0);
    }

    public static d copy$default(d d0, NativeAdBinder nativeAdBinder0, int v, Object object0) {
        if((v & 1) != 0) {
            nativeAdBinder0 = d0.b;
        }
        return d0.copy(nativeAdBinder0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof d ? A.areEqual(this.b, ((d)object0).b) : false;
    }

    public final NativeAdBinder getNativeAdBinder() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public String toString() {
        return "Ad(nativeAdBinder=" + this.b + ")";
    }
}

