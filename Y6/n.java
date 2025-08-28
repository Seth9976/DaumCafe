package y6;

import android.view.View.OnClickListener;
import android.view.View;
import com.jakewharton.rxbinding2.internal.Notification;
import v7.H;
import w7.b;

public final class n extends b implements View.OnClickListener {
    public final View c;
    public final H d;

    public n(View view0, H h0) {
        super();
        this.c = view0;
        this.d = h0;
    }

    @Override  // w7.b
    public final void a() {
        this.c.setOnClickListener(null);
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        if(!this.isDisposed()) {
            this.d.onNext(Notification.INSTANCE);
        }
    }
}

