package r;

import android.view.View;
import androidx.appcompat.widget.b;

public final class p implements Runnable {
    public final s b;
    public final b c;

    public p(b b0, s s0) {
        this.c = b0;
        super();
        this.b = s0;
    }

    @Override
    public void run() {
        b b0 = this.c;
        q.p p0 = b0.d;
        if(p0 != null) {
            p0.changeMenuMode();
        }
        View view0 = (View)b0.i;
        if(view0 != null && view0.getWindowToken() != null) {
            s s0 = this.b;
            if(s0.tryShow()) {
                b0.y = s0;
            }
        }
        b0.A = null;
    }
}

