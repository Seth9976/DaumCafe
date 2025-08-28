package r;

import android.view.View;
import androidx.core.view.c1;

public final class e2 extends c1 {
    public boolean a;
    public final int b;
    public final f2 c;

    public e2(f2 f20, int v) {
        this.c = f20;
        this.b = v;
        super();
        this.a = false;
    }

    @Override  // androidx.core.view.c1
    public void onAnimationCancel(View view0) {
        this.a = true;
    }

    @Override  // androidx.core.view.c1
    public void onAnimationEnd(View view0) {
        if(!this.a) {
            this.c.a.setVisibility(this.b);
        }
    }

    @Override  // androidx.core.view.c1
    public void onAnimationStart(View view0) {
        this.c.a.setVisibility(0);
    }
}

