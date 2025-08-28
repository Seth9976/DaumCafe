package v;

import androidx.lifecycle.X;
import androidx.lifecycle.Y;

public final class n implements Y {
    public final z b;

    public n(z z0) {
        super();
        this.b = z0;
    }

    public void onChanged(Boolean boolean0) {
        if(boolean0.booleanValue()) {
            this.b.f(1);
            this.b.dismiss();
            Q q0 = this.b.c;
            if(q0.y == null) {
                q0.y = new X();
            }
            Q.f(q0.y, Boolean.FALSE);
        }
    }

    @Override  // androidx.lifecycle.Y
    public void onChanged(Object object0) {
        this.onChanged(((Boolean)object0));
    }
}

