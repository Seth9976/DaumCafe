package com.kakao.adfit.ads.media;

import com.kakao.adfit.n.r;
import kotlin.Metadata;

@r
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000B\n\u0002\b\u000E\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000E\u0010\u000FR\"\u0010\t\u001A\u00020\u00028\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001A\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\r\u001A\u00020\u00028\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\n\u0010\u0004\u001A\u0004\b\u000B\u0010\u0006\"\u0004\b\f\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/kakao/adfit/ads/media/NativeAdVideoPlayPolicy;", "", "", "a", "Z", "getAutoPlayEnabled", "()Z", "setAutoPlayEnabled", "(Z)V", "autoPlayEnabled", "b", "getWifiAutoPlayEnabled", "setWifiAutoPlayEnabled", "wifiAutoPlayEnabled", "<init>", "()V", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
public final class NativeAdVideoPlayPolicy {
    private boolean a;
    private boolean b;

    public NativeAdVideoPlayPolicy() {
        super();
    }

    public final boolean getAutoPlayEnabled() {
        return this.a;
    }

    public final boolean getWifiAutoPlayEnabled() {
        return this.b;
    }

    public final void setAutoPlayEnabled(boolean z) {
        this.a = z;
    }

    public final void setWifiAutoPlayEnabled(boolean z) {
        this.b = z;
    }
}

