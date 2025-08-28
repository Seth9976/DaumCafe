package I5;

import G5.u;
import L5.v;
import c6.b;

public final class j {
    public final b a;

    public j(b b0) {
        super();
        this.a = b0;
    }

    public void setupListener(v v0) {
        if(v0 == null) {
            g.getLogger().w("Didn\'t successfully register with UserMetadata for rollouts listener");
            return;
        }
        new e(v0);
        A3.b b0 = new A3.b(23);
        ((u)this.a).whenAvailable(b0);
    }
}

