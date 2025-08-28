package lc;

import android.view.View.OnClickListener;
import android.view.View;
import kc.f;

public final class g implements View.OnClickListener {
    public final l b;
    public final long c;

    public g(l l0, long v) {
        super();
        this.b = l0;
        this.c = v;
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        ((f)this.b.s).requestDetailView(this.b.a, this.c);
    }
}

