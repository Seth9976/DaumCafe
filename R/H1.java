package r;

import android.view.View;
import q.H;

public final class h1 extends N0 {
    public final k1 k;

    public h1(k1 k10, View view0) {
        this.k = k10;
        super(view0);
    }

    @Override  // r.N0
    public H getPopup() {
        return this.k.d.getPopup();
    }

    @Override  // r.N0
    public final boolean onForwardingStarted() {
        this.k.show();
        return true;
    }

    @Override  // r.N0
    public final boolean onForwardingStopped() {
        this.k.dismiss();
        return true;
    }
}

