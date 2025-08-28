package androidx.core.view;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.widget.b;
import q.s;

public abstract class e {
    public final Context a;
    public c b;
    public d c;

    public e(Context context0) {
        super();
        this.a = context0;
    }

    public Context getContext() {
        return this.a;
    }

    public boolean hasSubMenu() {
        return false;
    }

    public boolean isVisible() {
        return true;
    }

    public abstract View onCreateActionView();

    public View onCreateActionView(MenuItem menuItem0) {
        return this.onCreateActionView();
    }

    public boolean onPerformDefaultAction() {
        return false;
    }

    public void onPrepareSubMenu(SubMenu subMenu0) {
    }

    public boolean overridesItemVisibility() {
        return false;
    }

    public void refreshVisibility() {
        if(this.c != null && this.overridesItemVisibility()) {
            ((s)this.c).onActionProviderVisibilityChanged(this.isVisible());
        }
    }

    public void reset() {
        this.c = null;
        this.b = null;
    }

    public void setSubUiVisibilityListener(c c0) {
        this.b = c0;
    }

    public void setVisibilityListener(d d0) {
        if(this.c != null && d0 != null) {
            Log.w("ActionProvider(support)", "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + this.getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.c = d0;
    }

    public void subUiVisibilityChanged(boolean z) {
        c c0 = this.b;
        if(c0 != null) {
            ((b)c0).onSubUiVisibilityChanged(z);
        }
    }
}

