package com.kakao.sdk.partner.share;

import U7.p;
import android.content.Context;
import com.kakao.sdk.network.ApiCallback;
import com.kakao.sdk.network.ApiFactory;
import com.kakao.sdk.share.KakaoTalkShareIntentClient;
import com.kakao.sdk.share.ShareClient;
import com.kakao.sdk.share.model.SharingResult;
import com.kakao.sdk.share.model.ValidationResult;
import com.kakao.sdk.template.model.DefaultTemplate;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u001Ay\u0010\u000F\u001A\u00020\r*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u00012\u0006\u0010\u0004\u001A\u00020\u00032\u0006\u0010\u0006\u001A\u00020\u00052\u0016\b\u0002\u0010\b\u001A\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\u0016\b\u0002\u0010\t\u001A\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\u001C\u0010\u000E\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u000B\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\r0\nH\u0007¢\u0006\u0004\b\u000F\u0010\u0010\u001Aa\u0010\u0013\u001A\u00020\r*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u00012\u0006\u0010\u0004\u001A\u00020\u00032\u0006\u0010\u0012\u001A\u00020\u00112\u0016\b\u0002\u0010\t\u001A\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\u001C\u0010\u000E\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u000B\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\r0\nH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001A\u0085\u0001\u0010\u0016\u001A\u00020\r*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u00012\u0006\u0010\u0004\u001A\u00020\u00032\u0006\u0010\u0015\u001A\u00020\u00032\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\b\u001A\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\u0016\b\u0002\u0010\t\u001A\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\u001C\u0010\u000E\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u000B\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\r0\nH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\"\u0018\u0010\u001B\u001A\u00020\u0018*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001A\u0004\b\u0019\u0010\u001A¨\u0006\u001C"}, d2 = {"Lcom/kakao/sdk/share/ShareClient;", "Landroid/content/Context;", "context", "", "targetAppKey", "", "templateId", "", "templateArgs", "serverCallbackArgs", "Lkotlin/Function2;", "Lcom/kakao/sdk/share/model/SharingResult;", "", "Lkotlin/L;", "callback", "shareCustomForPartner", "(Lcom/kakao/sdk/share/ShareClient;Landroid/content/Context;Ljava/lang/String;JLjava/util/Map;Ljava/util/Map;LU7/p;)V", "Lcom/kakao/sdk/template/model/DefaultTemplate;", "defaultTemplate", "shareDefaultForPartner", "(Lcom/kakao/sdk/share/ShareClient;Landroid/content/Context;Ljava/lang/String;Lcom/kakao/sdk/template/model/DefaultTemplate;Ljava/util/Map;LU7/p;)V", "url", "shareScrapForPartner", "(Lcom/kakao/sdk/share/ShareClient;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/util/Map;Ljava/util/Map;LU7/p;)V", "Lcom/kakao/sdk/partner/share/PartnerShareApi;", "getPartnerApi", "(Lcom/kakao/sdk/share/ShareClient;)Lcom/kakao/sdk/partner/share/PartnerShareApi;", "partnerApi", "partner-share_release"}, k = 2, mv = {1, 6, 0}, xi = 0x30)
public final class ShareClientKt {
    private static final PartnerShareApi getPartnerApi(ShareClient shareClient0) {
        Object object0 = ApiFactory.INSTANCE.getKapi().create(PartnerShareApi.class);
        A.checkNotNullExpressionValue(object0, "ApiFactory.kapi.create(P…tnerShareApi::class.java)");
        return (PartnerShareApi)object0;
    }

    public static final void shareCustomForPartner(ShareClient shareClient0, Context context0, String s, long v, p p0) {
        A.checkNotNullParameter(shareClient0, "<this>");
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "targetAppKey");
        A.checkNotNullParameter(p0, "callback");
        ShareClientKt.shareCustomForPartner$default(shareClient0, context0, s, v, null, null, p0, 24, null);
    }

    public static final void shareCustomForPartner(ShareClient shareClient0, Context context0, String s, long v, Map map0, p p0) {
        A.checkNotNullParameter(shareClient0, "<this>");
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "targetAppKey");
        A.checkNotNullParameter(p0, "callback");
        ShareClientKt.shareCustomForPartner$default(shareClient0, context0, s, v, map0, null, p0, 16, null);
    }

    public static final void shareCustomForPartner(ShareClient shareClient0, Context context0, String s, long v, Map map0, Map map1, p p0) {
        A.checkNotNullParameter(shareClient0, "<this>");
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "targetAppKey");
        A.checkNotNullParameter(p0, "callback");
        ShareClientKt.getPartnerApi(shareClient0).validateCustom(s, v, map0).enqueue(new ApiCallback(p0, shareClient0, context0, map1, s) {
            final p $callback;
            final Context $context;
            final Map $serverCallbackArgs;
            final String $targetAppKey;
            final ShareClient $this_shareCustomForPartner;

            {
                this.$callback = p0;
                this.$this_shareCustomForPartner = shareClient0;
                this.$context = context0;
                this.$serverCallbackArgs = map0;
                this.$targetAppKey = s;
                super(false, 1, null);
            }

            public void onComplete(ValidationResult validationResult0, Throwable throwable0) {
                if(validationResult0 != null) {
                    try {
                        SharingResult sharingResult0 = KakaoTalkShareIntentClient.sharingResultFromResponse$default(this.$this_shareCustomForPartner.getKakaotalkShareIntentClient(), this.$context, validationResult0, this.$serverCallbackArgs, this.$targetAppKey, null, 16, null);
                        this.$callback.invoke(sharingResult0, null);
                    }
                    catch(Throwable throwable1) {
                        this.$callback.invoke(null, throwable1);
                    }
                    return;
                }
                this.$callback.invoke(null, throwable0);
            }

            @Override  // com.kakao.sdk.network.ApiCallback
            public void onComplete(Object object0, Throwable throwable0) {
                this.onComplete(((ValidationResult)object0), throwable0);
            }
        });
    }

    public static void shareCustomForPartner$default(ShareClient shareClient0, Context context0, String s, long v, Map map0, Map map1, p p0, int v1, Object object0) {
        ShareClientKt.shareCustomForPartner(shareClient0, context0, s, v, ((v1 & 8) == 0 ? map0 : null), ((v1 & 16) == 0 ? map1 : null), p0);
    }

    public static final void shareDefaultForPartner(ShareClient shareClient0, Context context0, String s, DefaultTemplate defaultTemplate0, p p0) {
        A.checkNotNullParameter(shareClient0, "<this>");
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "targetAppKey");
        A.checkNotNullParameter(defaultTemplate0, "defaultTemplate");
        A.checkNotNullParameter(p0, "callback");
        ShareClientKt.shareDefaultForPartner$default(shareClient0, context0, s, defaultTemplate0, null, p0, 8, null);
    }

    public static final void shareDefaultForPartner(ShareClient shareClient0, Context context0, String s, DefaultTemplate defaultTemplate0, Map map0, p p0) {
        A.checkNotNullParameter(shareClient0, "<this>");
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "targetAppKey");
        A.checkNotNullParameter(defaultTemplate0, "defaultTemplate");
        A.checkNotNullParameter(p0, "callback");
        ShareClientKt.getPartnerApi(shareClient0).validateDefault(s, defaultTemplate0).enqueue(new ApiCallback(p0, shareClient0, context0, map0, s) {
            final p $callback;
            final Context $context;
            final Map $serverCallbackArgs;
            final String $targetAppKey;
            final ShareClient $this_shareDefaultForPartner;

            {
                this.$callback = p0;
                this.$this_shareDefaultForPartner = shareClient0;
                this.$context = context0;
                this.$serverCallbackArgs = map0;
                this.$targetAppKey = s;
                super(false, 1, null);
            }

            public void onComplete(ValidationResult validationResult0, Throwable throwable0) {
                if(validationResult0 != null) {
                    try {
                        SharingResult sharingResult0 = KakaoTalkShareIntentClient.sharingResultFromResponse$default(this.$this_shareDefaultForPartner.getKakaotalkShareIntentClient(), this.$context, validationResult0, this.$serverCallbackArgs, this.$targetAppKey, null, 16, null);
                        this.$callback.invoke(sharingResult0, null);
                    }
                    catch(Throwable throwable1) {
                        this.$callback.invoke(null, throwable1);
                    }
                    return;
                }
                this.$callback.invoke(null, throwable0);
            }

            @Override  // com.kakao.sdk.network.ApiCallback
            public void onComplete(Object object0, Throwable throwable0) {
                this.onComplete(((ValidationResult)object0), throwable0);
            }
        });
    }

    public static void shareDefaultForPartner$default(ShareClient shareClient0, Context context0, String s, DefaultTemplate defaultTemplate0, Map map0, p p0, int v, Object object0) {
        if((v & 8) != 0) {
            map0 = null;
        }
        ShareClientKt.shareDefaultForPartner(shareClient0, context0, s, defaultTemplate0, map0, p0);
    }

    public static final void shareScrapForPartner(ShareClient shareClient0, Context context0, String s, String s1, p p0) {
        A.checkNotNullParameter(shareClient0, "<this>");
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "targetAppKey");
        A.checkNotNullParameter(s1, "url");
        A.checkNotNullParameter(p0, "callback");
        ShareClientKt.shareScrapForPartner$default(shareClient0, context0, s, s1, null, null, null, p0, 56, null);
    }

    public static final void shareScrapForPartner(ShareClient shareClient0, Context context0, String s, String s1, Long long0, p p0) {
        A.checkNotNullParameter(shareClient0, "<this>");
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "targetAppKey");
        A.checkNotNullParameter(s1, "url");
        A.checkNotNullParameter(p0, "callback");
        ShareClientKt.shareScrapForPartner$default(shareClient0, context0, s, s1, long0, null, null, p0, 0x30, null);
    }

    public static final void shareScrapForPartner(ShareClient shareClient0, Context context0, String s, String s1, Long long0, Map map0, p p0) {
        A.checkNotNullParameter(shareClient0, "<this>");
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "targetAppKey");
        A.checkNotNullParameter(s1, "url");
        A.checkNotNullParameter(p0, "callback");
        ShareClientKt.shareScrapForPartner$default(shareClient0, context0, s, s1, long0, map0, null, p0, 0x20, null);
    }

    public static final void shareScrapForPartner(ShareClient shareClient0, Context context0, String s, String s1, Long long0, Map map0, Map map1, p p0) {
        A.checkNotNullParameter(shareClient0, "<this>");
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "targetAppKey");
        A.checkNotNullParameter(s1, "url");
        A.checkNotNullParameter(p0, "callback");
        ShareClientKt.getPartnerApi(shareClient0).validateScrap(s, s1, long0, map0).enqueue(new ApiCallback(p0, shareClient0, context0, map1, s) {
            final p $callback;
            final Context $context;
            final Map $serverCallbackArgs;
            final String $targetAppKey;
            final ShareClient $this_shareScrapForPartner;

            {
                this.$callback = p0;
                this.$this_shareScrapForPartner = shareClient0;
                this.$context = context0;
                this.$serverCallbackArgs = map0;
                this.$targetAppKey = s;
                super(false, 1, null);
            }

            public void onComplete(ValidationResult validationResult0, Throwable throwable0) {
                if(validationResult0 != null) {
                    try {
                        SharingResult sharingResult0 = KakaoTalkShareIntentClient.sharingResultFromResponse$default(this.$this_shareScrapForPartner.getKakaotalkShareIntentClient(), this.$context, validationResult0, this.$serverCallbackArgs, this.$targetAppKey, null, 16, null);
                        this.$callback.invoke(sharingResult0, null);
                    }
                    catch(Throwable throwable1) {
                        this.$callback.invoke(null, throwable1);
                    }
                    return;
                }
                this.$callback.invoke(null, throwable0);
            }

            @Override  // com.kakao.sdk.network.ApiCallback
            public void onComplete(Object object0, Throwable throwable0) {
                this.onComplete(((ValidationResult)object0), throwable0);
            }
        });
    }

    public static void shareScrapForPartner$default(ShareClient shareClient0, Context context0, String s, String s1, Long long0, Map map0, Map map1, p p0, int v, Object object0) {
        ShareClientKt.shareScrapForPartner(shareClient0, context0, s, s1, ((v & 8) == 0 ? long0 : null), ((v & 16) == 0 ? map0 : null), ((v & 0x20) == 0 ? map1 : null), p0);
    }
}

