package net.daum.android.cafe.v5.presentation.base;

import android.app.Activity;
import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.util.h0;
import u0.h;

public abstract class l {
    public static final void a(Activity activity0, boolean z) {
        View view0 = activity0.getWindow().getDecorView();
        A.checkNotNullExpressionValue(view0, "getDecorView(...)");
        int v = view0.getSystemUiVisibility();
        view0.setSystemUiVisibility((z ? v | 0x2000 : v & 0xFFFFDFFF));
    }

    public static final void setDefaultStatusBar(Activity activity0) {
        A.checkNotNullParameter(activity0, "<this>");
        int v = Q0.bg_1_white;
        activity0.getWindow().setStatusBarColor(h.getColor(activity0, v));
        l.a(activity0, !h0.INSTANCE.isNightMode());
    }

    public static final void setTranslucentStatusBar(Activity activity0, boolean z) {
        A.checkNotNullParameter(activity0, "<this>");
        int v = Q0.transparent;
        activity0.getWindow().setStatusBarColor(h.getColor(activity0, v));
        l.a(activity0, z);
    }
}

