package td;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;

public final class a {
    public static final int $stable;
    public static final a INSTANCE;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void startTableHome(Context context0, long v) {
        A.checkNotNullParameter(context0, "context");
        context0.startActivity(new Intent("android.intent.action.VIEW", Uri.parse((androidx.compose.ui.contentcapture.a.p(context0.getString(Z0.kakao_extra_scheme), "://kakaolink") + "?action=tablehome&tableid=" + v))));
    }

    public final void startTablePost(Context context0, long v, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "postId");
        context0.startActivity(new Intent("android.intent.action.VIEW", Uri.parse((androidx.compose.ui.contentcapture.a.p(context0.getString(Z0.kakao_extra_scheme), "://kakaolink") + "?action=tablepost&tableid=" + v + "&postid=" + s))));
    }
}

