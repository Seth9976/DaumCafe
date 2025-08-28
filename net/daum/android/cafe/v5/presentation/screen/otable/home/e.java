package net.daum.android.cafe.v5.presentation.screen.otable.home;

import Ib.D0;
import android.view.View.OnLayoutChangeListener;
import android.view.View;
import net.daum.android.cafe.util.linkable.b;

public final class e implements View.OnLayoutChangeListener {
    public final D0 b;
    public final OtableHomeFragment c;

    public e(D0 d00, OtableHomeFragment otableHomeFragment0) {
        super();
        this.b = d00;
        this.c = otableHomeFragment0;
    }

    @Override  // android.view.View$OnLayoutChangeListener
    public final void onLayoutChange(View view0, int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7) {
        float f = this.b.mlRoot.getProgress();
        boolean z = true;
        OtableHomeFragment otableHomeFragment0 = this.c;
        otableHomeFragment0.getClass();
        if(1.0f - f != 1.0f) {
            z = false;
        }
        otableHomeFragment0.o().navigationBar.setTitleTextAlpha((1.0f - f > 0.3f ? 0.0f : 1.0f - 3.333333f * (1.0f - f)));
        otableHomeFragment0.o().navigationBar.setClickable(z);
        otableHomeFragment0.o().ctlProfileInfo.setClickable(z);
        otableHomeFragment0.o().tvTableDescription.setOnTouchListener((z ? ((b)otableHomeFragment0.w.getValue()) : null));
    }
}

