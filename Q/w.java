package q;

import android.view.MenuItem.OnActionExpandListener;
import android.view.MenuItem;

public final class w implements MenuItem.OnActionExpandListener {
    public final MenuItem.OnActionExpandListener a;
    public final y b;

    public w(y y0, MenuItem.OnActionExpandListener menuItem$OnActionExpandListener0) {
        super();
        this.b = y0;
        this.a = menuItem$OnActionExpandListener0;
    }

    @Override  // android.view.MenuItem$OnActionExpandListener
    public boolean onMenuItemActionCollapse(MenuItem menuItem0) {
        MenuItem menuItem1 = this.b.c(menuItem0);
        return this.a.onMenuItemActionCollapse(menuItem1);
    }

    @Override  // android.view.MenuItem$OnActionExpandListener
    public boolean onMenuItemActionExpand(MenuItem menuItem0) {
        MenuItem menuItem1 = this.b.c(menuItem0);
        return this.a.onMenuItemActionExpand(menuItem1);
    }
}

