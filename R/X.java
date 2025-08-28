package r;

import android.view.MenuItem;
import androidx.appcompat.widget.ActionMenuView;
import q.n;
import q.p;

public final class x implements n {
    public final ActionMenuView b;

    public x(ActionMenuView actionMenuView0) {
        super();
        this.b = actionMenuView0;
    }

    @Override  // q.n
    public boolean onMenuItemSelected(p p0, MenuItem menuItem0) {
        y y0 = this.b.B;
        return y0 != null && ((V1)y0).onMenuItemClick(menuItem0);
    }

    @Override  // q.n
    public void onMenuModeChange(p p0) {
        n n0 = this.b.w;
        if(n0 != null) {
            n0.onMenuModeChange(p0);
        }
    }
}

