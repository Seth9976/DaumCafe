package net.daum.android.cafe.external;

import U7.a;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.kakao.sdk.share.ShareClient;
import java.net.URLDecoder;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.collections.F0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.util.AppStateSender;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.v5.presentation.screen.composable.cafe.g;

public final class b {
    public static final int $stable;
    public static final b INSTANCE;

    static {
        b.INSTANCE = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static void a(Context context0, a a0) {
        if(ShareClient.Companion.getInstance().isKakaoTalkSharingAvailable(context0)) {
            a0.invoke();
            return;
        }
        try {
            context0.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.kakao.talk")));
        }
        catch(Exception unused_ex) {
            x0.showToast(context0, Z0.sharing_failed);
        }
    }

    public static LinkedHashMap b(Map map0) {
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(F0.mapCapacity(map0.size()));
        for(Object object0: map0.entrySet()) {
            linkedHashMap0.put(URLDecoder.decode(((String)((Map.Entry)object0).getKey()), "UTF-8"), ((Map.Entry)object0).getValue());
        }
        LinkedHashMap linkedHashMap1 = new LinkedHashMap(F0.mapCapacity(linkedHashMap0.size()));
        for(Object object1: linkedHashMap0.entrySet()) {
            linkedHashMap1.put(((Map.Entry)object1).getKey(), URLDecoder.decode(((String)((Map.Entry)object1).getValue()), "UTF-8"));
        }
        return linkedHashMap1;
    }

    public static void c(Context context0, Throwable throwable0) {
        x0.showToast(context0, Z0.sharing_failed);
        AppStateSender.sendLog("KAKAOLINK_V2", "result:" + throwable0);
    }

    public static final void share(Context context0, String s, String s1, Map map0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "text");
        A.checkNotNullParameter(s1, "imageUrl");
        A.checkNotNullParameter(map0, "schemeParams");
        b.share$default(context0, s, s1, map0, null, 0, 0x30, null);
    }

    public static final void share(Context context0, String s, String s1, Map map0, String s2) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "text");
        A.checkNotNullParameter(s1, "imageUrl");
        A.checkNotNullParameter(map0, "schemeParams");
        b.share$default(context0, s, s1, map0, s2, 0, 0x20, null);
    }

    public static final void share(Context context0, String s, String s1, Map map0, String s2, int v) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "text");
        A.checkNotNullParameter(s1, "imageUrl");
        A.checkNotNullParameter(map0, "schemeParams");
        net.daum.android.cafe.external.a a0 = new net.daum.android.cafe.external.a(context0, s, s1, map0, s2, v);
        b.INSTANCE.getClass();
        b.a(context0, a0);
    }

    public static void share$default(Context context0, String s, String s1, Map map0, String s2, int v, int v1, Object object0) {
        if((v1 & 16) != 0) {
            s2 = null;
        }
        if((v1 & 0x20) != 0) {
            v = Z0.kakao_link_button;
        }
        b.share(context0, s, s1, map0, s2, v);
    }

    public final void shareCustom(Context context0, String s, long v, Map map0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "appKey");
        A.checkNotNullParameter(map0, "templateArgs");
        b.a(context0, new g(context0, s, v, map0));
    }

    public static void shareCustom$default(b b0, Context context0, String s, long v, Map map0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            s = context0.getString(Z0.kakao_extra_app_key);
            A.checkNotNullExpressionValue(s, "getString(...)");
        }
        b0.shareCustom(context0, s, v, map0);
    }
}

