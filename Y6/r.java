package y6;

import android.view.View;
import v7.H;
import w6.a;

public final class r extends a {
    public final View b;

    public r(View view0) {
        super();
        this.b = view0;
    }

    @Override  // w6.a
    public final void d(H h0) {
        q q0 = new q(this.b, h0);
        h0.onSubscribe(q0);
        this.b.setOnFocusChangeListener(q0);
    }

    @Override  // w6.a
    public final Object getInitialValue() {
        return Boolean.valueOf(this.b.hasFocus());
    }
}

