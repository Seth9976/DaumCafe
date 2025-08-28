package com.kakao.sdk.partner.user;

import com.kakao.sdk.partner.user.model.AgeCriteria;
import kotlin.Metadata;
import re.f;
import re.o;
import re.t;
import retrofit2.h;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J+\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0003\u0010\u0003\u001A\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0005\u001A\u00020\u0004H\'¢\u0006\u0004\b\b\u0010\tJ9\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u000F0\u00062\n\b\u0003\u0010\u000B\u001A\u0004\u0018\u00010\n2\n\b\u0003\u0010\f\u001A\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u000E\u001A\u0004\u0018\u00010\rH\'¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\u00140\u00062\b\b\u0001\u0010\u0012\u001A\u00020\u00022\n\b\u0003\u0010\u0013\u001A\u0004\u0018\u00010\u0002H\'¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/kakao/sdk/partner/user/PartnerUserApi;", "", "", "properties", "", "secureResource", "Lretrofit2/h;", "Lcom/kakao/sdk/partner/user/model/PartnerUser;", "me", "(Ljava/lang/String;Z)Lretrofit2/h;", "", "ageLimit", "propertyKeys", "Lcom/kakao/sdk/partner/user/model/AgeCriteria;", "ageCriteria", "Lcom/kakao/sdk/partner/user/model/AgeAuthInfo;", "ageAuthInfo", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/kakao/sdk/partner/user/model/AgeCriteria;)Lretrofit2/h;", "scopes", "guardianToken", "Lcom/kakao/sdk/user/model/ScopeInfo;", "upgradeScopes", "(Ljava/lang/String;Ljava/lang/String;)Lretrofit2/h;", "partner-user_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public interface PartnerUserApi {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static h ageAuthInfo$default(PartnerUserApi partnerUserApi0, Integer integer0, String s, AgeCriteria ageCriteria0, int v, Object object0) {
            if(object0 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: ageAuthInfo");
            }
            if((v & 1) != 0) {
                integer0 = null;
            }
            if((v & 2) != 0) {
                s = null;
            }
            if((v & 4) != 0) {
                ageCriteria0 = null;
            }
            return partnerUserApi0.ageAuthInfo(integer0, s, ageCriteria0);
        }

        public static h me$default(PartnerUserApi partnerUserApi0, String s, boolean z, int v, Object object0) {
            if(object0 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: me");
            }
            if((v & 1) != 0) {
                s = null;
            }
            if((v & 2) != 0) {
                z = true;
            }
            return partnerUserApi0.me(s, z);
        }

        public static h upgradeScopes$default(PartnerUserApi partnerUserApi0, String s, String s1, int v, Object object0) {
            if(object0 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: upgradeScopes");
            }
            if((v & 2) != 0) {
                s1 = null;
            }
            return partnerUserApi0.upgradeScopes(s, s1);
        }
    }

    @f("/v2/user/age_auth")
    h ageAuthInfo(@t("age_limit") Integer arg1, @t("property_keys") String arg2, @t("age_criteria") AgeCriteria arg3);

    @f("/v2/user/me")
    h me(@t("property_keys") String arg1, @t("secure_resource") boolean arg2);

    @o("/v2/user/upgrade/scopes")
    h upgradeScopes(@t("scopes") String arg1, @t("guardian_token") String arg2);
}

