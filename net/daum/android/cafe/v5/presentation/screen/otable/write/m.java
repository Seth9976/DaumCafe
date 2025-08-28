package net.daum.android.cafe.v5.presentation.screen.otable.write;

import Ib.r;
import android.view.View.OnFocusChangeListener;
import android.view.View;
import net.daum.android.cafe.extension.ViewKt;

public final class m implements View.OnFocusChangeListener {
    public final r b;

    public m(r r0) {
        super();
        this.b = r0;
    }

    @Override  // android.view.View$OnFocusChangeListener
    public final void onFocusChange(View view0, boolean z) {
        ViewKt.setVisibleOrGone(this.b.keditorToolbar, !z);
    }
}

