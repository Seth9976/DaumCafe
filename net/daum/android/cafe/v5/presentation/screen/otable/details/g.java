package net.daum.android.cafe.v5.presentation.screen.otable.details;

import Ib.C0;
import android.view.View.OnScrollChangeListener;
import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.util.z0;

public final class g implements View.OnScrollChangeListener {
    public final C0 b;

    public g(C0 c00) {
        super();
        this.b = c00;
    }

    @Override  // android.view.View$OnScrollChangeListener
    public final void onScrollChange(View view0, int v, int v1, int v2, int v3) {
        A.checkNotNullExpressionValue(this.b.tvOtableName, "tvOtableName");
        int v4 = ViewKt.getLocationYOnScreen(this.b.tvOtableName);
        boolean z = this.b.tvOtableName.getHeight() + v4 - z0.getStatusBarHeight() - this.b.navigationBar.getHeight() <= 0;
        this.b.navigationBar.setTitleVisibility(z);
    }
}

