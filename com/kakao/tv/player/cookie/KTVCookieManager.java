package com.kakao.tv.player.cookie;

import android.webkit.CookieManager;
import com.kakao.tv.player.KakaoTVSDK;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.text.T;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\t\u001A\u00020\b2\"\u0010\u0007\u001A\u001E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004j\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\u0004\b\t\u0010\nR\"\u0010\f\u001A\u00020\u000B8\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\f\u0010\r\u001A\u0004\b\u000E\u0010\u000F\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001A\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001A\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001A\u0004\u0018\u00010\u00058BX\u0082\u0004¢\u0006\u0006\u001A\u0004\b\u0015\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/kakao/tv/player/cookie/KTVCookieManager;", "", "<init>", "()V", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "headers", "Lkotlin/L;", "putCookie", "(Ljava/util/HashMap;)V", "", "enable", "Z", "getEnable", "()Z", "setEnable", "(Z)V", "getCookie", "()Ljava/lang/String;", "cookie", "getKakaoCookie", "kakaoCookie", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KTVCookieManager {
    public static final KTVCookieManager INSTANCE;
    private static boolean enable;

    static {
        KTVCookieManager.INSTANCE = new KTVCookieManager();
    }

    private KTVCookieManager() {
        super();
    }

    private final String getCookie() {
        String s = this.getKakaoCookie();
        return s == null ? "" : s;
    }

    public final boolean getEnable() {
        return KTVCookieManager.enable;
    }

    private final String getKakaoCookie() {
        Object object0;
        try {
            object0 = Result.constructor-impl(CookieManager.getInstance().getCookie(KakaoTVSDK.getConfig().getPhaseData().getKakaoTVWebHost()));
        }
        catch(Throwable throwable0) {
            object0 = Result.constructor-impl(r.createFailure(throwable0));
        }
        if(Result.isFailure-impl(object0)) {
            object0 = null;
        }
        return (String)object0;
    }

    public final void putCookie(HashMap hashMap0) {
        A.checkNotNullParameter(hashMap0, "headers");
        String s = (String)hashMap0.get("Cookie");
        String s1 = KTVCookieManager.enable ? this.getCookie() : "";
        if(!T.isBlank(s1)) {
            if(s != null && !T.isBlank(s)) {
                hashMap0.put("Cookie", s + "; " + s1);
                return;
            }
            hashMap0.put("Cookie", s1);
        }
    }

    public final void setEnable(boolean z) {
        KTVCookieManager.enable = z;
    }
}

