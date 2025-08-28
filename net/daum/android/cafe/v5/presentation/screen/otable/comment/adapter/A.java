package net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter;

import android.view.View.OnClickListener;
import android.view.View;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.Q;

public final class a implements View.OnClickListener {
    public final int b;
    public final e c;

    public a(e e0, int v) {
        this.b = v;
        this.c = e0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        if(this.b != 0) {
            ((Q)this.c.e).foldKeyboard();
            return;
        }
        ((Q)this.c.e).foldKeyboard();
    }
}

