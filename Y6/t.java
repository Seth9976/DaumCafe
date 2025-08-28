package y6;

import A7.q;
import android.view.KeyEvent;
import android.view.View.OnKeyListener;
import android.view.View;
import v7.H;
import w7.b;

public final class t extends b implements View.OnKeyListener {
    public final View c;
    public final q d;
    public final H e;

    public t(View view0, q q0, H h0) {
        super();
        this.c = view0;
        this.d = q0;
        this.e = h0;
    }

    @Override  // w7.b
    public final void a() {
        this.c.setOnKeyListener(null);
    }

    @Override  // android.view.View$OnKeyListener
    public boolean onKey(View view0, int v, KeyEvent keyEvent0) {
        H h0 = this.e;
        if(!this.isDisposed()) {
            try {
                if(this.d.test(keyEvent0)) {
                    h0.onNext(keyEvent0);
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

