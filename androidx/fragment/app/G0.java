package androidx.fragment.app;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.core.view.Q;

public final class g0 implements Q {
    public final A0 a;

    public g0(A0 a00) {
        super();
        this.a = a00;
    }

    @Override  // androidx.core.view.Q
    public void onCreateMenu(Menu menu0, MenuInflater menuInflater0) {
        this.a.k(menu0, menuInflater0);
    }

    @Override  // androidx.core.view.Q
    public void onMenuClosed(Menu menu0) {
        this.a.q(menu0);
    }

    @Override  // androidx.core.view.Q
    public boolean onMenuItemSelected(MenuItem menuItem0) {
        return this.a.p(menuItem0);
    }

    @Override  // androidx.core.view.Q
    public void onPrepareMenu(Menu menu0) {
        this.a.t(menu0);
    }
}

