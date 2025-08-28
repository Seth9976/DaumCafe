package com.kakao.sdk.partner.auth;

import U7.p;
import com.kakao.sdk.auth.AuthApiClient;
import com.kakao.sdk.auth.AuthApiManager;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001A7\u0010\b\u001A\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u00012\u001C\u0010\u0007\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/kakao/sdk/auth/AuthApiClient;", "", "groupRefreshToken", "Lkotlin/Function2;", "Lcom/kakao/sdk/auth/model/OAuthToken;", "", "Lkotlin/L;", "callback", "issueAccessToken", "(Lcom/kakao/sdk/auth/AuthApiClient;Ljava/lang/String;LU7/p;)V", "partner-auth_release"}, k = 2, mv = {1, 6, 0}, xi = 0x30)
public final class AuthApiClientKt {
    public static final void issueAccessToken(AuthApiClient authApiClient0, String s, p p0) {
        A.checkNotNullParameter(authApiClient0, "<this>");
        A.checkNotNullParameter(s, "groupRefreshToken");
        A.checkNotNullParameter(p0, "callback");
        AuthApiManagerKt.issueAccessToken(AuthApiManager.Companion.getInstance(), s, p0);
    }
}

