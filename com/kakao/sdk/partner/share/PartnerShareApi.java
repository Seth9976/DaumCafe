package com.kakao.sdk.partner.share;

import com.kakao.sdk.template.model.DefaultTemplate;
import java.util.Map;
import kotlin.Metadata;
import re.f;
import re.t;
import retrofit2.h;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001JA\u0010\n\u001A\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0003\u001A\u00020\u00022\b\b\u0001\u0010\u0005\u001A\u00020\u00042\u0016\b\u0003\u0010\u0007\u001A\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006H\'¢\u0006\u0004\b\n\u0010\u000BJ)\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0003\u001A\u00020\u00022\b\b\u0001\u0010\r\u001A\u00020\fH\'¢\u0006\u0004\b\u000E\u0010\u000FJM\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0003\u001A\u00020\u00022\b\b\u0001\u0010\u0010\u001A\u00020\u00022\n\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u00042\u0016\b\u0003\u0010\u0007\u001A\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006H\'¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/kakao/sdk/partner/share/PartnerShareApi;", "", "", "targetAppKey", "", "templateId", "", "templateArgs", "Lretrofit2/h;", "Lcom/kakao/sdk/share/model/ValidationResult;", "validateCustom", "(Ljava/lang/String;JLjava/util/Map;)Lretrofit2/h;", "Lcom/kakao/sdk/template/model/DefaultTemplate;", "templateObject", "validateDefault", "(Ljava/lang/String;Lcom/kakao/sdk/template/model/DefaultTemplate;)Lretrofit2/h;", "url", "validateScrap", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/util/Map;)Lretrofit2/h;", "partner-share_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public interface PartnerShareApi {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static h validateCustom$default(PartnerShareApi partnerShareApi0, String s, long v, Map map0, int v1, Object object0) {
            if(object0 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: validateCustom");
            }
            if((v1 & 4) != 0) {
                map0 = null;
            }
            return partnerShareApi0.validateCustom(s, v, map0);
        }

        public static h validateScrap$default(PartnerShareApi partnerShareApi0, String s, String s1, Long long0, Map map0, int v, Object object0) {
            if(object0 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: validateScrap");
            }
            if((v & 4) != 0) {
                long0 = null;
            }
            if((v & 8) != 0) {
                map0 = null;
            }
            return partnerShareApi0.validateScrap(s, s1, long0, map0);
        }
    }

    @f("/v2/api/kakaolink/talk/template/validate?link_ver=4.0")
    h validateCustom(@t("target_app_key") String arg1, @t("template_id") long arg2, @t("template_args") Map arg3);

    @f("/v2/api/kakaolink/talk/template/default?link_ver=4.0")
    h validateDefault(@t("target_app_key") String arg1, @t("template_object") DefaultTemplate arg2);

    @f("/v2/api/kakaolink/talk/template/scrap?link_ver=4.0")
    h validateScrap(@t("target_app_key") String arg1, @t("request_url") String arg2, @t("template_id") Long arg3, @t("template_args") Map arg4);
}

