package net.daum.android.cafe.activity.popular.view;

import android.view.View;
import androidx.core.view.b;
import kotlin.jvm.internal.A;

public final class u extends b {
    @Override  // androidx.core.view.b
    public void onInitializeAccessibilityNodeInfo(View view0, G0.u u0) {
        A.checkNotNullParameter(view0, "host");
        A.checkNotNullParameter(u0, "info");
        super.onInitializeAccessibilityNodeInfo(view0, u0);
        u0.setHeading(true);
        u0.setClassName("javaClass");
    }
}

