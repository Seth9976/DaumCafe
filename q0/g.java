package q0;

import android.view.ViewTreeObserver.OnPreDrawListener;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

public final class g implements ViewTreeObserver.OnPreDrawListener {
    public final CoordinatorLayout b;

    public g(CoordinatorLayout coordinatorLayout0) {
        super();
        this.b = coordinatorLayout0;
    }

    @Override  // android.view.ViewTreeObserver$OnPreDrawListener
    public boolean onPreDraw() {
        this.b.g(0);
        return true;
    }
}

