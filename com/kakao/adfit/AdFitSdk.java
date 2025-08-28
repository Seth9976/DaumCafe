package com.kakao.adfit;

import android.content.Context;
import com.kakao.adfit.n.b0;
import com.kakao.adfit.n.q;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0002\b\u000B\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\'\u0010\u000B\u001A\u00020\n2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\bH\u0007¢\u0006\u0004\b\u000B\u0010\fJ\u001F\u0010\u000E\u001A\u00020\n2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\r\u001A\u00020\u0006H\u0007¢\u0006\u0004\b\u000E\u0010\u000FJ\u000F\u0010\u0010\u001A\u00020\nH\u0007¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0013\u001A\u00020\n2\u0006\u0010\u0012\u001A\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001A\u00020\n2\u0006\u0010\u0015\u001A\u00020\u0011H\u0007¢\u0006\u0004\b\u0016\u0010\u0014J\u000F\u0010\u0017\u001A\u00020\u0006H\u0007¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001A\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001AR\u0014\u0010\u001B\u001A\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001B\u0010\u001A¨\u0006\u001C"}, d2 = {"Lcom/kakao/adfit/AdFitSdk;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "appKey", "", "appUserId", "Lkotlin/L;", "setKakaoUserId", "(Landroid/content/Context;Ljava/lang/String;J)V", "accountId", "setKakaoAccountId", "(Landroid/content/Context;Ljava/lang/String;)V", "clearKakaoAccountInfo", "", "restrictedAge", "setRestrictedAge", "(Z)V", "useConsent", "setGdprConsent", "getKakaoAid", "()Ljava/lang/String;", "SDK_VERSION", "Ljava/lang/String;", "BUILD_ID", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1}, xi = 0x30)
public final class AdFitSdk {
    public static final String BUILD_ID = "a9a6b89d-e184-435b-a9c0-c5672809071d";
    public static final AdFitSdk INSTANCE = null;
    public static final String SDK_VERSION = "3.15.3";

    static {
        AdFitSdk.INSTANCE = new AdFitSdk();
    }

    private AdFitSdk() {
        super();
    }

    public static final void clearKakaoAccountInfo() {
        q.a.a();
    }

    public static final String getKakaoAid() {
        return b0.a.a();
    }

    public static final void setGdprConsent(boolean z) {
        b0.a.b(Boolean.valueOf(z));
    }

    public static final void setKakaoAccountId(Context context0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "accountId");
        q.a.a(context0, s);
    }

    public static final void setKakaoUserId(Context context0, String s, long v) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "appKey");
        q.a.a(context0, s, v);
    }

    public static final void setRestrictedAge(boolean z) {
        b0.a.a(Boolean.valueOf(z));
    }
}

