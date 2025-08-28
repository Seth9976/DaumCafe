package I1;

import android.graphics.drawable.Animatable2.AnimationCallback;
import android.graphics.drawable.Drawable;

public final class b extends Animatable2.AnimationCallback {
    public final c a;

    public b(c c0) {
        this.a = c0;
        super();
    }

    @Override  // android.graphics.drawable.Animatable2$AnimationCallback
    public void onAnimationEnd(Drawable drawable0) {
        this.a.onAnimationEnd(drawable0);
    }

    @Override  // android.graphics.drawable.Animatable2$AnimationCallback
    public void onAnimationStart(Drawable drawable0) {
        this.a.onAnimationStart(drawable0);
    }
}

