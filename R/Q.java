package r;

import androidx.appcompat.widget.b;
import q.H;

public final class q extends N0 {
    public final r k;

    public q(r r0, r r1) {
        this.k = r0;
        super(r1);
    }

    @Override  // r.N0
    public H getPopup() {
        s s0 = this.k.b.y;
        return s0 == null ? null : s0.getPopup();
    }

    @Override  // r.N0
    public boolean onForwardingStarted() {
        this.k.b.showOverflowMenu();
        return true;
    }

    @Override  // r.N0
    public boolean onForwardingStopped() {
        b b0 = this.k.b;
        if(b0.A != null) {
            return false;
        }
        b0.hideOverflowMenu();
        return true;
    }
}

