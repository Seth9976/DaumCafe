package y6;

import android.view.View.OnLayoutChangeListener;
import android.view.View;
import v7.H;
import w7.b;

public final class v extends b implements View.OnLayoutChangeListener {
    public final View c;
    public final H d;

    public v(View view0, H h0) {
        super();
        this.c = view0;
        this.d = h0;
    }

    @Override  // w7.b
    public final void a() {
        this.c.removeOnLayoutChangeListener(this);
    }

    @Override  // android.view.View$OnLayoutChangeListener
    public void onLayoutChange(View view0, int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7) {
        if(!this.isDisposed()) {
            u u0 = u.create(view0, v, v1, v2, v3, v4, v5, v6, v7);
            this.d.onNext(u0);
        }
    }
}

