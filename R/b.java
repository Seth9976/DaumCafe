package r;

import android.view.View;
import androidx.core.view.a1;
import androidx.core.view.b1;

public final class b implements b1 {
    public boolean a;
    public int b;
    public final c c;

    public b(c c0) {
        super();
        this.c = c0;
        this.a = false;
    }

    @Override  // androidx.core.view.b1
    public void onAnimationCancel(View view0) {
        this.a = true;
    }

    @Override  // androidx.core.view.b1
    public void onAnimationEnd(View view0) {
        if(this.a) {
            return;
        }
        this.c.g = null;
        this.c.super.setVisibility(this.b);
    }

    @Override  // androidx.core.view.b1
    public void onAnimationStart(View view0) {
        c.a(this.c);
        this.a = false;
    }

    public b withFinalVisibility(a1 a10, int v) {
        this.c.g = a10;
        this.b = v;
        return this;
    }
}

