package com.kakao.sdk.partner.share;

import android.net.Uri;
import com.kakao.sdk.share.WebSharerClient;
import com.kakao.sdk.template.model.DefaultTemplate;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001AL\u0010\u0000\u001A\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u00062\u0016\b\u0002\u0010\u0007\u001A\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b2\u0016\b\u0002\u0010\t\u001A\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bH\u0007\u001A4\u0010\n\u001A\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u000B\u001A\u00020\f2\u0016\b\u0002\u0010\t\u001A\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bH\u0007\u001A]\u0010\r\u001A\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u000E\u001A\u00020\u00042\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00062\u0016\b\u0002\u0010\u0007\u001A\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b2\u0016\b\u0002\u0010\t\u001A\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bH\u0007¢\u0006\u0002\u0010\u000F¨\u0006\u0010"}, d2 = {"makeCustomUrlForPartner", "Landroid/net/Uri;", "Lcom/kakao/sdk/share/WebSharerClient;", "targetAppKey", "", "templateId", "", "templateArgs", "", "serverCallbackArgs", "makeDefaultUrlForPartner", "template", "Lcom/kakao/sdk/template/model/DefaultTemplate;", "makeScrapUrlForPartner", "requestUrl", "(Lcom/kakao/sdk/share/WebSharerClient;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/util/Map;Ljava/util/Map;)Landroid/net/Uri;", "partner-share_release"}, k = 2, mv = {1, 6, 0}, xi = 0x30)
public final class WebSharerClientKt {
    public static final Uri makeCustomUrlForPartner(WebSharerClient webSharerClient0, String s, long v) {
        A.checkNotNullParameter(webSharerClient0, "<this>");
        A.checkNotNullParameter(s, "targetAppKey");
        return WebSharerClientKt.makeCustomUrlForPartner$default(webSharerClient0, s, v, null, null, 12, null);
    }

    public static final Uri makeCustomUrlForPartner(WebSharerClient webSharerClient0, String s, long v, Map map0) {
        A.checkNotNullParameter(webSharerClient0, "<this>");
        A.checkNotNullParameter(s, "targetAppKey");
        return WebSharerClientKt.makeCustomUrlForPartner$default(webSharerClient0, s, v, map0, null, 8, null);
    }

    public static final Uri makeCustomUrlForPartner(WebSharerClient webSharerClient0, String s, long v, Map map0, Map map1) {
        A.checkNotNullParameter(webSharerClient0, "<this>");
        A.checkNotNullParameter(s, "targetAppKey");
        Uri uri0 = WebSharerClient.Companion.getInstance().makeCustomUrl(v, map0, map1).buildUpon().appendQueryParameter("target_app_key", s).build();
        A.checkNotNullExpressionValue(uri0, "WebSharerClient.instance…argetAppKey)\n    .build()");
        return uri0;
    }

    public static Uri makeCustomUrlForPartner$default(WebSharerClient webSharerClient0, String s, long v, Map map0, Map map1, int v1, Object object0) {
        Map map2 = (v1 & 4) == 0 ? map0 : null;
        return (v1 & 8) == 0 ? WebSharerClientKt.makeCustomUrlForPartner(webSharerClient0, s, v, map2, map1) : WebSharerClientKt.makeCustomUrlForPartner(webSharerClient0, s, v, map2, null);
    }

    public static final Uri makeDefaultUrlForPartner(WebSharerClient webSharerClient0, String s, DefaultTemplate defaultTemplate0) {
        A.checkNotNullParameter(webSharerClient0, "<this>");
        A.checkNotNullParameter(s, "targetAppKey");
        A.checkNotNullParameter(defaultTemplate0, "template");
        return WebSharerClientKt.makeDefaultUrlForPartner$default(webSharerClient0, s, defaultTemplate0, null, 4, null);
    }

    public static final Uri makeDefaultUrlForPartner(WebSharerClient webSharerClient0, String s, DefaultTemplate defaultTemplate0, Map map0) {
        A.checkNotNullParameter(webSharerClient0, "<this>");
        A.checkNotNullParameter(s, "targetAppKey");
        A.checkNotNullParameter(defaultTemplate0, "template");
        Uri uri0 = WebSharerClient.Companion.getInstance().makeDefaultUrl(defaultTemplate0, map0).buildUpon().appendQueryParameter("target_app_key", s).build();
        A.checkNotNullExpressionValue(uri0, "WebSharerClient.instance…argetAppKey)\n    .build()");
        return uri0;
    }

    public static Uri makeDefaultUrlForPartner$default(WebSharerClient webSharerClient0, String s, DefaultTemplate defaultTemplate0, Map map0, int v, Object object0) {
        if((v & 4) != 0) {
            map0 = null;
        }
        return WebSharerClientKt.makeDefaultUrlForPartner(webSharerClient0, s, defaultTemplate0, map0);
    }

    public static final Uri makeScrapUrlForPartner(WebSharerClient webSharerClient0, String s, String s1) {
        A.checkNotNullParameter(webSharerClient0, "<this>");
        A.checkNotNullParameter(s, "targetAppKey");
        A.checkNotNullParameter(s1, "requestUrl");
        return WebSharerClientKt.makeScrapUrlForPartner$default(webSharerClient0, s, s1, null, null, null, 28, null);
    }

    public static final Uri makeScrapUrlForPartner(WebSharerClient webSharerClient0, String s, String s1, Long long0) {
        A.checkNotNullParameter(webSharerClient0, "<this>");
        A.checkNotNullParameter(s, "targetAppKey");
        A.checkNotNullParameter(s1, "requestUrl");
        return WebSharerClientKt.makeScrapUrlForPartner$default(webSharerClient0, s, s1, long0, null, null, 24, null);
    }

    public static final Uri makeScrapUrlForPartner(WebSharerClient webSharerClient0, String s, String s1, Long long0, Map map0) {
        A.checkNotNullParameter(webSharerClient0, "<this>");
        A.checkNotNullParameter(s, "targetAppKey");
        A.checkNotNullParameter(s1, "requestUrl");
        return WebSharerClientKt.makeScrapUrlForPartner$default(webSharerClient0, s, s1, long0, map0, null, 16, null);
    }

    public static final Uri makeScrapUrlForPartner(WebSharerClient webSharerClient0, String s, String s1, Long long0, Map map0, Map map1) {
        A.checkNotNullParameter(webSharerClient0, "<this>");
        A.checkNotNullParameter(s, "targetAppKey");
        A.checkNotNullParameter(s1, "requestUrl");
        Uri uri0 = WebSharerClient.Companion.getInstance().makeScrapUrl(s1, long0, map0, map1).buildUpon().appendQueryParameter("target_app_key", s).build();
        A.checkNotNullExpressionValue(uri0, "WebSharerClient.instance…argetAppKey)\n    .build()");
        return uri0;
    }

    public static Uri makeScrapUrlForPartner$default(WebSharerClient webSharerClient0, String s, String s1, Long long0, Map map0, Map map1, int v, Object object0) {
        Long long1 = (v & 4) == 0 ? long0 : null;
        Map map2 = (v & 8) == 0 ? map0 : null;
        return (v & 16) == 0 ? WebSharerClientKt.makeScrapUrlForPartner(webSharerClient0, s, s1, long1, map2, map1) : WebSharerClientKt.makeScrapUrlForPartner(webSharerClient0, s, s1, long1, map2, null);
    }
}

