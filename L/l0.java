package l;

import android.view.View;

public final class l0 implements K {
    public final m0 a;

    public l0(m0 m00) {
        super();
        this.a = m00;
    }

    @Override  // l.K
    public View onCreatePanelView(int v) {
        return v == 0 ? new View(this.a.a.getContext()) : null;
    }

    @Override  // l.K
    public boolean onPreparePanel(int v) {
        if(v == 0) {
            m0 m00 = this.a;
            if(!m00.d) {
                m00.a.setMenuPrepared();
                m00.d = true;
            }
        }
        return false;
    }
}

