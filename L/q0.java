package l;

import android.view.View;
import androidx.core.view.c1;

public final class q0 extends c1 {
    public final u0 a;

    public q0(u0 u00) {
        this.a = u00;
        super();
    }

    @Override  // androidx.core.view.c1
    public void onAnimationEnd(View view0) {
        this.a.z = null;
        this.a.e.requestLayout();
    }
}

