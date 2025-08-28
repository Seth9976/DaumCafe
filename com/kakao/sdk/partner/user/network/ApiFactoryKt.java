package com.kakao.sdk.partner.user.network;

import com.kakao.sdk.network.ApiFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import retrofit2.g0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u001F\u0010\u0006\u001A\u00020\u0001*\u00020\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001A\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/sdk/network/ApiFactory;", "Lretrofit2/g0;", "signupKapiWithOAuth$delegate", "Lkotlin/l;", "getSignupKapiWithOAuth", "(Lcom/kakao/sdk/network/ApiFactory;)Lretrofit2/g0;", "signupKapiWithOAuth", "partner-user_release"}, k = 2, mv = {1, 6, 0}, xi = 0x30)
public final class ApiFactoryKt {
    private static final l signupKapiWithOAuth$delegate;

    static {
        ApiFactoryKt.signupKapiWithOAuth$delegate = n.lazy(ApiFactoryKt.signupKapiWithOAuth.2.INSTANCE);
    }

    public static final g0 getSignupKapiWithOAuth(ApiFactory apiFactory0) {
        A.checkNotNullParameter(apiFactory0, "<this>");
        return (g0)ApiFactoryKt.signupKapiWithOAuth$delegate.getValue();
    }
}

