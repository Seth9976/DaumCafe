package com.kakao.sdk.auth.network;

import ce.i;
import com.kakao.sdk.auth.AuthApiManager;
import com.kakao.sdk.auth.TokenManagerProvider;
import com.kakao.sdk.auth.model.OAuthToken;
import com.kakao.sdk.common.model.ApiError;
import com.kakao.sdk.common.model.ApiErrorCause;
import com.kakao.sdk.common.model.ApiErrorResponse;
import com.kakao.sdk.common.model.ClientError;
import com.kakao.sdk.common.model.ClientErrorCause;
import com.kakao.sdk.common.util.KakaoJson;
import com.kakao.sdk.network.ExceptionWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.T;
import okhttp3.C0;
import okhttp3.D0;
import okhttp3.H0;
import okhttp3.e0;
import okhttp3.h0;
import okhttp3.j0;
import okhttp3.w0;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001B\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000B\u001A\u00020\n2\u0006\u0010\t\u001A\u00020\bH\u0016¢\u0006\u0004\b\u000B\u0010\fR\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001A\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000E¨\u0006\u000F"}, d2 = {"Lcom/kakao/sdk/auth/network/AccessTokenInterceptor;", "Lokhttp3/h0;", "Lcom/kakao/sdk/auth/TokenManagerProvider;", "tokenManagerProvider", "Lcom/kakao/sdk/auth/AuthApiManager;", "manager", "<init>", "(Lcom/kakao/sdk/auth/TokenManagerProvider;Lcom/kakao/sdk/auth/AuthApiManager;)V", "Lokhttp3/e0;", "chain", "Lokhttp3/D0;", "intercept", "(Lokhttp3/e0;)Lokhttp3/D0;", "Lcom/kakao/sdk/auth/TokenManagerProvider;", "Lcom/kakao/sdk/auth/AuthApiManager;", "auth_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class AccessTokenInterceptor implements h0 {
    private final AuthApiManager manager;
    private final TokenManagerProvider tokenManagerProvider;

    public AccessTokenInterceptor() {
        this(null, null, 3, null);
    }

    public AccessTokenInterceptor(TokenManagerProvider tokenManagerProvider0, AuthApiManager authApiManager0) {
        A.checkNotNullParameter(tokenManagerProvider0, "tokenManagerProvider");
        A.checkNotNullParameter(authApiManager0, "manager");
        super();
        this.tokenManagerProvider = tokenManagerProvider0;
        this.manager = authApiManager0;
    }

    public AccessTokenInterceptor(TokenManagerProvider tokenManagerProvider0, AuthApiManager authApiManager0, int v, s s0) {
        if((v & 1) != 0) {
            tokenManagerProvider0 = TokenManagerProvider.Companion.getInstance();
        }
        if((v & 2) != 0) {
            authApiManager0 = AuthApiManager.Companion.getInstance();
        }
        this(tokenManagerProvider0, authApiManager0);
    }

    @Override  // okhttp3.h0
    public D0 intercept(e0 e00) {
        D0 d02;
        String s2;
        H0 h01;
        A.checkNotNullParameter(e00, "chain");
        OAuthToken oAuthToken0 = this.tokenManagerProvider.getManager().getToken();
        String s = oAuthToken0 == null ? null : oAuthToken0.getAccessToken();
        w0 w00 = s == null ? null : AccessTokenInterceptorKt.withAccessToken(((i)e00).request(), s);
        if(w00 == null) {
            throw new ExceptionWrapper(new ClientError(ClientErrorCause.TokenNotFound, null, 2, null));
        }
        i i0 = (i)e00;
        D0 d00 = i0.proceed(w00);
        H0 h00 = d00.body();
        String s1 = h00 == null ? null : h00.string();
        C0 c00 = d00.newBuilder();
        if(s1 == null) {
            h01 = null;
        }
        else {
            j0 j00 = h00.contentType();
            h01 = H0.Companion.create(s1, j00);
        }
        D0 d01 = c00.body(h01).build();
        if(s1 != null) {
            j0 j01 = h00.contentType();
            H0.Companion.create(s1, j01);
        }
        if(!d01.isSuccessful()) {
            ApiErrorResponse apiErrorResponse0 = s1 == null ? null : ((ApiErrorResponse)KakaoJson.INSTANCE.fromJson(s1, ApiErrorResponse.class));
            ApiErrorCause apiErrorCause0 = apiErrorResponse0 == null ? null : ((ApiErrorCause)KakaoJson.INSTANCE.fromJson(String.valueOf(apiErrorResponse0.getCode()), ApiErrorCause.class));
            if(apiErrorCause0 == null || new ApiError(d01.code(), apiErrorCause0, apiErrorResponse0).getReason() != ApiErrorCause.InvalidToken) {
                return d01;
            }
            __monitor_enter(this);
            try {
                OAuthToken oAuthToken1 = this.tokenManagerProvider.getManager().getToken();
                if(oAuthToken1 != null) {
                    if(A.areEqual(oAuthToken1.getAccessToken(), s)) {
                        try {
                            s2 = this.manager.refreshToken$auth_release(oAuthToken1).getAccessToken();
                        }
                        catch(Throwable throwable1) {
                            throw new ExceptionWrapper(throwable1);
                        }
                    }
                    else {
                        s2 = oAuthToken1.getAccessToken();
                    }
                    if(!T.contains$default(w00.url().toString(), "/v1/user/check_access_token", false, 2, null)) {
                        d02 = i0.proceed(AccessTokenInterceptorKt.withAccessToken(w00, s2));
                        goto label_40;
                    }
                }
                goto label_42;
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
        label_40:
            __monitor_exit(this);
            return d02;
        label_42:
            __monitor_exit(this);
            return d01;
        }
        return d01;
    }
}

