package y6;

import A7.q;
import android.view.DragEvent;
import android.view.View.OnDragListener;
import android.view.View;
import v7.H;
import w7.b;

public final class o extends b implements View.OnDragListener {
    public final View c;
    public final q d;
    public final H e;

    public o(View view0, q q0, H h0) {
        super();
        this.c = view0;
        this.d = q0;
        this.e = h0;
    }

    @Override  // w7.b
    public final void a() {
        this.c.setOnDragListener(null);
    }

    @Override  // android.view.View$OnDragListener
    public boolean onDrag(View view0, DragEvent dragEvent0) {
        H h0 = this.e;
        if(!this.isDisposed()) {
            try {
                if(this.d.test(dragEvent0)) {
                    h0.onNext(dragEvent0);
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

