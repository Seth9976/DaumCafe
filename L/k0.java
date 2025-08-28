package l;

import android.view.MenuItem;
import android.view.Window.Callback;
import q.n;
import q.p;

public final class k0 implements n {
    public final m0 b;

    public k0(m0 m00) {
        super();
        this.b = m00;
    }

    @Override  // q.n
    public boolean onMenuItemSelected(p p0, MenuItem menuItem0) {
        return false;
    }

    @Override  // q.n
    public void onMenuModeChange(p p0) {
        boolean z = this.b.a.isOverflowMenuShowing();
        Window.Callback window$Callback0 = this.b.b;
        if(z) {
            window$Callback0.onPanelClosed(108, p0);
            return;
        }
        if(window$Callback0.onPreparePanel(0, null, p0)) {
            window$Callback0.onMenuOpened(108, p0);
        }
    }
}

