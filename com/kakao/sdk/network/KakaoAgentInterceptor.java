package com.kakao.sdk.network;

import ce.i;
import com.kakao.sdk.common.KakaoSdk;
import com.kakao.sdk.common.model.ContextInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import okhttp3.D0;
import okhttp3.e0;
import okhttp3.h0;
import okhttp3.w0;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001A\u00020\b2\u0006\u0010\u0007\u001A\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000B\u001A\u0004\b\f\u0010\r¨\u0006\u000E"}, d2 = {"Lcom/kakao/sdk/network/KakaoAgentInterceptor;", "Lokhttp3/h0;", "Lcom/kakao/sdk/common/model/ContextInfo;", "contextInfo", "<init>", "(Lcom/kakao/sdk/common/model/ContextInfo;)V", "Lokhttp3/e0;", "chain", "Lokhttp3/D0;", "intercept", "(Lokhttp3/e0;)Lokhttp3/D0;", "Lcom/kakao/sdk/common/model/ContextInfo;", "getContextInfo", "()Lcom/kakao/sdk/common/model/ContextInfo;", "network_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class KakaoAgentInterceptor implements h0 {
    private final ContextInfo contextInfo;

    public KakaoAgentInterceptor() {
        this(null, 1, null);
    }

    public KakaoAgentInterceptor(ContextInfo contextInfo0) {
        A.checkNotNullParameter(contextInfo0, "contextInfo");
        super();
        this.contextInfo = contextInfo0;
    }

    public KakaoAgentInterceptor(ContextInfo contextInfo0, int v, s s0) {
        if((v & 1) != 0) {
            contextInfo0 = KakaoSdk.INSTANCE.getApplicationContextInfo();
        }
        this(contextInfo0);
    }

    public final ContextInfo getContextInfo() {
        return this.contextInfo;
    }

    @Override  // okhttp3.h0
    public D0 intercept(e0 e00) {
        A.checkNotNullParameter(e00, "chain");
        w0 w00 = ((i)e00).request();
        String s = this.contextInfo.getKaHeader();
        return ((i)e00).proceed(w00.newBuilder().addHeader("KA", s).build());
    }
}

