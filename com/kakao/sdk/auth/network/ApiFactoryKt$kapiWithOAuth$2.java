package com.kakao.sdk.auth.network;

import U7.a;
import com.kakao.sdk.common.KakaoSdk;
import com.kakao.sdk.network.ApiFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import okhttp3.r0;
import retrofit2.g0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lretrofit2/g0;", "invoke", "()Lretrofit2/g0;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
final class ApiFactoryKt.kapiWithOAuth.2 extends Lambda implements a {
    public static final ApiFactoryKt.kapiWithOAuth.2 INSTANCE;

    static {
        ApiFactoryKt.kapiWithOAuth.2.INSTANCE = new ApiFactoryKt.kapiWithOAuth.2();
    }

    public ApiFactoryKt.kapiWithOAuth.2() {
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final g0 invoke() {
        String s = A.stringPlus("https://", KakaoSdk.INSTANCE.getHosts().getKapi());
        r0 r00 = new r0().addInterceptor(ApiFactory.INSTANCE.getKakaoAgentInterceptor()).addInterceptor(ApiFactoryKt.getAccessTokenInterceptor(ApiFactory.INSTANCE)).addInterceptor(ApiFactoryKt.getRequiredScopesInterceptor(ApiFactory.INSTANCE)).addInterceptor(ApiFactory.INSTANCE.getLoggingInterceptor());
        return ApiFactory.withClientAndAdapter$default(ApiFactory.INSTANCE, s, r00, null, 4, null);
    }
}

