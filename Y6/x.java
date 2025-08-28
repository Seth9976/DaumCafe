package y6;

import android.view.View.OnLongClickListener;
import android.view.View;
import com.jakewharton.rxbinding2.internal.Notification;
import java.util.concurrent.Callable;
import v7.H;
import w7.b;

public final class x extends b implements View.OnLongClickListener {
    public final View c;
    public final H d;
    public final Callable e;

    public x(View view0, Callable callable0, H h0) {
        super();
        this.c = view0;
        this.d = h0;
        this.e = callable0;
    }

    @Override  // w7.b
    public final void a() {
        this.c.setOnLongClickListener(null);
    }

    @Override  // android.view.View$OnLongClickListener
    public boolean onLongClick(View view0) {
        H h0 = this.d;
        if(!this.isDisposed()) {
            try {
                if(((Boolean)this.e.call()).booleanValue()) {
                    h0.onNext(Notification.INSTANCE);
                    return true;
                }
            }
            catch(Exception exception0) {
                h0.onError(exception0);
                this.dispose();
            }
        }
        return false;
    }
}

