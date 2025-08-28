package s5;

import android.view.View;
import androidx.core.view.K1;
import androidx.core.view.b0;

public final class j implements b0 {
    public final v b;

    public j(v v0) {
        super();
        this.b = v0;
    }

    @Override  // androidx.core.view.b0
    public K1 onApplyWindowInsets(View view0, K1 k10) {
        this.b.p = k10.getSystemWindowInsetBottom();
        this.b.q = k10.getSystemWindowInsetLeft();
        this.b.r = k10.getSystemWindowInsetRight();
        this.b.e();
        return k10;
    }
}

