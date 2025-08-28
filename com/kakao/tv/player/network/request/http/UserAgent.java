package com.kakao.tv.player.network.request.http;

import B.e;
import android.content.Context;
import android.os.Build.VERSION;
import android.os.Build;
import androidx.compose.animation.j0;
import com.kakao.tv.player.utils.AndroidUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.text.T;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\n\u001A\u00020\t8\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\n\u0010\u000B\u001A\u0004\b\f\u0010\r\"\u0004\b\u000E\u0010\u000F¨\u0006\u0010"}, d2 = {"Lcom/kakao/tv/player/network/request/http/UserAgent;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lkotlin/L;", "build", "(Landroid/content/Context;)V", "", "data", "Ljava/lang/String;", "getData", "()Ljava/lang/String;", "setData", "(Ljava/lang/String;)V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class UserAgent {
    public static final UserAgent INSTANCE;
    private static String data;

    static {
        UserAgent.INSTANCE = new UserAgent();
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(System.getProperty("http.agent"));
        stringBuilder0.append("; Android ");
        stringBuilder0.append(Build.VERSION.RELEASE);
        stringBuilder0.append("; API ");
        stringBuilder0.append(Build.VERSION.SDK_INT);
        stringBuilder0.append("; ");
        UserAgent.data = j0.r(stringBuilder0, Build.MODEL, "; Monet-Android/3.4.1; kakaotv-player");
    }

    private UserAgent() {
        super();
    }

    public static final void build(Context context0) {
        A.checkNotNullParameter(context0, "context");
        if(!T.contains$default(UserAgent.data, "; tablet", false, 2, null) && !T.contains$default(UserAgent.data, "; mobile", false, 2, null)) {
            StringBuilder stringBuilder0 = e.x(UserAgent.data, "; ");
            stringBuilder0.append((AndroidUtils.isTablet(context0) ? "tablet" : "mobile"));
            UserAgent.data = stringBuilder0.toString();
        }
    }

    public final String getData() {
        return UserAgent.data;
    }

    public final void setData(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        UserAgent.data = s;
    }
}

