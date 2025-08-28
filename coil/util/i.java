package coil.util;

import I1.c;
import U7.a;
import android.graphics.drawable.Drawable;

public final class i extends c {
    public final a b;
    public final a c;

    public i(a a0, a a1) {
        this.b = a0;
        this.c = a1;
        super();
    }

    @Override  // I1.c
    public void onAnimationEnd(Drawable drawable0) {
        a a0 = this.c;
        if(a0 != null) {
            a0.invoke();
        }
    }

    @Override  // I1.c
    public void onAnimationStart(Drawable drawable0) {
        a a0 = this.b;
        if(a0 != null) {
            a0.invoke();
        }
    }
}

