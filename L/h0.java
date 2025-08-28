package l;

import android.view.Menu;
import android.view.Window.Callback;
import q.p;
import r.f2;

public final class h0 implements Runnable {
    public final m0 b;

    public h0(m0 m00) {
        super();
        this.b = m00;
    }

    @Override
    public void run() {
        m0 m00 = this.b;
        Window.Callback window$Callback0 = m00.b;
        f2 f20 = m00.a;
        if(!m00.e) {
            f20.setMenuCallbacks(new j0(m00), new k0(m00));
            m00.e = true;
        }
        Menu menu0 = f20.getMenu();
        p p0 = menu0 instanceof p ? ((p)menu0) : null;
        if(p0 != null) {
            p0.stopDispatchingItemsChanged();
        }
        try {
            menu0.clear();
            if(!window$Callback0.onCreatePanelMenu(0, menu0) || !window$Callback0.onPreparePanel(0, null, menu0)) {
                menu0.clear();
                goto label_18;
            label_15:
                if(p0 == null) {
                    throw throwable0;
                }
                goto label_16;
            }
            goto label_18;
        }
        catch(Throwable throwable0) {
            goto label_15;
        }
    label_16:
        p0.startDispatchingItemsChanged();
        throw throwable0;
    label_18:
        if(p0 != null) {
            p0.startDispatchingItemsChanged();
        }
    }
}

