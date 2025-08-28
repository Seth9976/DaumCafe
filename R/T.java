package r;

import androidx.appcompat.widget.b;
import q.C;
import q.L;
import q.p;

public final class t implements C {
    public final b b;

    public t(b b0) {
        super();
        this.b = b0;
    }

    @Override  // q.C
    public void onCloseMenu(p p0, boolean z) {
        if(p0 instanceof L) {
            p0.getRootMenu().close(false);
        }
        C c0 = this.b.getCallback();
        if(c0 != null) {
            c0.onCloseMenu(p0, z);
        }
    }

    @Override  // q.C
    public boolean onOpenSubMenu(p p0) {
        b b0 = this.b;
        if(p0 == b0.d) {
            return false;
        }
        b0.D = ((L)p0).getItem().getItemId();
        C c0 = b0.getCallback();
        return c0 == null ? false : c0.onOpenSubMenu(p0);
    }
}

