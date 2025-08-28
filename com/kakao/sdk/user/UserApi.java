package com.kakao.sdk.user;

import com.kakao.sdk.common.json.IntDate;
import java.util.Date;
import java.util.Map;
import kotlin.Metadata;
import re.c;
import re.e;
import re.f;
import re.o;
import re.t;
import retrofit2.h;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J+\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0003\u0010\u0003\u001A\u00020\u00022\n\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\'\u00A2\u0006\u0004\b\b\u0010\tJ-\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u000B0\u00062\u0016\b\u0003\u0010\u0005\u001A\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\nH\'\u00A2\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u000E0\u0006H\'\u00A2\u0006\u0004\b\u000F\u0010\u0010J+\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\u000B0\u00062\u0014\b\u0001\u0010\u0005\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\nH\'\u00A2\u0006\u0004\b\u0011\u0010\rJ\u0015\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u000B0\u0006H\'\u00A2\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u000B0\u0006H\'\u00A2\u0006\u0004\b\u0013\u0010\u0010J9\u0010\u001B\u001A\b\u0012\u0004\u0012\u00020\u001A0\u00062\n\b\u0003\u0010\u0015\u001A\u0004\u0018\u00010\u00142\n\b\u0003\u0010\u0017\u001A\u0004\u0018\u00010\u00162\n\b\u0003\u0010\u0019\u001A\u0004\u0018\u00010\u0018H\'\u00A2\u0006\u0004\b\u001B\u0010\u001CJ!\u0010\u001D\u001A\b\u0012\u0004\u0012\u00020\u001E0\u00062\n\b\u0003\u0010\u001D\u001A\u0004\u0018\u00010\u0004H\'\u00A2\u0006\u0004\b\u001D\u0010\u001FJ\u001F\u0010 \u001A\b\u0012\u0004\u0012\u00020\u001E0\u00062\b\b\u0001\u0010\u001D\u001A\u00020\u0004H\'\u00A2\u0006\u0004\b \u0010\u001FJ-\u0010$\u001A\b\u0012\u0004\u0012\u00020#0\u00062\n\b\u0003\u0010!\u001A\u0004\u0018\u00010\u00042\n\b\u0003\u0010\"\u001A\u0004\u0018\u00010\u0004H\'\u00A2\u0006\u0004\b$\u0010%J\u001F\u0010\'\u001A\b\u0012\u0004\u0012\u00020&0\u00062\b\b\u0001\u0010!\u001A\u00020\u0004H\'\u00A2\u0006\u0004\b\'\u0010\u001FJ\u0015\u0010(\u001A\b\u0012\u0004\u0012\u00020\u000E0\u0006H\'\u00A2\u0006\u0004\b(\u0010\u0010\u00A8\u0006)"}, d2 = {"Lcom/kakao/sdk/user/UserApi;", "", "", "secureResource", "", "properties", "Lretrofit2/h;", "Lcom/kakao/sdk/user/model/User;", "me", "(ZLjava/lang/String;)Lretrofit2/h;", "", "Lkotlin/L;", "signup", "(Ljava/util/Map;)Lretrofit2/h;", "Lcom/kakao/sdk/user/model/AccessTokenInfo;", "accessTokenInfo", "()Lretrofit2/h;", "updateProfile", "logout", "unlink", "", "addressId", "Ljava/util/Date;", "fromUpdatedAt", "", "pageSize", "Lcom/kakao/sdk/user/model/UserShippingAddresses;", "shippingAddresses", "(Ljava/lang/Long;Ljava/util/Date;Ljava/lang/Integer;)Lretrofit2/h;", "scopes", "Lcom/kakao/sdk/user/model/ScopeInfo;", "(Ljava/lang/String;)Lretrofit2/h;", "revokeScopes", "tags", "result", "Lcom/kakao/sdk/user/model/UserServiceTerms;", "serviceTerms", "(Ljava/lang/String;Ljava/lang/String;)Lretrofit2/h;", "Lcom/kakao/sdk/user/model/UserRevokedServiceTerms;", "revokeServiceTerms", "checkAccessToken", "user_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public interface UserApi {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static h me$default(UserApi userApi0, boolean z, String s, int v, Object object0) {
            if(object0 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: me");
            }
            if((v & 1) != 0) {
                z = true;
            }
            if((v & 2) != 0) {
                s = null;
            }
            return userApi0.me(z, s);
        }

        public static h scopes$default(UserApi userApi0, String s, int v, Object object0) {
            if(object0 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scopes");
            }
            if((v & 1) != 0) {
                s = null;
            }
            return userApi0.scopes(s);
        }

        public static h serviceTerms$default(UserApi userApi0, String s, String s1, int v, Object object0) {
            if(object0 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: serviceTerms");
            }
            if((v & 1) != 0) {
                s = null;
            }
            if((v & 2) != 0) {
                s1 = null;
            }
            return userApi0.serviceTerms(s, s1);
        }

        public static h shippingAddresses$default(UserApi userApi0, Long long0, Date date0, Integer integer0, int v, Object object0) {
            if(object0 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: shippingAddresses");
            }
            if((v & 1) != 0) {
                long0 = null;
            }
            if((v & 2) != 0) {
                date0 = null;
            }
            if((v & 4) != 0) {
                integer0 = null;
            }
            return userApi0.shippingAddresses(long0, date0, integer0);
        }

        public static h signup$default(UserApi userApi0, Map map0, int v, Object object0) {
            if(object0 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: signup");
            }
            if((v & 1) != 0) {
                map0 = null;
            }
            return userApi0.signup(map0);
        }
    }

    @f("/v1/user/access_token_info")
    h accessTokenInfo();

    @f("/v1/user/check_access_token")
    h checkAccessToken();

    @o("/v1/user/logout")
    h logout();

    @f("/v2/user/me")
    h me(@t("secure_resource") boolean arg1, @t("property_keys") String arg2);

    @e
    @o("/v2/user/revoke/scopes")
    h revokeScopes(@c("scopes") String arg1);

    @e
    @o("/v2/user/revoke/service_terms")
    h revokeServiceTerms(@c("tags") String arg1);

    @f("/v2/user/scopes")
    h scopes(@t("scopes") String arg1);

    @f("/v2/user/service_terms")
    h serviceTerms(@t("tags") String arg1, @t("result") String arg2);

    @f("/v1/user/shipping_address")
    h shippingAddresses(@t("address_id") Long arg1, @IntDate @t("from_updated_at") Date arg2, @t("page_size") Integer arg3);

    @e
    @o("/v1/user/signup")
    h signup(@c("properties") Map arg1);

    @o("/v1/user/unlink")
    h unlink();

    @e
    @o("/v1/user/update_profile")
    h updateProfile(@c("properties") Map arg1);
}

