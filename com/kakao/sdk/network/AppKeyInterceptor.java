package com.kakao.sdk.network;

import ce.i;
import com.kakao.sdk.common.KakaoSdk;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import okhttp3.D0;
import okhttp3.e0;
import okhttp3.h0;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001A\u00020\b2\u0006\u0010\u0007\u001A\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000B¨\u0006\f"}, d2 = {"Lcom/kakao/sdk/network/AppKeyInterceptor;", "Lokhttp3/h0;", "", "appKey", "<init>", "(Ljava/lang/String;)V", "Lokhttp3/e0;", "chain", "Lokhttp3/D0;", "intercept", "(Lokhttp3/e0;)Lokhttp3/D0;", "Ljava/lang/String;", "network_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class AppKeyInterceptor implements h0 {
    private final String appKey;

    public AppKeyInterceptor() {
        this(null, 1, null);
    }

    public AppKeyInterceptor(String s) {
        A.checkNotNullParameter(s, "appKey");
        super();
        this.appKey = s;
    }

    public AppKeyInterceptor(String s, int v, s s1) {
        if((v & 1) != 0) {
            s = KakaoSdk.INSTANCE.getApplicationContextInfo().getAppKey();
        }
        this(s);
    }

    @Override  // okhttp3.h0
    public D0 intercept(e0 e00) {
        A.checkNotNullParameter(e00, "chain");
        return ((i)e00).proceed(((i)e00).request().newBuilder().addHeader("Authorization", "KakaoAK " + this.appKey).build());
    }
}

