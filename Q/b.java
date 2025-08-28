package q;

import androidx.appcompat.view.menu.ActionMenuItemView;
import r.N0;

public final class b extends N0 {
    public final ActionMenuItemView k;

    public b(ActionMenuItemView actionMenuItemView0) {
        this.k = actionMenuItemView0;
        super(actionMenuItemView0);
    }

    @Override  // r.N0
    public H getPopup() {
        c c0 = this.k.g;
        return c0 == null ? null : c0.getPopup();
    }

    @Override  // r.N0
    public final boolean onForwardingStarted() {
        o o0 = this.k.e;
        if(o0 != null && o0.invokeItem(this.k.b)) {
            H h0 = this.getPopup();
            return h0 != null && h0.isShowing();
        }
        return false;
    }
}

