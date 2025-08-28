package com.kakao.sdk.auth.network;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import okhttp3.w0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0004\u001A\u0019\u0010\u0003\u001A\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lokhttp3/w0;", "", "accessToken", "withAccessToken", "(Lokhttp3/w0;Ljava/lang/String;)Lokhttp3/w0;", "auth_release"}, k = 2, mv = {1, 6, 0}, xi = 0x30)
public final class AccessTokenInterceptorKt {
    public static final w0 withAccessToken(w0 w00, String s) {
        A.checkNotNullParameter(w00, "<this>");
        A.checkNotNullParameter(s, "accessToken");
        return w00.newBuilder().removeHeader("Authorization").addHeader("Authorization", "Bearer " + s).build();
    }
}

