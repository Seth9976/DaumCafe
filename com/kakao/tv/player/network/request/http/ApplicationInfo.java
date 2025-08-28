package com.kakao.tv.player.network.request.http;

import android.content.Context;
import com.kakao.tv.player.KakaoTVSDK;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.text.N;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001A\u00020\u00048F¢\u0006\u0006\u001A\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001A\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001A\u0004\b\t\u0010\nR\u0011\u0010\u000B\u001A\u00020\u00048F¢\u0006\u0006\u001A\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/kakao/tv/player/network/request/http/ApplicationInfo;", "", "()V", "appVersion", "", "getAppVersion", "()Ljava/lang/String;", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "from", "getFrom", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class ApplicationInfo {
    public static final ApplicationInfo INSTANCE;

    static {
        ApplicationInfo.INSTANCE = new ApplicationInfo();
    }

    private ApplicationInfo() {
        super();
    }

    public final String getAppVersion() {
        Object object0;
        try {
            object0 = Result.constructor-impl(this.getContext().getPackageManager().getPackageInfo(this.getContext().getPackageName(), 0).versionName);
        }
        catch(Throwable throwable0) {
            object0 = Result.constructor-impl(r.createFailure(throwable0));
        }
        if(Result.isFailure-impl(object0)) {
            object0 = null;
        }
        return ((String)object0) == null ? "" : ((String)object0);
    }

    private final Context getContext() {
        return KakaoTVSDK.getApplicationContext();
    }

    public final String getFrom() {
        String s = this.getContext().getApplicationInfo().packageName;
        A.checkNotNullExpressionValue(s, "context.applicationInfo.packageName");
        if(N.startsWith$default(s, "com.kakao.talk", false, 2, null)) {
            return "talk";
        }
        String s1 = this.getContext().getApplicationInfo().packageName;
        A.checkNotNullExpressionValue(s1, "context.applicationInfo.packageName");
        return N.startsWith$default(s1, "com.kakao.story", false, 2, null) ? "story" : "app";
    }
}

