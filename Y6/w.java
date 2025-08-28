package y6;

import android.view.View.OnLayoutChangeListener;
import android.view.View;
import com.jakewharton.rxbinding2.internal.Notification;
import v7.H;
import w7.b;

public final class w extends b implements View.OnLayoutChangeListener {
    public final View c;
    public final H d;

    public w(View view0, H h0) {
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
            this.d.onNext(Notification.INSTANCE);
        }
    }
}

