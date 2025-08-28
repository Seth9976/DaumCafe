package l;

import q.C;
import q.p;

public final class j0 implements C {
    public boolean b;
    public final m0 c;

    public j0(m0 m00) {
        super();
        this.c = m00;
    }

    @Override  // q.C
    public void onCloseMenu(p p0, boolean z) {
        if(this.b) {
            return;
        }
        this.b = true;
        this.c.a.dismissPopupMenus();
        this.c.b.onPanelClosed(108, p0);
        this.b = false;
    }

    @Override  // q.C
    public boolean onOpenSubMenu(p p0) {
        this.c.b.onMenuOpened(108, p0);
        return true;
    }
}

