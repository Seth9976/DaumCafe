package v;

import androidx.lifecycle.X;
import androidx.lifecycle.Y;

public final class i implements Y {
    public final z b;

    public i(z z0) {
        super();
        this.b = z0;
    }

    @Override  // androidx.lifecycle.Y
    public void onChanged(Object object0) {
        this.onChanged(((G)object0));
    }

    public void onChanged(G g0) {
        if(g0 != null) {
            this.b.m(g0);
            Q q0 = this.b.c;
            if(q0.s == null) {
                q0.s = new X();
            }
            Q.f(q0.s, null);
        }
    }
}

