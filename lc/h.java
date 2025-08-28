package lc;

import Q4.i;
import com.google.android.material.appbar.AppBarLayout;

public final class h implements i {
    public final l a;

    public h(l l0) {
        super();
        this.a = l0;
    }

    @Override  // Q4.i
    public void onOffsetChanged(AppBarLayout appBarLayout0, int v) {
        int v1 = appBarLayout0.getTotalScrollRange();
        l l0 = this.a;
        if(-v1 == v) {
            l0.m.setSelected(true);
            l0.u = true;
            return;
        }
        if(v == 0) {
            l0.m.setSelected(false);
            l0.u = false;
        }
    }
}

