package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info;

import Ib.y0;
import android.view.View.OnLayoutChangeListener;
import android.view.View;
import net.daum.android.cafe.util.linkable.b;

public final class h implements View.OnLayoutChangeListener {
    public final y0 b;
    public final OcafeProfileInfoFragment c;

    public h(y0 y00, OcafeProfileInfoFragment ocafeProfileInfoFragment0) {
        super();
        this.b = y00;
        this.c = ocafeProfileInfoFragment0;
    }

    @Override  // android.view.View$OnLayoutChangeListener
    public final void onLayoutChange(View view0, int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7) {
        b b0 = this.b.mlRoot.getProgress() == 0.0f ? ((b)this.c.u.getValue()) : null;
        this.b.tvProfileDescription.setOnTouchListener(b0);
    }
}

