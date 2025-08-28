package y6;

import android.view.View.OnAttachStateChangeListener;
import android.view.View;
import v7.H;
import w7.b;

public final class j extends b implements View.OnAttachStateChangeListener {
    public final View c;
    public final H d;

    public j(View view0, H h0) {
        super();
        this.c = view0;
        this.d = h0;
    }

    @Override  // w7.b
    public final void a() {
        this.c.removeOnAttachStateChangeListener(this);
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view0) {
        if(!this.isDisposed()) {
            g g0 = g.create(this.c);
            this.d.onNext(g0);
        }
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view0) {
        if(!this.isDisposed()) {
            h h0 = h.create(this.c);
            this.d.onNext(h0);
        }
    }
}

