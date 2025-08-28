package net.daum.mf.login.util;

import Ud.c;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.Window;
import androidx.core.view.i1;
import kotlin.jvm.internal.A;
import l.f;
import l.w;
import u0.h;

public final class b {
    public static final b INSTANCE;

    static {
        b.INSTANCE = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final Activity findActivity(Context context0) {
        A.checkNotNullParameter(context0, "context");
        while(context0 instanceof ContextWrapper) {
            if(context0 instanceof Activity) {
                return (Activity)context0;
            }
            context0 = ((ContextWrapper)context0).getBaseContext();
            A.checkNotNullExpressionValue(context0, "getBaseContext(...)");
        }
        return null;
    }

    public final void setupWebViewForTimer(w w0) {
        A.checkNotNullParameter(w0, "activity");
        w0.getLifecycle().addObserver(new a(w0));
    }

    public final void setupWindow(w w0) {
        A.checkNotNullParameter(w0, "activity");
        f f0 = w0.getSupportActionBar();
        if(f0 != null) {
            f0.hide();
        }
        Window window0 = w0.getWindow();
        window0.setBackgroundDrawable(h.getDrawable(w0, c.daum_login_sdk_slot_background));
        window0.addFlags(0x80000000);
        window0.setStatusBarColor(h.getColor(w0, c.daum_login_sdk_slot_background));
        i1.getInsetsController(window0, window0.getDecorView()).setAppearanceLightStatusBars(w0.getResources().getBoolean(Ud.b.daum_login_sdk_light_status_bar));
    }
}

