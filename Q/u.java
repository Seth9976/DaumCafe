package q;

import android.content.Context;
import android.view.ActionProvider.VisibilityListener;
import android.view.ActionProvider;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.core.view.d;
import androidx.core.view.e;

public final class u extends e implements ActionProvider.VisibilityListener {
    public d d;
    public final ActionProvider e;
    public final y f;

    public u(y y0, Context context0, ActionProvider actionProvider0) {
        this.f = y0;
        super(context0);
        this.e = actionProvider0;
    }

    @Override  // androidx.core.view.e
    public boolean hasSubMenu() {
        return this.e.hasSubMenu();
    }

    @Override  // androidx.core.view.e
    public boolean isVisible() {
        return this.e.isVisible();
    }

    @Override  // android.view.ActionProvider$VisibilityListener
    public void onActionProviderVisibilityChanged(boolean z) {
        d d0 = this.d;
        if(d0 != null) {
            ((s)d0).onActionProviderVisibilityChanged(z);
        }
    }

    @Override  // androidx.core.view.e
    public View onCreateActionView() {
        return this.e.onCreateActionView();
    }

    @Override  // androidx.core.view.e
    public View onCreateActionView(MenuItem menuItem0) {
        return this.e.onCreateActionView(menuItem0);
    }

    @Override  // androidx.core.view.e
    public boolean onPerformDefaultAction() {
        return this.e.onPerformDefaultAction();
    }

    @Override  // androidx.core.view.e
    public void onPrepareSubMenu(SubMenu subMenu0) {
        this.f.getClass();
        this.e.onPrepareSubMenu(subMenu0);
    }

    @Override  // androidx.core.view.e
    public boolean overridesItemVisibility() {
        return this.e.overridesItemVisibility();
    }

    @Override  // androidx.core.view.e
    public void refreshVisibility() {
        this.e.refreshVisibility();
    }

    @Override  // androidx.core.view.e
    public void setVisibilityListener(d d0) {
        this.d = d0;
        this.e.setVisibilityListener((d0 == null ? null : this));
    }
}

