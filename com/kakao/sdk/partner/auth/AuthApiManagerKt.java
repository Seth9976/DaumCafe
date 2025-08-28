package com.kakao.sdk.partner.auth;

import U7.p;
import com.kakao.sdk.auth.AuthApiManager;
import com.kakao.sdk.auth.model.AccessTokenResponse;
import com.kakao.sdk.auth.model.OAuthToken.Companion;
import com.kakao.sdk.auth.model.OAuthToken;
import com.kakao.sdk.auth.network.ApiFactoryKt;
import com.kakao.sdk.common.model.ClientError;
import com.kakao.sdk.common.model.ClientErrorCause;
import com.kakao.sdk.network.ApiFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import retrofit2.HttpException;
import retrofit2.d0;
import retrofit2.h;
import retrofit2.k;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001A9\u0010\b\u001A\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u00012\u001C\u0010\u0007\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0003H\u0000¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\r\u001A\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001A\u0004\b\u000B\u0010\f¨\u0006\u000E"}, d2 = {"Lcom/kakao/sdk/auth/AuthApiManager;", "", "groupRefreshToken", "Lkotlin/Function2;", "Lcom/kakao/sdk/auth/model/OAuthToken;", "", "Lkotlin/L;", "callback", "issueAccessToken", "(Lcom/kakao/sdk/auth/AuthApiManager;Ljava/lang/String;LU7/p;)V", "Lcom/kakao/sdk/partner/auth/PartnerAuthApi;", "getAuthApi", "()Lcom/kakao/sdk/partner/auth/PartnerAuthApi;", "authApi", "partner-auth_release"}, k = 2, mv = {1, 6, 0}, xi = 0x30)
public final class AuthApiManagerKt {
    private static final PartnerAuthApi getAuthApi() {
        Object object0 = ApiFactoryKt.getKauth(ApiFactory.INSTANCE).create(PartnerAuthApi.class);
        A.checkNotNullExpressionValue(object0, "ApiFactory.kauth.create(…rtnerAuthApi::class.java)");
        return (PartnerAuthApi)object0;
    }

    public static final void issueAccessToken(AuthApiManager authApiManager0, String s, p p0) {
        A.checkNotNullParameter(authApiManager0, "<this>");
        A.checkNotNullParameter(s, "groupRefreshToken");
        A.checkNotNullParameter(p0, "callback");
        DefaultImpls.issueAccessToken$default(AuthApiManagerKt.getAuthApi(), s, authApiManager0.getApplicationInfo().getAppKey(), authApiManager0.getContextInfo().getSigningKeyHash(), authApiManager0.getApprovalType().getValue(), null, 16, null).enqueue(new k(p0, authApiManager0) {
            final p $callback;
            final AuthApiManager $this_issueAccessToken;

            {
                this.$callback = p0;
                this.$this_issueAccessToken = authApiManager0;
                super();
            }

            @Override  // retrofit2.k
            public void onFailure(h h0, Throwable throwable0) {
                A.checkNotNullParameter(h0, "call");
                A.checkNotNullParameter(throwable0, "t");
                this.$callback.invoke(null, throwable0);
            }

            @Override  // retrofit2.k
            public void onResponse(h h0, d0 d00) {
                A.checkNotNullParameter(h0, "call");
                A.checkNotNullParameter(d00, "response");
                if(d00.isSuccessful()) {
                    AccessTokenResponse accessTokenResponse0 = (AccessTokenResponse)d00.body();
                    if(accessTokenResponse0 == null) {
                        ClientError clientError0 = new ClientError(ClientErrorCause.Unknown, "No body");
                        this.$callback.invoke(null, clientError0);
                        return;
                    }
                    OAuthToken oAuthToken0 = Companion.fromResponse$default(OAuthToken.Companion, accessTokenResponse0, null, 2, null);
                    this.$this_issueAccessToken.getTokenManagerProvider().getManager().setToken(oAuthToken0);
                    this.$callback.invoke(oAuthToken0, null);
                    return;
                }
                HttpException httpException0 = new HttpException(d00);
                Throwable throwable0 = AuthApiManager.Companion.translateError(httpException0);
                this.$callback.invoke(null, throwable0);
            }
        });
    }
}

