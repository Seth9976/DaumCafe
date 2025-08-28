package net.daum.android.cafe.activity.webbrowser;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.f;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import j.p;
import k6.s;
import kotlin.jvm.internal.A;

public final class a {
    public static final int $stable;
    public static final a INSTANCE;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final f createResultLauncher(J j0, U7.a a0, U7.a a1) {
        A.checkNotNullParameter(j0, "fragment");
        f f0 = j0.registerForActivityResult(new p(), new s(j0, 6, a0, a1));
        A.checkNotNullExpressionValue(f0, "registerForActivityResult(...)");
        return f0;
    }

    public final f createResultLauncher(O o0, U7.a a0, U7.a a1) {
        A.checkNotNullParameter(o0, "activity");
        return o0.registerForActivityResult(new p(), new s(o0, 5, a0, a1));
    }

    public static f createResultLauncher$default(a a0, J j0, U7.a a1, U7.a a2, int v, Object object0) {
        if((v & 2) != 0) {
            a1 = null;
        }
        if((v & 4) != 0) {
            a2 = null;
        }
        return a0.createResultLauncher(j0, a1, a2);
    }

    public static f createResultLauncher$default(a a0, O o0, U7.a a1, U7.a a2, int v, Object object0) {
        if((v & 2) != 0) {
            a1 = null;
        }
        if((v & 4) != 0) {
            a2 = null;
        }
        return a0.createResultLauncher(o0, a1, a2);
    }

    public static final Intent newIntent(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return a.newIntentBuilder(context0).get();
    }

    public static final i newIntentBuilder(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return WebBrowserActivity.Companion.intent(context0).url("https://member.daum.net/m/namecheck.daum?svcCode=2&rtnUrl=https://m.cafe.daum.net&cancelUrl=https://m.daum.net").returnUrl("https://m.cafe.daum.net/").cancelUrl("https://m.daum.net/");
    }
}

