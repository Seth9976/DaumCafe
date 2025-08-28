package net.daum.android.cafe.external;

import U7.a;
import android.content.Context;
import android.content.Intent;
import java.util.Map;
import kotlin.L;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseAppCompatActivity;

public final class c implements a {
    public final KakaoTalkGiftEventCollector b;
    public final Context c;
    public final o d;
    public final String e;
    public final String f;

    public c(KakaoTalkGiftEventCollector kakaoTalkGiftEventCollector0, Context context0, o o0, String s, String s1) {
        super();
        this.b = kakaoTalkGiftEventCollector0;
        this.c = context0;
        this.d = o0;
        this.e = s;
        this.f = s1;
    }

    @Override  // U7.a
    public final Object invoke() {
        this.b.getClass();
        Context context0 = this.c;
        Intent intent0 = l.INSTANCE.resolveIntent(context0, this.d);
        if(intent0 == null) {
            KakaoTalkGiftEventCollector.a(context0, Z0.ProfileViewUserInfo_alert_talk_gift_need_install, null, Z0.install, new d(context0, 1));
        }
        else {
            context0.startActivity(intent0);
        }
        if(context0 instanceof CafeNewBaseAppCompatActivity) {
            Map map0 = new net.daum.android.cafe.external.tiara.a().grpCode(this.e).senderId(LoginFacade.INSTANCE.getUserId()).receiverId(this.f).build();
            net.daum.android.cafe.activity.a.clickCode$default(((net.daum.android.cafe.activity.a)context0), Layer.kakaotalk_gift_btn, null, null, map0, 6, null);
        }
        return L.INSTANCE;
    }
}

