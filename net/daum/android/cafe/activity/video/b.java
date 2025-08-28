package net.daum.android.cafe.activity.video;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.T;

public final class b {
    public b(s s0) {
        super();
    }

    public final void startWithClipLinkId(Context context0, String s) {
        if(context0 != null && s != null && !T.isBlank(s)) {
            Intent intent0 = new Intent(context0, KakaoTVPlayerActivity.class);
            intent0.putExtra("clip_link_id", s);
            context0.startActivity(intent0);
        }
    }

    public final void startWithVid(Context context0, String s) {
        A.checkNotNullParameter(s, "vid");
        if(context0 != null && !T.isBlank(s)) {
            Intent intent0 = new Intent(context0, KakaoTVPlayerActivity.class);
            intent0.putExtra("clip_link_id", s + "@my");
            context0.startActivity(intent0);
        }
    }
}

