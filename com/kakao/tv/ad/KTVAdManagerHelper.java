package com.kakao.tv.ad;

import android.content.Context;
import com.kakao.tv.ad.http.HttpClient;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001E\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u00062\u0006\u0010\u0007\u001A\u00020\b2\u0006\u0010\t\u001A\u00020\n¨\u0006\u000B"}, d2 = {"Lcom/kakao/tv/ad/KTVAdManagerHelper;", "", "()V", "createDefaultAdManager", "Lcom/kakao/tv/ad/KTVAdManager;", "context", "Landroid/content/Context;", "httpClient", "Lcom/kakao/tv/ad/http/HttpClient;", "eventListener", "Lcom/kakao/tv/ad/KTVAdEventListener;", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class KTVAdManagerHelper {
    public static final KTVAdManagerHelper INSTANCE;

    static {
        KTVAdManagerHelper.INSTANCE = new KTVAdManagerHelper();
    }

    private KTVAdManagerHelper() {
        super();
    }

    public final KTVAdManager createDefaultAdManager(Context context0, HttpClient httpClient0, KTVAdEventListener kTVAdEventListener0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(httpClient0, "httpClient");
        A.checkNotNullParameter(kTVAdEventListener0, "eventListener");
        KTVAdProviderImpl kTVAdProviderImpl0 = new KTVAdProviderImpl(httpClient0);
        return new KTVAdManager(context0, kTVAdEventListener0, kTVAdProviderImpl0, new KTVAdTrackerImpl(kTVAdProviderImpl0));
    }
}

