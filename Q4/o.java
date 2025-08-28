package Q4;

import android.view.View;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.G0;

public final class o implements Runnable {
    public final CoordinatorLayout b;
    public final View c;
    public final p d;

    public o(p p0, CoordinatorLayout coordinatorLayout0, View view0) {
        super();
        this.d = p0;
        this.b = coordinatorLayout0;
        this.c = view0;
    }

    @Override
    public void run() {
        View view0 = this.c;
        if(view0 != null) {
            p p0 = this.d;
            OverScroller overScroller0 = p0.f;
            if(overScroller0 != null) {
                boolean z = overScroller0.computeScrollOffset();
                CoordinatorLayout coordinatorLayout0 = this.b;
                if(z) {
                    p0.h(coordinatorLayout0, view0, p0.f.getCurrY());
                    G0.postOnAnimation(view0, this);
                    return;
                }
                p0.f(coordinatorLayout0, view0);
            }
        }
    }
}

