package coil.util;

import U7.a;
import android.graphics.drawable.Animatable2.AnimationCallback;
import android.graphics.drawable.Drawable;

public final class h extends Animatable2.AnimationCallback {
    public final a a;
    public final a b;

    public h(a a0, a a1) {
        this.a = a0;
        this.b = a1;
        super();
    }

    @Override  // android.graphics.drawable.Animatable2$AnimationCallback
    public void onAnimationEnd(Drawable drawable0) {
        a a0 = this.b;
        if(a0 != null) {
            a0.invoke();
        }
    }

    @Override  // android.graphics.drawable.Animatable2$AnimationCallback
    public void onAnimationStart(Drawable drawable0) {
        a a0 = this.a;
        if(a0 != null) {
            a0.invoke();
        }
    }
}

