package y6;

import android.view.View.OnAttachStateChangeListener;
import android.view.View;
import com.jakewharton.rxbinding2.internal.Notification;
import v7.H;
import w7.b;

public final class l extends b implements View.OnAttachStateChangeListener {
    public final View c;
    public final boolean d;
    public final H e;

    public l(View view0, boolean z, H h0) {
        super();
        this.c = view0;
        this.d = z;
        this.e = h0;
    }

    @Override  // w7.b
    public final void a() {
        this.c.removeOnAttachStateChangeListener(this);
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view0) {
        if(this.d && !this.isDisposed()) {
            this.e.onNext(Notification.INSTANCE);
        }
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view0) {
        if(!this.d && !this.isDisposed()) {
            this.e.onNext(Notification.INSTANCE);
        }
    }
}

