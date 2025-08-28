package com.google.android.material.appbar;

import G0.H;
import G0.z;
import android.view.View;

public final class d implements H {
    public final AppBarLayout a;
    public final boolean b;

    public d(AppBarLayout appBarLayout0, boolean z) {
        super();
        this.a = appBarLayout0;
        this.b = z;
    }

    @Override  // G0.H
    public boolean perform(View view0, z z0) {
        this.a.setExpanded(this.b);
        return true;
    }
}

