package com.kakao.sdk.share;

import android.net.Uri.Builder;
import android.net.Uri;
import com.google.gson.k;
import com.kakao.sdk.common.KakaoSdk;
import com.kakao.sdk.common.model.ApplicationInfo;
import com.kakao.sdk.common.model.ContextInfo;
import com.kakao.sdk.common.util.KakaoJson;
import com.kakao.sdk.template.model.DefaultTemplate;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0019\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001E\u0010\u0007\u001A\u00020\b2\u0014\u0010\t\u001A\u0010\u0012\u0004\u0012\u00020\u000B\u0012\u0004\u0012\u00020\u000B\u0018\u00010\nH\u0002J@\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0016\b\u0002\u0010\u0010\u001A\u0010\u0012\u0004\u0012\u00020\u000B\u0012\u0004\u0012\u00020\u000B\u0018\u00010\n2\u0016\b\u0002\u0010\t\u001A\u0010\u0012\u0004\u0012\u00020\u000B\u0012\u0004\u0012\u00020\u000B\u0018\u00010\nH\u0007J(\u0010\u0011\u001A\u00020\r2\u0006\u0010\u0012\u001A\u00020\u00132\u0016\b\u0002\u0010\t\u001A\u0010\u0012\u0004\u0012\u00020\u000B\u0012\u0004\u0012\u00020\u000B\u0018\u00010\nH\u0007JQ\u0010\u0014\u001A\u00020\r2\u0006\u0010\u0015\u001A\u00020\u000B2\n\b\u0002\u0010\u000E\u001A\u0004\u0018\u00010\u000F2\u0016\b\u0002\u0010\u0010\u001A\u0010\u0012\u0004\u0012\u00020\u000B\u0012\u0004\u0012\u00020\u000B\u0018\u00010\n2\u0016\b\u0002\u0010\t\u001A\u0010\u0012\u0004\u0012\u00020\u000B\u0012\u0004\u0012\u00020\u000B\u0018\u00010\nH\u0007¢\u0006\u0002\u0010\u0016R\u000E\u0010\u0004\u001A\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u0002\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/kakao/sdk/share/WebSharerClient;", "", "contextInfo", "Lcom/kakao/sdk/common/model/ContextInfo;", "applicationInfo", "Lcom/kakao/sdk/common/model/ApplicationInfo;", "(Lcom/kakao/sdk/common/model/ContextInfo;Lcom/kakao/sdk/common/model/ApplicationInfo;)V", "baseUriBuilder", "Landroid/net/Uri$Builder;", "serverCallbackArgs", "", "", "makeCustomUrl", "Landroid/net/Uri;", "templateId", "", "templateArgs", "makeDefaultUrl", "template", "Lcom/kakao/sdk/template/model/DefaultTemplate;", "makeScrapUrl", "requestUrl", "(Ljava/lang/String;Ljava/lang/Long;Ljava/util/Map;Ljava/util/Map;)Landroid/net/Uri;", "Companion", "share_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class WebSharerClient {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\n\u001A\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001A\u0004\b\u0007\u0010\b¨\u0006\u000B"}, d2 = {"Lcom/kakao/sdk/share/WebSharerClient$Companion;", "", "<init>", "()V", "Lcom/kakao/sdk/share/WebSharerClient;", "instance$delegate", "Lkotlin/l;", "getInstance", "()Lcom/kakao/sdk/share/WebSharerClient;", "getInstance$annotations", "instance", "share_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final WebSharerClient getInstance() {
            return (WebSharerClient)WebSharerClient.instance$delegate.getValue();
        }

        public static void getInstance$annotations() {
        }
    }

    public static final Companion Companion;
    private final ApplicationInfo applicationInfo;
    private final ContextInfo contextInfo;
    private static final l instance$delegate;

    static {
        WebSharerClient.Companion = new Companion(null);
        WebSharerClient.instance$delegate = n.lazy(WebSharerClient.Companion.instance.2.INSTANCE);
    }

    public WebSharerClient() {
        this(null, null, 3, null);
    }

    public WebSharerClient(ContextInfo contextInfo0, ApplicationInfo applicationInfo0) {
        A.checkNotNullParameter(contextInfo0, "contextInfo");
        A.checkNotNullParameter(applicationInfo0, "applicationInfo");
        super();
        this.contextInfo = contextInfo0;
        this.applicationInfo = applicationInfo0;
    }

    public WebSharerClient(ContextInfo contextInfo0, ApplicationInfo applicationInfo0, int v, s s0) {
        if((v & 1) != 0) {
            contextInfo0 = KakaoSdk.INSTANCE.getApplicationContextInfo();
        }
        if((v & 2) != 0) {
            applicationInfo0 = KakaoSdk.INSTANCE.getApplicationContextInfo();
        }
        this(contextInfo0, applicationInfo0);
    }

    private final Uri.Builder baseUriBuilder(Map map0) {
        Uri.Builder uri$Builder0 = new Uri.Builder().scheme("https").authority(KakaoSdk.INSTANCE.getHosts().getSharer()).path("talk/friends/picker/easylink").appendQueryParameter("app_key", this.applicationInfo.getAppKey()).appendQueryParameter("ka", this.contextInfo.getKaHeader());
        if(map0 != null) {
            uri$Builder0.appendQueryParameter("lcba", KakaoJson.INSTANCE.toJson(map0));
        }
        A.checkNotNullExpressionValue(uri$Builder0, "builder");
        return uri$Builder0;
    }

    public static final WebSharerClient getInstance() {
        return WebSharerClient.Companion.getInstance();
    }

    public final Uri makeCustomUrl(long v) {
        return WebSharerClient.makeCustomUrl$default(this, v, null, null, 6, null);
    }

    public final Uri makeCustomUrl(long v, Map map0) {
        return WebSharerClient.makeCustomUrl$default(this, v, map0, null, 4, null);
    }

    public final Uri makeCustomUrl(long v, Map map0, Map map1) {
        k k0 = new k();
        k0.addProperty("template_id", v);
        if(map0 != null) {
            k k1 = new k();
            for(Object object0: map0.entrySet()) {
                k1.addProperty(((String)((Map.Entry)object0).getKey()), ((String)((Map.Entry)object0).getValue()));
            }
            k0.add("template_args", k1);
        }
        k0.addProperty("link_ver", "4.0");
        Uri uri0 = this.baseUriBuilder(map1).appendQueryParameter("validation_action", "custom").appendQueryParameter("validation_params", k0.toString()).build();
        A.checkNotNullExpressionValue(uri0, "builder.build()");
        return uri0;
    }

    public static Uri makeCustomUrl$default(WebSharerClient webSharerClient0, long v, Map map0, Map map1, int v1, Object object0) {
        if((v1 & 2) != 0) {
            map0 = null;
        }
        if((v1 & 4) != 0) {
            map1 = null;
        }
        return webSharerClient0.makeCustomUrl(v, map0, map1);
    }

    public final Uri makeDefaultUrl(DefaultTemplate defaultTemplate0) {
        A.checkNotNullParameter(defaultTemplate0, "template");
        return WebSharerClient.makeDefaultUrl$default(this, defaultTemplate0, null, 2, null);
    }

    public final Uri makeDefaultUrl(DefaultTemplate defaultTemplate0, Map map0) {
        A.checkNotNullParameter(defaultTemplate0, "template");
        k k0 = new k();
        k0.add("template_object", KakaoJson.INSTANCE.getBase().toJsonTree(defaultTemplate0));
        k0.addProperty("link_ver", "4.0");
        Uri uri0 = this.baseUriBuilder(map0).appendQueryParameter("validation_action", "default").appendQueryParameter("validation_params", k0.toString()).build();
        A.checkNotNullExpressionValue(uri0, "builder.build()");
        return uri0;
    }

    public static Uri makeDefaultUrl$default(WebSharerClient webSharerClient0, DefaultTemplate defaultTemplate0, Map map0, int v, Object object0) {
        if((v & 2) != 0) {
            map0 = null;
        }
        return webSharerClient0.makeDefaultUrl(defaultTemplate0, map0);
    }

    public final Uri makeScrapUrl(String s) {
        A.checkNotNullParameter(s, "requestUrl");
        return WebSharerClient.makeScrapUrl$default(this, s, null, null, null, 14, null);
    }

    public final Uri makeScrapUrl(String s, Long long0) {
        A.checkNotNullParameter(s, "requestUrl");
        return WebSharerClient.makeScrapUrl$default(this, s, long0, null, null, 12, null);
    }

    public final Uri makeScrapUrl(String s, Long long0, Map map0) {
        A.checkNotNullParameter(s, "requestUrl");
        return WebSharerClient.makeScrapUrl$default(this, s, long0, map0, null, 8, null);
    }

    public final Uri makeScrapUrl(String s, Long long0, Map map0, Map map1) {
        A.checkNotNullParameter(s, "requestUrl");
        k k0 = new k();
        k0.addProperty("request_url", s);
        if(long0 != null) {
            k0.addProperty("template_id", long0.longValue());
        }
        if(map0 != null) {
            k k1 = new k();
            for(Object object0: map0.entrySet()) {
                k1.addProperty(((String)((Map.Entry)object0).getKey()), ((String)((Map.Entry)object0).getValue()));
            }
            k0.add("template_args", k1);
        }
        k0.addProperty("link_ver", "4.0");
        Uri uri0 = this.baseUriBuilder(map1).appendQueryParameter("validation_action", "scrap").appendQueryParameter("validation_params", k0.toString()).build();
        A.checkNotNullExpressionValue(uri0, "builder.build()");
        return uri0;
    }

    public static Uri makeScrapUrl$default(WebSharerClient webSharerClient0, String s, Long long0, Map map0, Map map1, int v, Object object0) {
        if((v & 2) != 0) {
            long0 = null;
        }
        if((v & 4) != 0) {
            map0 = null;
        }
        if((v & 8) != 0) {
            map1 = null;
        }
        return webSharerClient0.makeScrapUrl(s, long0, map0, map1);
    }
}

