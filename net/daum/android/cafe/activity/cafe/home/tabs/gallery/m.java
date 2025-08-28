package net.daum.android.cafe.activity.cafe.home.tabs.gallery;

import android.view.View.OnClickListener;
import android.view.View;

public final class m implements View.OnClickListener {
    public final p b;
    public final int c;
    public final int d;

    public m(p p0, int v, int v1) {
        super();
        this.b = p0;
        this.c = v;
        this.d = v1;
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        ((e)this.b.e).itemClick(this.c, this.d);
    }
}

