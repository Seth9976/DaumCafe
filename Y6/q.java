package y6;

import android.view.View.OnFocusChangeListener;
import android.view.View;
import v7.H;
import w7.b;

public final class q extends b implements View.OnFocusChangeListener {
    public final View c;
    public final H d;

    public q(View view0, H h0) {
        super();
        this.c = view0;
        this.d = h0;
    }

    @Override  // w7.b
    public final void a() {
        this.c.setOnFocusChangeListener(null);
    }

    @Override  // android.view.View$OnFocusChangeListener
    public void onFocusChange(View view0, boolean z) {
        if(!this.isDisposed()) {
            this.d.onNext(Boolean.valueOf(z));
        }
    }
}

