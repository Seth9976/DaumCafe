package y6;

import android.view.View;
import v7.A;
import v7.H;
import x6.c;

public final class m extends A {
    public final boolean b;
    public final View c;

    public m(View view0, boolean z) {
        super();
        this.c = view0;
        this.b = z;
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        if(!c.checkMainThread(h0)) {
            return;
        }
        l l0 = new l(this.c, this.b, h0);
        h0.onSubscribe(l0);
        this.c.addOnAttachStateChangeListener(l0);
    }
}

