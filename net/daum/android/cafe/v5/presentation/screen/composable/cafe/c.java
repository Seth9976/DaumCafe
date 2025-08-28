package net.daum.android.cafe.v5.presentation.screen.composable.cafe;

import U7.l;
import android.view.View.OnClickListener;
import android.view.View;

public final class c implements View.OnClickListener {
    public final int b;
    public final l c;

    public c(l l0, int v) {
        this.b = v;
        this.c = l0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        l l0 = this.c;
        if(this.b != 0) {
            l0.invoke("");
            return;
        }
        l0.invoke(view0.getId());
    }
}

