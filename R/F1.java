package r;

import android.view.MenuItem;
import q.n;
import q.p;

public final class f1 implements n {
    public final k1 b;

    public f1(k1 k10) {
        super();
        this.b = k10;
    }

    @Override  // q.n
    public boolean onMenuItemSelected(p p0, MenuItem menuItem0) {
        j1 j10 = this.b.e;
        return j10 == null ? false : j10.onMenuItemClick(menuItem0);
    }

    @Override  // q.n
    public void onMenuModeChange(p p0) {
    }
}

