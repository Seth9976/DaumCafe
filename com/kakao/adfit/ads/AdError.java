package com.kakao.adfit.ads;

import androidx.compose.animation.j0;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class AdError extends Enum {
    public static final enum AdError FAIL_TO_DRAW;
    public static final enum AdError HTTP_FAILED;
    public static final enum AdError INVALID_AD;
    public static final enum AdError NO_AD;
    public static final enum AdError PERMISSION_DENIED;
    public static final enum AdError SDK_EXCEPTION;
    public static final enum AdError UNKNOWN_CLIENT_ID;
    private final String a;
    private final int b;
    private static final AdError[] c;

    static {
        AdError.PERMISSION_DENIED = new AdError("PERMISSION_DENIED", 0, 101, "Please check these permissions. android.permission.INTERNET, android.permission.ACCESS_NETWORK_STATE.");
        AdError.UNKNOWN_CLIENT_ID = new AdError("UNKNOWN_CLIENT_ID", 1, 201, "There\'s no client id in your app. Please provide a valid \'clientId\' attribute in the \'com.kakao.adfit.ads.ba.BannerAdView\' tag of layout XML. For example, clientId=\"yourClientId\". Or you can use setClientId() method.");
        AdError.HTTP_FAILED = new AdError("HTTP_FAILED", 2, 202, "Http failed");
        AdError.INVALID_AD = new AdError("INVALID_AD", 3, 301, "invalid ad");
        AdError.NO_AD = new AdError("NO_AD", 4, 302, "no received ad");
        AdError.FAIL_TO_DRAW = new AdError("FAIL_TO_DRAW", 5, 501, "fail to draw ad");
        AdError.SDK_EXCEPTION = new AdError("SDK_EXCEPTION", 6, 601, "SDK exception");
        AdError.c = new AdError[]{AdError.PERMISSION_DENIED, AdError.UNKNOWN_CLIENT_ID, AdError.HTTP_FAILED, AdError.INVALID_AD, AdError.NO_AD, AdError.FAIL_TO_DRAW, AdError.SDK_EXCEPTION};
    }

    private AdError(String s, int v, int v1, String s1) {
        super(s, v);
        this.a = s1;
        this.b = v1;
    }

    private static AdError[] a() [...] // Inlined contents

    public int getErrorCode() {
        return this.b;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(this.name());
        stringBuilder0.append("(");
        return j0.r(stringBuilder0, this.a, ")");
    }

    public static AdError valueOf(String s) {
        return (AdError)Enum.valueOf(AdError.class, s);
    }

    public static AdError[] values() {
        return (AdError[])AdError.c.clone();
    }
}

