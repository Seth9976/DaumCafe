package cd;

import com.kakao.adfit.ads.media.NativeAdBinder;
import kotlin.jvm.internal.A;

public final class e implements l {
    public static final int $stable = 8;
    public final NativeAdBinder a;
    public final long b;

    public e(NativeAdBinder nativeAdBinder0, long v) {
        A.checkNotNullParameter(nativeAdBinder0, "nativeAdBinder");
        super();
        this.a = nativeAdBinder0;
        this.b = v;
    }

    public final NativeAdBinder component1() {
        return this.a;
    }

    public final long component2() {
        return this.b;
    }

    public final e copy(NativeAdBinder nativeAdBinder0, long v) {
        A.checkNotNullParameter(nativeAdBinder0, "nativeAdBinder");
        return new e(nativeAdBinder0, v);
    }

    public static e copy$default(e e0, NativeAdBinder nativeAdBinder0, long v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            nativeAdBinder0 = e0.a;
        }
        if((v1 & 2) != 0) {
            v = e0.b;
        }
        return e0.copy(nativeAdBinder0, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof e)) {
            return false;
        }
        return A.areEqual(this.a, ((e)object0).a) ? this.b == ((e)object0).b : false;
    }

    @Override  // cd.l
    public String getContentType() {
        return l.super.getContentType();
    }

    public final long getId() {
        return this.b;
    }

    public final NativeAdBinder getNativeAdBinder() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(this.b) + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "NativeAd(nativeAdBinder=" + this.a + ", id=" + this.b + ")";
    }
}

