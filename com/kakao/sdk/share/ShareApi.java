package com.kakao.sdk.share;

import com.kakao.sdk.template.model.DefaultTemplate;
import java.util.Map;
import kotlin.Metadata;
import okhttp3.n0;
import re.c;
import re.e;
import re.f;
import re.l;
import re.o;
import re.q;
import re.t;
import retrofit2.h;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J7\u0010\t\u001A\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001A\u00020\u00022\u0016\b\u0003\u0010\u0006\u001A\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\'¢\u0006\u0004\b\t\u0010\nJ\u001F\u0010\r\u001A\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\f\u001A\u00020\u000BH\'¢\u0006\u0004\b\r\u0010\u000EJC\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u000F\u001A\u00020\u00052\n\b\u0003\u0010\u0003\u001A\u0004\u0018\u00010\u00022\u0016\b\u0003\u0010\u0006\u001A\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\'¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\u00160\u00072\b\b\u0001\u0010\u0013\u001A\u00020\u00122\n\b\u0003\u0010\u0015\u001A\u0004\u0018\u00010\u0014H\'¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001A\u001A\b\u0012\u0004\u0012\u00020\u00160\u00072\b\b\u0001\u0010\u0019\u001A\u00020\u00052\n\b\u0003\u0010\u0015\u001A\u0004\u0018\u00010\u0014H\'¢\u0006\u0004\b\u001A\u0010\u001B¨\u0006\u001C"}, d2 = {"Lcom/kakao/sdk/share/ShareApi;", "", "", "templateId", "", "", "templateArgs", "Lretrofit2/h;", "Lcom/kakao/sdk/share/model/ValidationResult;", "validateCustom", "(JLjava/util/Map;)Lretrofit2/h;", "Lcom/kakao/sdk/template/model/DefaultTemplate;", "templateObject", "validateDefault", "(Lcom/kakao/sdk/template/model/DefaultTemplate;)Lretrofit2/h;", "url", "validateScrap", "(Ljava/lang/String;Ljava/lang/Long;Ljava/util/Map;)Lretrofit2/h;", "Lokhttp3/n0;", "image", "", "secureResource", "Lcom/kakao/sdk/share/model/ImageUploadResult;", "uploadImage", "(Lokhttp3/n0;Ljava/lang/Boolean;)Lretrofit2/h;", "imageUrl", "scrapImage", "(Ljava/lang/String;Ljava/lang/Boolean;)Lretrofit2/h;", "share_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public interface ShareApi {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static h scrapImage$default(ShareApi shareApi0, String s, Boolean boolean0, int v, Object object0) {
            if(object0 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scrapImage");
            }
            if((v & 2) != 0) {
                boolean0 = Boolean.TRUE;
            }
            return shareApi0.scrapImage(s, boolean0);
        }

        public static h uploadImage$default(ShareApi shareApi0, n0 n00, Boolean boolean0, int v, Object object0) {
            if(object0 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: uploadImage");
            }
            if((v & 2) != 0) {
                boolean0 = Boolean.TRUE;
            }
            return shareApi0.uploadImage(n00, boolean0);
        }

        public static h validateCustom$default(ShareApi shareApi0, long v, Map map0, int v1, Object object0) {
            if(object0 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: validateCustom");
            }
            if((v1 & 2) != 0) {
                map0 = null;
            }
            return shareApi0.validateCustom(v, map0);
        }

        public static h validateScrap$default(ShareApi shareApi0, String s, Long long0, Map map0, int v, Object object0) {
            if(object0 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: validateScrap");
            }
            if((v & 2) != 0) {
                long0 = null;
            }
            if((v & 4) != 0) {
                map0 = null;
            }
            return shareApi0.validateScrap(s, long0, map0);
        }
    }

    @e
    @o("/v2/api/talk/message/image/scrap")
    h scrapImage(@c("image_url") String arg1, @c("secure_resource") Boolean arg2);

    @l
    @o("/v2/api/talk/message/image/upload")
    h uploadImage(@q n0 arg1, @q("secure_resource") Boolean arg2);

    @f("/v2/api/kakaolink/talk/template/validate?link_ver=4.0")
    h validateCustom(@t("template_id") long arg1, @t("template_args") Map arg2);

    @f("/v2/api/kakaolink/talk/template/default?link_ver=4.0")
    h validateDefault(@t("template_object") DefaultTemplate arg1);

    @f("/v2/api/kakaolink/talk/template/scrap?link_ver=4.0")
    h validateScrap(@t("request_url") String arg1, @t("template_id") Long arg2, @t("template_args") Map arg3);
}

