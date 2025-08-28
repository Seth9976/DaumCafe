package com.kakao.sdk.auth;

import kotlin.Metadata;
import re.c;
import re.e;
import re.o;
import retrofit2.h;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J_\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u000B0\n2\b\b\u0001\u0010\u0003\u001A\u00020\u00022\b\b\u0001\u0010\u0004\u001A\u00020\u00022\b\b\u0001\u0010\u0005\u001A\u00020\u00022\b\b\u0001\u0010\u0006\u001A\u00020\u00022\n\b\u0003\u0010\u0007\u001A\u0004\u0018\u00010\u00022\n\b\u0003\u0010\b\u001A\u0004\u0018\u00010\u00022\b\b\u0003\u0010\t\u001A\u00020\u0002H\'¢\u0006\u0004\b\f\u0010\rJI\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u000B0\n2\b\b\u0001\u0010\u0003\u001A\u00020\u00022\b\b\u0001\u0010\u0004\u001A\u00020\u00022\b\b\u0001\u0010\u000E\u001A\u00020\u00022\n\b\u0003\u0010\b\u001A\u0004\u0018\u00010\u00022\b\b\u0003\u0010\t\u001A\u00020\u0002H\'¢\u0006\u0004\b\u000E\u0010\u000FJ)\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00110\n2\b\b\u0001\u0010\u0003\u001A\u00020\u00022\b\b\u0001\u0010\u0010\u001A\u00020\u0002H\'¢\u0006\u0004\b\u0012\u0010\u0013JY\u0010\u001A\u001A\b\u0012\u0004\u0012\u00020\u00190\n2\b\b\u0001\u0010\u0003\u001A\u00020\u00022\n\b\u0003\u0010\u0014\u001A\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0015\u001A\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0016\u001A\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0017\u001A\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0018\u001A\u00020\u0002H\'¢\u0006\u0004\b\u001A\u0010\u001B¨\u0006\u001C"}, d2 = {"Lcom/kakao/sdk/auth/AuthApi;", "", "", "clientId", "androidKeyHash", "code", "redirectUri", "codeVerifier", "approvalType", "grantType", "Lretrofit2/h;", "Lcom/kakao/sdk/auth/model/AccessTokenResponse;", "issueAccessToken", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lretrofit2/h;", "refreshToken", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lretrofit2/h;", "accessToken", "Lcom/kakao/sdk/auth/model/AgtResponse;", "agt", "(Ljava/lang/String;Ljava/lang/String;)Lretrofit2/h;", "settleId", "signIdentifyItems", "signData", "txId", "certType", "Lcom/kakao/sdk/auth/model/PrepareResponse;", "prepare", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lretrofit2/h;", "auth_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public interface AuthApi {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static h issueAccessToken$default(AuthApi authApi0, String s, String s1, String s2, String s3, String s4, String s5, String s6, int v, Object object0) {
            if(object0 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: issueAccessToken");
            }
            String s7 = (v & 16) == 0 ? s4 : null;
            String s8 = (v & 0x20) == 0 ? s5 : null;
            return (v & 0x40) == 0 ? authApi0.issueAccessToken(s, s1, s2, s3, s7, s8, s6) : authApi0.issueAccessToken(s, s1, s2, s3, s7, s8, "authorization_code");
        }

        public static h prepare$default(AuthApi authApi0, String s, String s1, String s2, String s3, String s4, String s5, int v, Object object0) {
            if(object0 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: prepare");
            }
            String s6 = (v & 2) == 0 ? s1 : null;
            String s7 = (v & 4) == 0 ? s2 : null;
            String s8 = (v & 8) == 0 ? s3 : null;
            return (v & 16) == 0 ? authApi0.prepare(s, s6, s7, s8, s4, s5) : authApi0.prepare(s, s6, s7, s8, null, s5);
        }

        public static h refreshToken$default(AuthApi authApi0, String s, String s1, String s2, String s3, String s4, int v, Object object0) {
            if(object0 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshToken");
            }
            if((v & 8) != 0) {
                s3 = null;
            }
            if((v & 16) != 0) {
                s4 = "refresh_token";
            }
            return authApi0.refreshToken(s, s1, s2, s3, s4);
        }
    }

    @e
    @o("api/agt")
    h agt(@c("client_id") String arg1, @c("access_token") String arg2);

    @e
    @o("oauth/token")
    h issueAccessToken(@c("client_id") String arg1, @c("android_key_hash") String arg2, @c("code") String arg3, @c("redirect_uri") String arg4, @c("code_verifier") String arg5, @c("approval_type") String arg6, @c("grant_type") String arg7);

    @e
    @o("oauth/authorize/prepare")
    h prepare(@c("client_id") String arg1, @c("settle_id") String arg2, @c("sign_identify_items") String arg3, @c("sign_data") String arg4, @c("tx_id") String arg5, @c("cert_type") String arg6);

    @e
    @o("oauth/token")
    h refreshToken(@c("client_id") String arg1, @c("android_key_hash") String arg2, @c("refresh_token") String arg3, @c("approval_type") String arg4, @c("grant_type") String arg5);
}

