package com.google.android.exoplayer2.source.ads;

import j4.a;
import java.io.IOException;

public final class AdsMediaSource.AdLoadException extends IOException {
    public static final int TYPE_AD = 0;
    public static final int TYPE_AD_GROUP = 1;
    public static final int TYPE_ALL_ADS = 2;
    public static final int TYPE_UNEXPECTED = 3;
    public final int type;

    private AdsMediaSource.AdLoadException(int v, Exception exception0) {
        super(exception0);
        this.type = v;
    }

    public static AdsMediaSource.AdLoadException createForAd(Exception exception0) {
        return new AdsMediaSource.AdLoadException(0, exception0);
    }

    public static AdsMediaSource.AdLoadException createForAdGroup(Exception exception0, int v) {
        return new AdsMediaSource.AdLoadException(1, new IOException("Failed to load ad group " + v, exception0));
    }

    public static AdsMediaSource.AdLoadException createForAllAds(Exception exception0) {
        return new AdsMediaSource.AdLoadException(2, exception0);
    }

    public static AdsMediaSource.AdLoadException createForUnexpected(RuntimeException runtimeException0) {
        return new AdsMediaSource.AdLoadException(3, runtimeException0);
    }

    public RuntimeException getRuntimeExceptionForUnexpected() {
        a.checkState(this.type == 3);
        return (RuntimeException)a.checkNotNull(this.getCause());
    }
}

