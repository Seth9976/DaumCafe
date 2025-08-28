package com.kakao.adfit.ads.media;

import com.kakao.adfit.n.r;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@r
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0001\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/adfit/ads/media/AdFitVideoAutoPlayPolicy;", "", "(Ljava/lang/String;I)V", "NONE", "WIFI_ONLY", "ALWAYS", "Companion", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1}, xi = 0x30)
public final class AdFitVideoAutoPlayPolicy extends Enum {
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001A\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/kakao/adfit/ads/media/AdFitVideoAutoPlayPolicy$Companion;", "", "()V", "default", "Lcom/kakao/adfit/ads/media/AdFitVideoAutoPlayPolicy;", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @r
        public final AdFitVideoAutoPlayPolicy default() {
            return AdFitVideoAutoPlayPolicy.WIFI_ONLY;
        }
    }

    public static final enum AdFitVideoAutoPlayPolicy ALWAYS;
    public static final Companion Companion;
    public static final enum AdFitVideoAutoPlayPolicy NONE;
    public static final enum AdFitVideoAutoPlayPolicy WIFI_ONLY;
    private static final AdFitVideoAutoPlayPolicy[] a;

    static {
        AdFitVideoAutoPlayPolicy.NONE = new AdFitVideoAutoPlayPolicy("NONE", 0);
        AdFitVideoAutoPlayPolicy.WIFI_ONLY = new AdFitVideoAutoPlayPolicy("WIFI_ONLY", 1);
        AdFitVideoAutoPlayPolicy.ALWAYS = new AdFitVideoAutoPlayPolicy("ALWAYS", 2);
        AdFitVideoAutoPlayPolicy.a = new AdFitVideoAutoPlayPolicy[]{AdFitVideoAutoPlayPolicy.NONE, AdFitVideoAutoPlayPolicy.WIFI_ONLY, AdFitVideoAutoPlayPolicy.ALWAYS};
        AdFitVideoAutoPlayPolicy.Companion = new Companion(null);
    }

    private AdFitVideoAutoPlayPolicy(String s, int v) {
        super(s, v);
    }

    private static final AdFitVideoAutoPlayPolicy[] a() [...] // Inlined contents

    public static AdFitVideoAutoPlayPolicy valueOf(String s) {
        return (AdFitVideoAutoPlayPolicy)Enum.valueOf(AdFitVideoAutoPlayPolicy.class, s);
    }

    public static AdFitVideoAutoPlayPolicy[] values() {
        return (AdFitVideoAutoPlayPolicy[])AdFitVideoAutoPlayPolicy.a.clone();
    }
}

