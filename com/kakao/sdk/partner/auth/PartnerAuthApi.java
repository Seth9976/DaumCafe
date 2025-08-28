package com.kakao.sdk.partner.auth;

import kotlin.Metadata;
import re.c;
import re.e;
import re.o;
import retrofit2.h;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JI\u0010\n\u001A\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0003\u001A\u00020\u00022\b\b\u0001\u0010\u0004\u001A\u00020\u00022\b\b\u0001\u0010\u0005\u001A\u00020\u00022\n\b\u0003\u0010\u0006\u001A\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0007\u001A\u00020\u0002H\'¢\u0006\u0004\b\n\u0010\u000B¨\u0006\f"}, d2 = {"Lcom/kakao/sdk/partner/auth/PartnerAuthApi;", "", "", "groupRefreshToken", "clientId", "androidKeyHash", "approvalType", "grantType", "Lretrofit2/h;", "Lcom/kakao/sdk/auth/model/AccessTokenResponse;", "issueAccessToken", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lretrofit2/h;", "partner-auth_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public interface PartnerAuthApi {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static h issueAccessToken$default(PartnerAuthApi partnerAuthApi0, String s, String s1, String s2, String s3, String s4, int v, Object object0) {
            if(object0 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: issueAccessToken");
            }
            if((v & 8) != 0) {
                s3 = null;
            }
            if((v & 16) != 0) {
                s4 = "group_refresh_token";
            }
            return partnerAuthApi0.issueAccessToken(s, s1, s2, s3, s4);
        }
    }

    @e
    @o("oauth/token")
    h issueAccessToken(@c("group_refresh_token") String arg1, @c("client_id") String arg2, @c("android_key_hash") String arg3, @c("approval_type") String arg4, @c("grant_type") String arg5);
}

