package com.kakao.sdk.auth.network;

import com.kakao.sdk.network.ApiFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import retrofit2.g0;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001F\u0010\u0006\u001A\u00020\u0001*\u00020\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001A\u0004\b\u0004\u0010\u0005\"\u001F\u0010\t\u001A\u00020\u0001*\u00020\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\u0003\u001A\u0004\b\b\u0010\u0005\"\u001F\u0010\f\u001A\u00020\u0001*\u00020\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u0003\u001A\u0004\b\u000B\u0010\u0005\"\u001F\u0010\u0011\u001A\u00020\r*\u00020\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000E\u0010\u0003\u001A\u0004\b\u000F\u0010\u0010\"\u001F\u0010\u0016\u001A\u00020\u0012*\u00020\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0003\u001A\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/kakao/sdk/network/ApiFactory;", "Lretrofit2/g0;", "kapiWithOAuth$delegate", "Lkotlin/l;", "getKapiWithOAuth", "(Lcom/kakao/sdk/network/ApiFactory;)Lretrofit2/g0;", "kapiWithOAuth", "kauth$delegate", "getKauth", "kauth", "kapiWithOAuthNoLog$delegate", "getKapiWithOAuthNoLog", "kapiWithOAuthNoLog", "Lcom/kakao/sdk/auth/network/AccessTokenInterceptor;", "accessTokenInterceptor$delegate", "getAccessTokenInterceptor", "(Lcom/kakao/sdk/network/ApiFactory;)Lcom/kakao/sdk/auth/network/AccessTokenInterceptor;", "accessTokenInterceptor", "Lcom/kakao/sdk/auth/network/RequiredScopesInterceptor;", "requiredScopesInterceptor$delegate", "getRequiredScopesInterceptor", "(Lcom/kakao/sdk/network/ApiFactory;)Lcom/kakao/sdk/auth/network/RequiredScopesInterceptor;", "requiredScopesInterceptor", "auth_release"}, k = 2, mv = {1, 6, 0}, xi = 0x30)
public final class ApiFactoryKt {
    private static final l accessTokenInterceptor$delegate;
    private static final l kapiWithOAuth$delegate;
    private static final l kapiWithOAuthNoLog$delegate;
    private static final l kauth$delegate;
    private static final l requiredScopesInterceptor$delegate;

    static {
        ApiFactoryKt.kapiWithOAuth$delegate = n.lazy(ApiFactoryKt.kapiWithOAuth.2.INSTANCE);
        ApiFactoryKt.kauth$delegate = n.lazy(ApiFactoryKt.kauth.2.INSTANCE);
        ApiFactoryKt.kapiWithOAuthNoLog$delegate = n.lazy(ApiFactoryKt.kapiWithOAuthNoLog.2.INSTANCE);
        ApiFactoryKt.accessTokenInterceptor$delegate = n.lazy(ApiFactoryKt.accessTokenInterceptor.2.INSTANCE);
        ApiFactoryKt.requiredScopesInterceptor$delegate = n.lazy(ApiFactoryKt.requiredScopesInterceptor.2.INSTANCE);
    }

    public static final AccessTokenInterceptor getAccessTokenInterceptor(ApiFactory apiFactory0) {
        A.checkNotNullParameter(apiFactory0, "<this>");
        return (AccessTokenInterceptor)ApiFactoryKt.accessTokenInterceptor$delegate.getValue();
    }

    public static final g0 getKapiWithOAuth(ApiFactory apiFactory0) {
        A.checkNotNullParameter(apiFactory0, "<this>");
        return (g0)ApiFactoryKt.kapiWithOAuth$delegate.getValue();
    }

    public static final g0 getKapiWithOAuthNoLog(ApiFactory apiFactory0) {
        A.checkNotNullParameter(apiFactory0, "<this>");
        return (g0)ApiFactoryKt.kapiWithOAuthNoLog$delegate.getValue();
    }

    public static final g0 getKauth(ApiFactory apiFactory0) {
        A.checkNotNullParameter(apiFactory0, "<this>");
        return (g0)ApiFactoryKt.kauth$delegate.getValue();
    }

    public static final RequiredScopesInterceptor getRequiredScopesInterceptor(ApiFactory apiFactory0) {
        A.checkNotNullParameter(apiFactory0, "<this>");
        return (RequiredScopesInterceptor)ApiFactoryKt.requiredScopesInterceptor$delegate.getValue();
    }
}

