package q;

import android.view.MenuItem;

public final class g implements Runnable {
    public final i b;
    public final MenuItem c;
    public final p d;
    public final h e;

    public g(h h0, i i0, MenuItem menuItem0, p p0) {
        super();
        this.e = h0;
        this.b = i0;
        this.c = menuItem0;
        this.d = p0;
    }

    @Override
    public void run() {
        i i0 = this.b;
        if(i0 != null) {
            this.e.b.B = true;
            i0.menu.close(false);
            this.e.b.B = false;
        }
        MenuItem menuItem0 = this.c;
        if(menuItem0.isEnabled() && menuItem0.hasSubMenu()) {
            this.d.performItemAction(menuItem0, 4);
        }
    }
}

