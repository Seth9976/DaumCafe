package q;

import android.view.MenuItem.OnMenuItemClickListener;
import android.view.MenuItem;

public final class x implements MenuItem.OnMenuItemClickListener {
    public final MenuItem.OnMenuItemClickListener a;
    public final y b;

    public x(y y0, MenuItem.OnMenuItemClickListener menuItem$OnMenuItemClickListener0) {
        super();
        this.b = y0;
        this.a = menuItem$OnMenuItemClickListener0;
    }

    @Override  // android.view.MenuItem$OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem0) {
        MenuItem menuItem1 = this.b.c(menuItem0);
        return this.a.onMenuItemClick(menuItem1);
    }
}

