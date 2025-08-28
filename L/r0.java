package l;

import android.view.View;
import androidx.core.view.d1;

public final class r0 implements d1 {
    public final u0 a;

    public r0(u0 u00) {
        super();
        this.a = u00;
    }

    @Override  // androidx.core.view.d1
    public void onAnimationUpdate(View view0) {
        ((View)this.a.e.getParent()).invalidate();
    }
}

