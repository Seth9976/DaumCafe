package y6;

import A7.q;
import android.view.MotionEvent;
import android.view.View.OnHoverListener;
import android.view.View;
import v7.H;
import w7.b;

public final class s extends b implements View.OnHoverListener {
    public final View c;
    public final q d;
    public final H e;

    public s(View view0, q q0, H h0) {
        super();
        this.c = view0;
        this.d = q0;
        this.e = h0;
    }

    @Override  // w7.b
    public final void a() {
        this.c.setOnHoverListener(null);
    }

    @Override  // android.view.View$OnHoverListener
    public boolean onHover(View view0, MotionEvent motionEvent0) {
        H h0 = this.e;
        if(!this.isDisposed()) {
            try {
                if(this.d.test(motionEvent0)) {
                    h0.onNext(motionEvent0);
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

