package l;

import android.view.MenuItem;
import r.c2;

public final class i0 implements c2 {
    public final m0 a;

    public i0(m0 m00) {
        super();
        this.a = m00;
    }

    @Override  // r.c2
    public boolean onMenuItemClick(MenuItem menuItem0) {
        return this.a.b.onMenuItemSelected(0, menuItem0);
    }
}

